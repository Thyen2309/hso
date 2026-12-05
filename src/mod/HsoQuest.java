/**
 * Auto nhiem vu bang (Benjamin - Khu phia Tay):
 *   - Khi o gan NPC ten "Benjamin" thi tu bam (talk).
 *   - Khi menu/dialog cua game mo ra, tu bam cac muc theo tu khoa:
 *       "nhi..."  -> muc "Nhiem vu"
 *       "bang"    -> cac muc "NV bang hoi..."
 *       "dong"/"tro ve" -> dong
 *   - Ghi log tat ca muc menu de chinh tiep.
 *
 * Doc menu hien tai qua er.t.b (fn.b). Bam muc bang eo.a().
 */
public final class HsoQuest {
    private static long lastAct;
    private static long lastMenuAt;
    private static long lastNoNpcLog;
    private static long lastNpcListLog;
    private static long nextTalkAt;
    private static int lastMatchedId = -1;
    private static boolean clickedQuest;
    private static String lastMenuSig;
    private static String actedSig;

    private HsoQuest() {
    }

    public static boolean tick(HsoState s, long now) {
        if (!HsoAutoFarm.guildQuestOn) {
            return false;
        }
        try {
            // Menu/dialog hien tai (menu er.t dang mo, hoac dialog er.x kieu dz).
            t items = activeItems();
            if (items != null) {
                lastMenuAt = now;
                handleMenu(items, now);
                return true;
            }
            if (clickedQuest && now - lastMenuAt > 3000L) {
                clickedQuest = false;
            }
            // Sau khi nhan NV: tam nghi de auto farm lam nhiem vu (khong bam menu nua).
            if (now < nextTalkAt) {
                return false;
            }
            if (s.loading || s.isDead || s.moving) {
                return false;
            }
            int qid = questNpcId();
            int npc;
            if (qid > 0) {
                npc = findNpcById(s, qid);
            } else {
                npc = findBenjamin(s); // fallback: NV bang Benjamin
            }
            if (npc < 0) {
                if (now - lastNoNpcLog > 8000L) {
                    lastNoNpcLog = now;
                    HsoLog.i("Auto NV: khong thay NPC nhiem vu (id=" + qid + ") o map " + s.mapId
                            + " (co " + s.npcCount + " NPC). Can toi dung map cua NPC.");
                }
                return false;
            }
            int bx = s.npcX[npc];
            int by = s.npcY[npc];
            if (s.npcId[npc] != lastMatchedId || now - lastNpcListLog > 15000L) {
                lastMatchedId = s.npcId[npc];
                lastNpcListLog = now;
                HsoLog.i("Auto NV: NPC id=" + s.npcId[npc] + " cq=" + s.npcCq[npc]
                        + " ten=\"" + s.npcName[npc] + "\" NV=\"" + questName() + "\" pos=(" + bx + "," + by + ")");
                dumpNpcs(s);
            }
            int d = HsoAdapter.dist(s.x, s.y, bx, by);
            if (d > 40) {
                HsoAutoFarm.questMoveTo(bx, by);
                return true;
            }
            HsoAutoFarm.stopMove();
            if (now - lastAct < 2500L) {
                return true;
            }
            lastAct = now;
            HsoLog.i("Auto NV: bam NPC id=" + s.npcId[npc] + " ten=\"" + s.npcName[npc] + "\"");
            if (!HsoAutoFarm.talkNpcObj(s.npcId[npc])) {
                HsoLog.i("Auto NV: khong tim thay object NPC id=" + s.npcId[npc]);
            }
            return true;
        } catch (Throwable t) {
            HsoLog.e("NV bang: " + t);
        }
        return false;
    }

