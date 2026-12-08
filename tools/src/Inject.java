import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/**
 * Patch jar game (idempotent - chay lai nhieu lan khong bi chen lap):
 *
 *  1. com/silverknight/a.b()  -> HsoAutoFarm.tick()  (moi frame)
 *  2. cy.q()  -> HsoMenu.add(t2) sau dong "Tu dong danh" (menu A / menu Tu dong)
 *  3. cy.i()  -> nhu tren (menu Chuc nang); HsoMenu tu bo qua neu khong phai menu Tu dong
 *
 * Dung: java -cp asm.jar;. Inject <jar> <thu muc class mod> <jar ra>
 */
public class Inject {
    private static final String GAME_CANVAS = "com/silverknight/a.class";

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.out.println("usage: Inject <in.jar> <modClassesDir> <out.jar>");
            return;
        }
        File in = new File(args[0]);
        File classes = new File(args[1]);
        File out = new File(args[2]);

        ZipFile zip = new ZipFile(in);
        ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(out));
        try {
            List<File> mod = new ArrayList<File>();
            collect(classes, mod);
            List<String> modNames = new ArrayList<String>();
            for (int i = 0; i < mod.size(); ++i) {
                modNames.add(mod.get(i).getAbsolutePath().substring(classes.getAbsolutePath().length() + 1).replace('\\', '/'));
            }

            byte[] buf = new byte[8192];
            Enumeration<? extends ZipEntry> en = zip.entries();
            while (en.hasMoreElements()) {
                ZipEntry e = en.nextElement();
                byte[] data = read(zip.getInputStream(e));
                if (GAME_CANVAS.equals(e.getName())) {
                    data = patchTick(data);
                    data = patchPaint(data);
                    data = patchTouch(data);
                    System.out.println("patched " + e.getName());
                } else if ("cy.class".equals(e.getName())) {
                    data = patchMenu(data);
                    System.out.println("patched cy.class (menu)");
                } else if ("em.class".equals(e.getName())) {
                    data = patchHotkeyMenu(data);
                    System.out.println("patched em.class (hotkey slots)");
                } else if ("en.class".equals(e.getName())) {
                    data = patchSkillMenu(data);
                    System.out.println("patched en.class (skill hotkey slots)");
                } else if ("dh.class".equals(e.getName())) {
                    data = patchDhHotbar(data);
                    data = patchDhHotbarPos(data);
                    System.out.println("patched dh.class (hotbar 6 slots + pos shift)");
                } else if ("dx.class".equals(e.getName())) {
                    data = patchDxInfoPanel(data);
                    System.out.println("patched dx.class (check max chi so)");
                }
                int mi = modNames.indexOf(e.getName());
                if (mi >= 0) {
                    data = read(new FileInputStream(mod.get(mi)));
                    data = toCldcVersion(data);
                    System.out.println("replaced " + e.getName());
                }
                ZipEntry ne = new ZipEntry(e.getName());
                ne.setTime(e.getTime());
                zos.putNextEntry(ne);
                zos.write(data);
                zos.closeEntry();
            }
            for (int i = 0; i < mod.size(); ++i) {
                String name = modNames.get(i);
                if (zip.getEntry(name) != null) {
                    continue;
                }
                File f = mod.get(i);
                ZipEntry ne = new ZipEntry(name);
                ne.setTime(f.lastModified());
                zos.putNextEntry(ne);
                zos.write(toCldcVersion(read(new FileInputStream(f))));
                zos.closeEntry();
                System.out.println("added " + name);
            }
        } finally {
            zos.close();
            zip.close();
        }
        System.out.println("wrote " + out.getAbsolutePath());
    }

    /** Mo menu gan phim trong tui do len 6 slot de khop voi thanh skill. */
    private static byte[] patchHotkeyMenu(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    private String lastString;
                    private boolean armed;
                    private boolean changed;

                    public void visitLdcInsn(Object cst) {
                        lastString = cst instanceof String ? (String)cst : null;
                        if ("TabShopNew menu3".equals(lastString)) {
                            armed = true;
                        }
                        super.visitLdcInsn(cst);
                    }

                    public void visitInsn(int opcode) {
                        if (armed && !changed && opcode == Opcodes.ICONST_5) {
                            super.visitIntInsn(Opcodes.BIPUSH, 6);
                            changed = true;
                            return;
                        }
                        super.visitInsn(opcode);
                    }

                    public void visitIntInsn(int opcode, int operand) {
                        if (armed && !changed && opcode == Opcodes.BIPUSH && operand == 10) {
                            super.visitIntInsn(Opcodes.BIPUSH, 6);
                            changed = true;
                            return;
                        }
                        if (armed && !changed && opcode == Opcodes.BIPUSH && operand == 5) {
                            super.visitIntInsn(Opcodes.BIPUSH, 6);
                            changed = true;
                            return;
                        }
                        super.visitIntInsn(opcode, operand);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    /** Mo menu Set Hotkey cua cay ky nang len 6 slot. */
    private static byte[] patchSkillMenu(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    private boolean armed;
                    private boolean changed;

                    public void visitLdcInsn(Object cst) {
                        if (cst instanceof String && "TabSkillsNew menu".equals((String)cst)) {
                            armed = true;
                        }
                        super.visitLdcInsn(cst);
                    }

                    public void visitFieldInsn(int opcode, String owner, String field, String fieldDesc) {
                        if (opcode == Opcodes.GETSTATIC && "fr".equals(owner) && "ba".equals(field)) {
                            armed = true;
                        }
                        super.visitFieldInsn(opcode, owner, field, fieldDesc);
                    }

                    public void visitInsn(int opcode) {
                        if (armed && !changed && opcode == Opcodes.ICONST_5) {
                            super.visitIntInsn(Opcodes.BIPUSH, 6);
                            changed = true;
                            return;
                        }
                        super.visitInsn(opcode);
                    }

                    public void visitIntInsn(int opcode, int operand) {
                        if (armed && !changed && opcode == Opcodes.BIPUSH && operand == 10) {
                            super.visitIntInsn(Opcodes.BIPUSH, 6);
                            changed = true;
                            return;
                        }
                        super.visitIntInsn(opcode, operand);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    /** Mo rong vung cham thanh skill ngoai game: 5 * an -> 6 * an. */
    private static byte[] patchDhHotbar(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if ("a".equals(name) && "(Ln;)V".equals(desc)) {
                    return new MethodVisitor(Opcodes.ASM9, mv) {
                        private boolean seenBar;
                        private boolean changed;
                        public void visitFieldInsn(int opcode, String owner, String field, String d) {
                            if (opcode == Opcodes.GETSTATIC && "cm".equals(owner) && "z".equals(field)) seenBar = true;
                            super.visitFieldInsn(opcode, owner, field, d);
                        }
                        public void visitIntInsn(int opcode, int operand) {
                            if (!changed && opcode == Opcodes.BIPUSH && operand == 5 && seenBar) {
                                super.visitIntInsn(Opcodes.BIPUSH, 6);
                                changed = true;
                                return;
                            }
                            super.visitIntInsn(opcode, operand);
                        }
                    };
                }
                return mv;
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    /** Dich chuyen thanh skill trai 1 slot (32px) de 6 slot ko de len nut tab 1/2/3. */
    private static byte[] patchDhHotbarPos(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                // Patch dh.t() method - static initializer that sets ar = er.ae - an * 6
                // Change to ar = er.ae - an * 7 (shift left 32px)
                if ("t".equals(name) && "()V".equals(desc)) {
                    return new MethodVisitor(Opcodes.ASM9, mv) {
                        private boolean seenAn;
                        private boolean seenAe;
                        private boolean changed;
                        public void visitFieldInsn(int opcode, String owner, String field, String d) {
                            if (opcode == Opcodes.GETSTATIC && "dh".equals(owner) && "an".equals(field)) {
                                seenAn = true;
                            }
                            if (opcode == Opcodes.GETSTATIC && "er".equals(owner) && "ae".equals(field)) {
                                seenAe = true;
                            }
                            super.visitFieldInsn(opcode, owner, field, d);
                        }
                        public void visitIntInsn(int opcode, int operand) {
                            // Look for BIPUSH 6 after loading er.ae and dh.an (the "6" in an * 6)
                            if (!changed && seenAe && seenAn && opcode == Opcodes.BIPUSH && operand == 6) {
                                super.visitIntInsn(Opcodes.BIPUSH, 7);
                                changed = true;
                                return;
                            }
                            super.visitIntInsn(opcode, operand);
                        }
                        public void visitVarInsn(int opcode, int var) {
                            // Reset flags after the multiplication
                            if (opcode == Opcodes.ISTORE) {
                                seenAn = false;
                                seenAe = false;
                            }
                            super.visitVarInsn(opcode, var);
                        }
                    };
                }
                return mv;
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- 1. hook frame ----------

    private static byte[] patchTick(byte[] data) {
        if (hasCall(data, "b", "()V", "HsoAutoFarm", "tick", "()V")) {
            System.out.println("  tick hook da co, bo qua");
            return data;
        }
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if (!"b".equals(name) || !"()V".equals(desc)) {
                    return mv;
                }
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitCode() {
                        super.visitCode();
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "HsoAutoFarm", "tick", "()V", false);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- 1a. hook panel thong tin item (check max chi so) ----------

    private static byte[] patchDxInfoPanel(byte[] data) {
        if (hasCall(data, "b", "(Ln;Z)V", "HsoItemInfo", "onPaint", "(Ldx;)V")) {
            System.out.println("  dx info hook da co, bo qua");
            return data;
        }
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if (!"b".equals(name) || !"(Ln;Z)V".equals(desc)) {
                    return mv;
                }
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitCode() {
                        super.visitCode();
                        super.visitVarInsn(Opcodes.ALOAD, 0);
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "HsoItemInfo", "onPaint", "(Ldx;)V", false);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- 1b. hook paint (ESP) ----------
    private static final String PAINT_DESC = "(Ljavax/microedition/lcdui/Graphics;)V";

    private static byte[] patchPaint(byte[] data) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if (!"paint".equals(name) || !PAINT_DESC.equals(desc)) {
                    return mv;
                }
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitMethodInsn(int op, String o, String n2, String d, boolean itf) {
                        // bo call cu (neu co) de tranh chen lap / sua ban loi
                        if (op == Opcodes.INVOKESTATIC && "HsoOverlay".equals(o) && "paint".equals(n2)) {
                            return;
                        }
                        super.visitMethodInsn(op, o, n2, d, itf);
                    }

                    public void visitInsn(int op) {
                        if (op == Opcodes.RETURN) {
                            super.visitVarInsn(Opcodes.ALOAD, 1);
                            super.visitMethodInsn(Opcodes.INVOKESTATIC, "HsoOverlay", "paint", PAINT_DESC, false);
                        }
                        super.visitInsn(op);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- 1c. hook touch cho nut "dt" ----------

    private static byte[] patchTouch(byte[] data) {
        String[] methods = {"pointerPressed", "pointerReleased", "pointerDragged"};
        String[] hooks = {"touchDown", "touchUp", "touchDrag"};
        for (int i = 0; i < methods.length; ++i) {
            if (hasCall(data, methods[i], "(II)V", "HsoOverlay", hooks[i], "(II)Z")) {
                continue;
            }
            data = insertTouch(data, methods[i], hooks[i]);
            System.out.println("  touch hook " + methods[i] + " -> " + hooks[i]);
        }
        return data;
    }

    private static byte[] insertTouch(byte[] data, final String method, final String hook) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if (!method.equals(name) || !"(II)V".equals(desc)) {
                    return mv;
                }
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    public void visitCode() {
                        super.visitCode();
                        Label skip = new Label();
                        super.visitVarInsn(Opcodes.ILOAD, 1);
                        super.visitVarInsn(Opcodes.ILOAD, 2);
                        super.visitMethodInsn(Opcodes.INVOKESTATIC, "HsoOverlay", hook, "(II)Z", false);
                        super.visitJumpInsn(Opcodes.IFEQ, skip);
                        super.visitInsn(Opcodes.RETURN);
                        super.visitLabel(skip);
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- 2/3. hook menu ----------

    private static byte[] patchMenu(byte[] data) {
        boolean patched = false;
        String[] methods = {"q", "i"};
        for (int i = 0; i < methods.length; ++i) {
            if (hasCall(data, methods[i], "()V", "HsoMenu", "add", "(Lt;)V")) {
                continue;
            }
            if (!hasMenuVector(data, methods[i])) {
                continue;
            }
            data = insertMenuCall(data, methods[i]);
            patched = true;
        }
        if (!patched) {
            System.out.println("  menu hook da co (hoac khong tim thay), bo qua");
        }
        return data;
    }

    private static boolean hasMenuVector(byte[] data, final String method) {
        final boolean[] found = new boolean[1];
        ClassReader cr = new ClassReader(data);
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            public MethodVisitor visitMethod(int a, String n, String d, String s, String[] e) {
                if (!method.equals(n) || !"()V".equals(d)) {
                    return null;
                }
                return new MethodVisitor(Opcodes.ASM9) {
                    private String lastLdc;

                    public void visitLdcInsn(Object cst) {
                        lastLdc = cst instanceof String ? (String)cst : null;
                    }

                    public void visitMethodInsn(int op, String o, String n2, String d2, boolean itf) {
                        if (op == Opcodes.INVOKESPECIAL && "t".equals(o) && "<init>".equals(n2)
                                && "GameScr menu3".equals(lastLdc)) {
                            found[0] = true;
                        }
                    }
                };
            }
        }, 0);
        return found[0];
    }

    private static byte[] insertMenuCall(byte[] data, final String method) {
        ClassReader cr = new ClassReader(data);
        ClassWriter cw = new ClassWriter(cr, ClassWriter.COMPUTE_MAXS);
        ClassVisitor cv = new ClassVisitor(Opcodes.ASM9, cw) {
            public MethodVisitor visitMethod(int access, String name, String desc, String sig, String[] ex) {
                MethodVisitor mv = super.visitMethod(access, name, desc, sig, ex);
                if (!method.equals(name) || !"()V".equals(desc)) {
                    return mv;
                }
                return new MethodVisitor(Opcodes.ASM9, mv) {
                    private String lastLdc;
                    private String lastField;
                    private boolean armed;
                    private boolean done;
                    private int menuVar = -1;

                    public void visitLdcInsn(Object cst) {
                        lastLdc = cst instanceof String ? (String)cst : null;
                        super.visitLdcInsn(cst);
                    }

                    public void visitFieldInsn(int op, String owner, String n, String d) {
                        lastField = n;
                        super.visitFieldInsn(op, owner, n, d);
                    }

                    public void visitMethodInsn(int op, String owner, String n, String d, boolean itf) {
                        super.visitMethodInsn(op, owner, n, d, itf);
                        if (op == Opcodes.INVOKESPECIAL && "t".equals(owner) && "<init>".equals(n)
                                && "GameScr menu3".equals(lastLdc)) {
                            armed = true;
                        }
                        // ngay sau khi them dong "Tu dong danh" (this.J / cy.b().J)
                        if (!done && op == Opcodes.INVOKEVIRTUAL && "t".equals(owner) && "a".equals(n)
                                && "(Ljava/lang/Object;)V".equals(d) && "J".equals(lastField)
                                && menuVar >= 0) {
                            done = true;
                            super.visitVarInsn(Opcodes.ALOAD, menuVar);
                            super.visitMethodInsn(Opcodes.INVOKESTATIC, "HsoMenu", "add", "(Lt;)V", false);
                            System.out.println("  " + method + "(): chen Goback sau 'Tu dong danh' (local " + menuVar + ")");
                        }
                        lastField = null;
                    }

                    public void visitVarInsn(int op, int var) {
                        super.visitVarInsn(op, var);
                        if (armed && op == Opcodes.ASTORE) {
                            armed = false;
                            menuVar = var;
                        }
                    }
                };
            }
        };
        cr.accept(cv, 0);
        return cw.toByteArray();
    }

    // ---------- helpers ----------

    private static boolean hasCall(byte[] data, final String method, final String desc,
                                   final String owner, final String name, final String callDesc) {
        final boolean[] found = new boolean[1];
        ClassReader cr = new ClassReader(data);
        cr.accept(new ClassVisitor(Opcodes.ASM9) {
            public MethodVisitor visitMethod(int a, String n, String d, String s, String[] e) {
                if (!method.equals(n) || !desc.equals(d)) {
                    return null;
                }
                return new MethodVisitor(Opcodes.ASM9) {
                    public void visitMethodInsn(int op, String o, String n2, String d2, boolean itf) {
                        if (op == Opcodes.INVOKESTATIC && owner.equals(o) && name.equals(n2)
                                && callDesc.equals(d2)) {
                            found[0] = true;
                        }
                    }
                };
            }
        }, 0);
        return found[0];
    }

    /** Ha class version ve 45.3 (CLDC-1.0) de HERO/MicroEmulator chap nhan. */
    private static byte[] toCldcVersion(byte[] data) {
        if (data != null && data.length >= 8
                && (data[0] & 0xFF) == 0xCA && (data[1] & 0xFF) == 0xFE
                && (data[2] & 0xFF) == 0xBA && (data[3] & 0xFF) == 0xBE) {
            data[4] = 0;
            data[5] = 3;
            data[6] = 0;
            data[7] = 45;
        }
        return data;
    }

    private static void collect(File dir, List<File> out) {
        File[] list = dir.listFiles();
        if (list == null) {
            return;
        }
        for (int i = 0; i < list.length; ++i) {
            File f = list[i];
            if (f.isDirectory()) {
                collect(f, out);
            } else if (f.getName().endsWith(".class")) {
                out.add(f);
            }
        }
    }

    private static byte[] read(InputStream is) throws Exception {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = is.read(buf)) > 0) {
            bos.write(buf, 0, n);
        }
        is.close();
        return bos.toByteArray();
    }
}
