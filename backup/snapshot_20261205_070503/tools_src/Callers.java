import org.objectweb.asm.*;
import java.io.*;
import java.util.*;
import java.util.zip.*;

/** In ra moi noi goi 1 method: java -cp asm.jar;. Callers <jar> <owner> <name> <desc> */
public class Callers {
    public static void main(String[] a) throws Exception {
        String owner = a[1], name = a[2], desc = a[3];
        ZipFile zip = new ZipFile(new File(a[0]));
        Enumeration<? extends ZipEntry> en = zip.entries();
        while (en.hasMoreElements()) {
            ZipEntry e = en.nextElement();
            if (!e.getName().endsWith(".class")) continue;
            final String cls = e.getName().substring(0, e.getName().length() - 6);
            InputStream is = zip.getInputStream(e);
            ClassReader cr = new ClassReader(is);
            is.close();
            cr.accept(new ClassVisitor(Opcodes.ASM9) {
                public MethodVisitor visitMethod(int acc, final String mn, final String md, String sig, String[] ex) {
                    return new MethodVisitor(Opcodes.ASM9) {
                        public void visitMethodInsn(int op, String o, String n, String d, boolean itf) {
                            if (o.equals(owner) && n.equals(name) && d.equals(desc)) {
                                System.out.println(cls + "." + mn + md);
                            }
                        }
                    };
                }
            }, 0);
        }
        zip.close();
    }
}