    /** Tra ve danh sach muc dang hien (menu er.t hoac dialog er.x kieu dz). */
    private static t activeItems() {
        try {
            if (er.x instanceof dz) {
                t q = ((dz)er.x).Q;
                // Chi coi la hoi thoai quest neu co "Nhiem vu"/"bang hoi".
                if (q != null && q.a() > 0 && hasQuestKeyword(q)) {
                    return q;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        if (er.t != null && er.t.a && er.t.b != null && er.t.b.a() > 0) {
            return er.t.b;
        }
        return null;
    }

    private static boolean hasQuestKeyword(t items) {
        int n = items.a();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) {
                continue;
            }
            String low = labelOf((eo)o).toLowerCase();
            if (low.indexOf("nhi") >= 0 || low.indexOf("nv bang") >= 0
                    || low.indexOf("san quai") >= 0 || low.indexOf("nguyen lieu") >= 0
                    || low.indexOf("tim kiem") >= 0) {
                return true;
            }
        }
        return false;
    }

    /** Nhan hien thi cua 1 muc (co the nam o a hoac b). */
    private static String labelOf(eo it) {
        String s = it.a == null ? "" : it.a;
        if (it.b != null && it.b.length() > 0) {
            s = s + "|" + it.b;
        }
        return s;
    }

    private static void handleMenu(t items, long now) {
        int n = items.a();
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (o instanceof eo) {
                sb.append(" [").append(((eo)o).f).append("]").append(labelOf((eo)o));
            }
        }
        String sig = sb.toString();
        if (!sig.equals(lastMenuSig)) {
            lastMenuSig = sig;
            HsoLog.i("NV bang menu:" + sig);
        }
        // Bo qua menu cua chinh mod (co "Goback"/"GoMap"/"Xem log"/"Auto ...").
        {
            String low = sig.toLowerCase();
            if (low.indexOf("goback") >= 0 || low.indexOf("gomap") >= 0
                    || low.indexOf("xem log") >= 0 || low.indexOf("auto nv") >= 0
                    || low.indexOf("auto pet") >= 0 || low.indexOf("luu diem") >= 0) {
                return;
            }
        }
        if (now - lastAct < 1200L) {
            return;
        }
        // 1) Muc "Nhiem vu"
        int i1 = findItem(items, new String[]{"nhi", "nhiem", "nhi\u1ec7m"});
        if (i1 >= 0 && !clickedQuest) {
            clickedQuest = true;
            actedSig = sig;
            lastAct = now;
            click(items, i1, "Nhiem vu");
            return;
        }
        // 1b) Bam dung ten nhiem vu dang theo doi (tong quat cho moi NV).
        String qn = questName();
        if (qn != null && qn.trim().length() >= 2) {
            String qlow = qn.trim().toLowerCase();
            int iq = findItem(items, new String[]{qlow});
            if (iq >= 0 && !sig.equals(actedSig)) {
                actedSig = sig;
                lastAct = now;
                nextTalkAt = now + 60000L;
                click(items, iq, "NV: " + qn);
                HsoLog.i("Auto NV: da bam NV \"" + qn + "\", nghi 60s de farm");
                return;
            }
        }
        // 2) Cac muc "NV bang hoi" (KHONG khop "Kho bang"/"Bang Hoi").
        int i2 = findItem(items, new String[]{"nv bang", "san quai", "nguyen lieu", "tim kiem",
                "s\u0103n qu\u00e1i", "nguy\u00ean li\u1ec7u", "t\u00ecm ki\u1ebfm"});
        if (i2 >= 0) {
            String low2 = labelOf((eo)items.a(i2)).toLowerCase();
            if (low2.indexOf("kho") >= 0) {
                i2 = -1;
            }
        }
        if (i2 >= 0 && !sig.equals(actedSig)) {
            actedSig = sig;
            lastAct = now;
            nextTalkAt = now + 60000L; // nghi 60s de farm lam nhiem vu
            click(items, i2, "NV bang");
            HsoLog.i("NV bang: da nhan NV, tam nghi 60s de farm");
            return;
        }
        // Khong tu bam "Dong" (tranh bam nham nut dong cua hop thoai khac).
    }

    private static int findItem(t items, String[] keys) {
        int n = items.a();
        for (int i = 0; i < n; ++i) {
            Object o = items.a(i);
            if (!(o instanceof eo)) {
                continue;
            }
            String low = labelOf((eo)o).toLowerCase();
            for (int k = 0; k < keys.length; ++k) {
                if (low.indexOf(keys[k]) >= 0) {
                    return i;
                }
            }
        }
        return -1;
    }

    private static void click(t items, int i, String what) {
        try {
            eo it = (eo)items.a(i);
            HsoLog.i("NV bang: bam \"" + it.a + "\" (" + what + ")");
            it.a();
        } catch (Throwable t) {
            HsoLog.e("NV bang click: " + t);
        }
    }

    /** Ghi tat ca NPC de doi chieu id ten Benjamin. */
    private static void dumpNpcs(HsoState s) {
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.npcCount; ++i) {
            sb.append(" [id=").append(s.npcId[i]).append(",cq=").append(s.npcCq[i])
                    .append("]\"").append(s.npcName[i]).append("\"(")
                    .append(s.npcX[i]).append(",").append(s.npcY[i]).append(")");
        }
        HsoLog.i("NV bang: NPC map " + s.mapId + ":" + sb.toString());
    }

    /** Id NPC cua nhiem vu dang theo doi / dang lam. */
    private static int questNpcId() {
        try {
            if (cy.g != null && cy.g.R != null && cy.g.R.q > 0) {
                return cy.g.R.q;
            }
            if (bl.k != null && bl.k.a() > 0) {
                bl q = (bl)bl.k.a(0);
                if (q.q > 0) {
                    return q.q;
                }
            }
            if (bl.l != null && bl.l.a() > 0) {
                bl q = (bl)bl.l.a(0);
                if (q.q > 0) {
                    return q.q;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        return -1;
    }

    /** Ten nhiem vu dang theo doi / dang lam (de bam dung muc trong menu). */
    private static String questName() {
        try {
            if (cy.g != null && cy.g.R != null && cy.g.R.u != null) {
                return cy.g.R.u;
            }
            if (bl.k != null && bl.k.a() > 0) {
                bl q = (bl)bl.k.a(0);
                if (q.u != null) {
                    return q.u;
                }
            }
            if (bl.l != null && bl.l.a() > 0) {
                bl q = (bl)bl.l.a(0);
                if (q.u != null) {
                    return q.u;
                }
            }
        } catch (Throwable t) {
            // ignore
        }
        return null;
    }

    private static int findNpcById(HsoState s, int id) {
        for (int i = 0; i < s.npcCount; ++i) {
            if (s.npcId[i] == id) {
                return i;
            }
        }
        return -1;
    }

    /** Tim NPC ten chua "benjam". */
    private static int findBenjamin(HsoState s) {
        for (int i = 0; i < s.npcCount; ++i) {
            String nm = s.npcName[i];
            if (nm == null) {
                continue;
            }
            String low = nm.toLowerCase();
            if (low.indexOf("benjam") >= 0) {
                return i;
            }
        }
        return -1;
    }
}