/*
 * Decompiled with CFR 0.152.
 */
public final class HsoAutoFarm {
    private static final HsoAdapter ADAPTER = new HsoAdapter();
    public static boolean manualOn;
    /** Nut "Luu diem: Bat/Tat": bat = co diem quay ve (map+vi tri+khu). */
    public static boolean spotEnabled;
    /** Tu danh + dung tat ca skill khi dung yen o bai farm (mac dinh TAT, bam menu de bat). */
    public static boolean combatOn;
    /** Auto cho pet an: bat/tat rieng, va mau do rieng. */
    public static boolean petFeedOn;
    public static int petFeedColor = 1; // 1 xanh, 2 vang, 3 tim, 4 cam
    /** Auto nhiem vu bang (Benjamin): tu bam hoi thoai chon nhiem vu bang. */
    public static boolean guildQuestOn;
    /** Auto nhiem vu thuong (hang ngay, NPC -8): tach rieng khoi nhiem vu bang. */
    public static boolean dailyQuestOn;
    /**
     * Goback rieng cho "Auto chiem mo": bat -> gim map + khu + vi tri hien tai;
     * chet thi hoi sinh roi quay lai dung cho do (de om mo / bao ve mo cua bang).
     * Tat khi tat chuc nang (hoac bam lai muc nay).
     */
    public static boolean mineGoback;
    /** GoMap: map dich duoc chon trong menu (>=0 = dang di). */
    static int goMapTarget = -1;
    /** Distinguish a quest-owned route from a user-selected GoMap route. */
    private static int questRouteTarget = -1;
    /** Sau khi toi GoMap: tam dung Goback de khong quay lai farm cu. */
    static boolean goMapHold;
    static HsoSpot spot;
    private static boolean spotManual;
    private static boolean spotLoaded;
    private static boolean started;
    private static boolean wasLoading;
    private static boolean selfTested;
    /** Debug tren may tinh: tu bat Auto NV khi thay marker file (chi dung de test). */
    private static boolean testChecked;
    private static boolean testApplied;
    private static boolean dailyTestChecked;
    private static boolean dailyTestApplied;
    private static int lastAction;
    private static long lastTick;
    private static long lastLog;
    private static long lastMoveAt;
    private static int moveFails;
    private static int lastMapId;
    private static int lastX;
    private static int lastY;
    private static int lastAliveMap;
    private static int lastAliveX;
    private static int lastAliveY;
    private static int lastAliveChannel;
    private static boolean lastDead;
    private static int lastPortalCount;
    private static int[] lastPortalX;
    private static int[] lastPortalY;
    static boolean gobackActive;
    /** Vi tri "bang khu" (bien bao "khu") de ve ESP + di toi bam. */
    static boolean zoneBoardValid;
    static int zoneBoardX;
    static int zoneBoardY;
    private static long deadSince;
    /** Sau khi hoi sinh: tu bat lai Goback va dieu huong ve spot (chong "dung tai nha"). */
    private static boolean resumeAfterDeath;
    private static long resumeSince;
    private static long lastReviveAt;
    private static int reviveTries;
    private static int pendingDest;
    private static int pendingPx;
    private static int pendingPy;
    private static long pendingSince;
    private static long lastPortalMove;
    private static long lastPortalLog;
    private static long lastNoRouteLog;
    /** Thoi diem vao map hien tai (de HsoNav cho harvest xong). */
    static long mapEnterMs;
    private static long lastNotice;
    private static long lastZoneAt;
    private static long lastZoneDirect;
    private static long needZoneSince;
    private static int zoneTalkTries;
    private static boolean zoneSwitching;
    private static long zoneSwitchAt;
    private static int zoneSwitchFrom;
    private static long deathWindowStart;
    private static int deathCount;
    private static boolean autoWasOn;
    /** Mod dang tam tat Auto de tu di (khong cap nhat autoWasOn trong luc nay). */
    private static boolean navAutoOff;

    private HsoAutoFarm() {
    }

    public static void setManual(boolean bl2) {
        manualOn = bl2;
        goMapHold = false;
        HsoLog.i(bl2 ? "manual ON (menu)" : "manual OFF (menu)");
        if (!bl2) {
            started = false;
            gobackActive = false;
            pendingDest = -1;
            ADAPTER.stopMoving();
            HsoAutoFarm.resumeAuto();
        } else if (!spotEnabled) {
            // Goback bat va chua khoa diem -> se tu luu lai diem hien tai.
            spot = null;
            spotManual = false;
        }
    }

    /** Goi sau khi auto-login gui lai goi tin dang nhap: bo state cu de tranh di loan. */
    public static void onReconnected() {
        started = false;
        lastMapId = -1;
        lastPortalCount = 0;
        pendingDest = -1;
        deadSince = 0L;
        reviveTries = 0;
        // Reset toan bo state lien quan doi khu
        zoneSwitching = false;
        zoneSwitchFrom = -1;
        zoneSwitchAt = 0L;
        needZoneSince = 0L;
        zoneTalkTries = 0;
        zoneBoardValid = false;
        zoneBoardX = -1;
        zoneBoardY = -1;
        gobackActive = manualOn && spot != null;
        HsoCombat.reset();
        HsoSpeed.restore();
        HsoSpeed.resetCaches();
        HsoMecung.reset();
        HsoLog.i("AUTO LOGIN: reset state mod (khu=" + (spot != null ? spot.channel : -1) + "), se tiep tuc sau khi vao game");
    }

    /** Chon map dich tu menu GoMap; bat dau di bo bang do thi map. */
    public static void setGoMapTarget(int mapId) {
        try {
            if (mapId < 0 || mapId >= HsoMapGraph.N) {
                HsoLog.e("GOMAP: map id khong hop le " + mapId);
                return;
            }
            String name = HsoMapGraph.name(mapId);
            if (name == null || name.length() == 0) {
                HsoLog.e("GOMAP: map " + mapId + " khong co ten");
                return;
            }
            HsoState s = ADAPTER.readState();
            if (!s.loading && s.mapId == mapId) {
                HsoLog.i("GOMAP: dang o map " + mapId + " (" + name + ")");
                ADAPTER.say("Dang o: " + name);
                return;
            }
            goMapTarget = mapId;
            questRouteTarget = -1;
            goMapHold = false;
            pendingDest = -1;
            lastPortalMove = 0L;
            HsoLog.i("GOMAP: chon map " + mapId + " (" + name + ")");
            ADAPTER.say("GoMap: " + name);
        } catch (Throwable t) {
            HsoLog.e("GOMAP: " + t);
        }
    }

    /** Da toi map GoMap: dung lai; neu Goback dang bat thi tiep tuc farm tai day. */
    private static void arriveGoMap(HsoState s) {
        String name = HsoMapGraph.name(s.mapId);
        HsoLog.i("GOMAP: da toi map " + s.mapId + " (" + name + ")");
        ADAPTER.stopMoving();
        ADAPTER.say("Da toi: " + name);
        goMapTarget = -1;
        questRouteTarget = -1;
        if (manualOn && !spotEnabled) {
            // Goback dang bat, chua khoa diem: coi day la bai farm moi.
            spot = new HsoSpot(s.mapId, s.x, s.y, s.channel);
            spotManual = false;
            goMapHold = false;
            HsoLog.i("GOMAP: cap nhat diem farm moi tai map " + s.mapId);
        } else {
            goMapHold = true;
            HsoLog.i("GOMAP: tam dung Goback (bam Goback/Luu diem de tiep tuc)");
            if (manualOn) {
                ADAPTER.say("Da toi map. Bam Goback de tiep tuc");
            }
        }
    }

    /** Nut "Luu diem: Bat/Tat": bat = luu map + vi tri + KHU + bat quay ve; tat = bo diem. */
    /** Luu diem farm (map,x,y,khu) de vao lai game van ve dung khu. */
    private static void saveSpot() {
        try {
            javax.microedition.rms.RecordStore rs =
                    javax.microedition.rms.RecordStore.openRecordStore("hso_spot", true);
            java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
            java.io.DataOutputStream out = new java.io.DataOutputStream(bos);
            if (spot != null) {
                out.writeByte(1);
                out.writeInt(spot.mapId);
                out.writeInt(spot.x);
                out.writeInt(spot.y);
                out.writeInt(spot.channel);
                out.writeByte(spotEnabled ? 1 : 0);
            } else {
                out.writeByte(0);
            }
            out.close();
            byte[] b = bos.toByteArray();
            if (rs.getNumRecords() == 0) {
                rs.addRecord(b, 0, b.length);
            } else {
                rs.setRecord(1, b, 0, b.length);
            }
            rs.closeRecordStore();
        } catch (Throwable t) {
            HsoLog.e("spot save: " + t);
        }
    }

    /** Nap diem farm da luu khi moi vao game. */
    private static void loadSpot() {
        if (spotLoaded) {
            return;
        }
        spotLoaded = true;
        try {
            javax.microedition.rms.RecordStore rs =
                    javax.microedition.rms.RecordStore.openRecordStore("hso_spot", true);
            if (rs.getNumRecords() > 0) {
                byte[] b = rs.getRecord(1);
                java.io.DataInputStream in = new java.io.DataInputStream(
                        new java.io.ByteArrayInputStream(b));
                int has = in.readUnsignedByte();
                if (has == 1) {
                    int mapId = in.readInt();
                    int x = in.readInt();
                    int y = in.readInt();
                    int ch = in.readInt();
                    int en = in.readUnsignedByte();
                    spot = new HsoSpot(mapId, x, y, ch);
                    spotEnabled = en == 1;
                    spotManual = spotEnabled;
                    HsoLog.i("LUU DIEM: nap map=" + mapId + " (" + HsoMapGraph.name(mapId)
                            + ") pos=(" + x + "," + y + ") khu=" + ch + (spotEnabled ? " [khoa]" : ""));
                }
                in.close();
            }
            rs.closeRecordStore();
        } catch (Throwable t) {
            HsoLog.i("spot load: " + t);
        }
    }

    /** Lai/cap nhat diem farm (map,x,y,khu) de vao lai game van ve dung khu. */
    public static void toggleSpot() {
        if (spotEnabled) {
            spotEnabled = false;
            spot = null;
            spotManual = false;
            gobackActive = false;
            pendingDest = -1;
            ADAPTER.stopMoving();
            HsoLog.i("LUU DIEM: TAT (bo diem da luu)");
            ADAPTER.say("Luu diem: Tat");
            saveSpot();
            return;
        }
        HsoState hsoState = ADAPTER.readState();
        if (hsoState.loading) {
            HsoLog.i("luu diem: game chua san sang");
            ADAPTER.say("Chua san sang");
            return;
        }
        spot = new HsoSpot(hsoState.mapId, hsoState.x, hsoState.y, hsoState.channel);
        spotManual = true;
        spotEnabled = true;
        saveSpot();
        goMapTarget = -1;
        questRouteTarget = -1;
        goMapHold = false;
        gobackActive = false;
        pendingDest = -1;
        HsoLog.i("LUU DIEM: BAT map=" + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId)
                + ") pos=(" + hsoState.x + "," + hsoState.y + ") khu=" + hsoState.channel);
        ADAPTER.say("Luu diem: Bat");
    }

    /**
     * Bat/tat Goback cho Auto chiem mo. Bat -> gim map + khu + vi tri hien tai;
     * chet thi hoi sinh roi quay lai dung cho do (om mo). Tat -> bo gim.
     */
    public static void setMineGoback(boolean on) {
        if (on) {
            HsoState st = ADAPTER.readState();
            if (st.loading) {
                mineGoback = true;   // se gim o tick sau khi game san sang
                HsoLog.i("MO GOBACK: bat (cho game san sang de gim)");
                ADAPTER.say("Giu mo: Bat");
                return;
            }
            spot = new HsoSpot(st.mapId, st.x, st.y, st.channel);
            spotManual = true;
            mineGoback = true;
            gobackActive = false;
            goMapTarget = -1;
            questRouteTarget = -1;
            goMapHold = false;
            pendingDest = -1;
            saveSpot();
            HsoLog.i("MO GOBACK: gim map=" + st.mapId + " (" + HsoMapGraph.name(st.mapId)
                    + ") pos=(" + st.x + "," + st.y + ") khu=" + st.channel);
            ADAPTER.say("Giu mo: " + HsoMapGraph.name(st.mapId));
            return;
        }
        mineGoback = false;
        HsoLog.i("MO GOBACK: tat");
        if (!manualOn) {
            spot = null;
            spotManual = false;
            spotEnabled = false;
            gobackActive = false;
            pendingDest = -1;
            goMapHold = false;
            ADAPTER.stopMoving();
            saveSpot();
        }
    }

    /**
     * Marker test tren may tinh (khong dung cho nguoi choi).
     * Luu y: Auto NV (bang/thuong) MAC DINH TAT - khong con marker nao tu bat Auto NV.
     */
    private static void applyTestMarkers(HsoState s) {
        try {
            String dir = System.getProperty("java.io.tmpdir");
            if (dir == null) {
                dir = ".";
            }
            // hso_gomap_<id>.txt: route to map <id> once (chan doan / test).
            java.io.File[] files = new java.io.File(dir).listFiles();
            if (files != null) {
                for (int i = 0; i < files.length; ++i) {
                    String nm = files[i].getName();
                    if (nm.startsWith("hso_gomap_") && nm.endsWith(".txt")) {
                        try {
                            int mid = Integer.parseInt(nm.substring(10, nm.length() - 4));
                            HsoLog.i("TEST: marker " + nm + " -> GoMap " + mid);
                            setGoMapTarget(mid);
                        } catch (Throwable t) {
                            HsoLog.e("TEST: marker " + nm + ": " + t);
                        }
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.startsWith("hso_questmap_") && nm.endsWith(".txt")) {
                        try {
                            int mid = Integer.parseInt(nm.substring(13, nm.length() - 4));
                            HsoQuest.setHuntMap(mid);
                        } catch (Throwable t) {
                            HsoLog.e("TEST: marker " + nm + ": " + t);
                        }
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_itemtest.txt") && s.mapId > 0) {
                        HsoItemInfo.debugScan();
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_npcdump.txt") && s.mapId > 0) {
                        StringBuffer sb = new StringBuffer();
                        for (int k = 0; k < s.npcCount; ++k) {
                            sb.append(" [").append(s.npcId[k]).append(",cq=").append(s.npcCq[k])
                                    .append("]\"").append(s.npcName[k]).append("\"(")
                                    .append(s.npcX[k]).append(",").append(s.npcY[k]).append(")");
                        }
                        HsoLog.i("NPCDUMP map " + s.mapId + " (" + HsoMapGraph.name(s.mapId) + "):" + sb.toString());
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_char.txt")) {
                        try {
                            java.io.BufferedReader br = new java.io.BufferedReader(
                                    new java.io.FileReader(files[i]));
                            String line = br.readLine();
                            br.close();
                            if (line != null && line.trim().length() > 0) {
                                HsoReconnect.preferCharName = line.trim();
                                HsoLog.i("TEST: marker hso_char.txt -> uu tien nhan vat \""
                                        + line.trim() + "\"");
                            }
                        } catch (Throwable t) {
                            HsoLog.e("TEST: marker hso_char.txt: " + t);
                        }
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_goback.txt")) {
                        setManual(true);
                        HsoLog.i("TEST: marker hso_goback.txt -> bat Goback (tu luu diem farm)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_phoban.txt")) {
                        HsoDungeon.setMode(HsoDungeon.FREE);
                        HsoLog.i("TEST: marker hso_phoban.txt -> bat Auto Pho Ban (Free)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_mo.txt")) {
                        HsoCombat.autoMine = true;
                        HsoCombat.mineAttack = true;
                        HsoLog.i("TEST: marker hso_mo.txt -> bat Auto chiem mo + danh mo");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_pk.txt")) {
                        HsoCombat.autoMine = true;
                        HsoCombat.attackPlayers = true;
                        HsoLog.i("TEST: marker hso_pk.txt -> bat Auto chiem mo + danh nguoi (khac co)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_dump.txt")) {
                        HsoLog.i("TEST: marker hso_dump.txt -> in do thi duong di");
                        HsoMapGraph.dump();
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_speed1.txt")) {
                        HsoSpeed.mode = HsoSpeed.EFFECT;
                        HsoLog.i("TEST: marker hso_speed1.txt -> speed=EFFECT (giu hieu ung)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_speed2.txt")) {
                        HsoSpeed.mode = HsoSpeed.DIRECT;
                        HsoLog.i("TEST: marker hso_speed2.txt -> speed=DIRECT (ban thang)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_pet.txt")) {
                        HsoAutoFarm.petFeedOn = true;
                        HsoAutoFarm.petFeedColor = 4;
                        HsoLog.i("TEST: marker hso_pet.txt -> auto pet ON (mau cam = tat ca)");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_openbag.txt") && s.mapId > 0) {
                        try {
                            er.F = new cu();
                            er.F.a("Hanh Trang");
                            er.F.a(er.b);
                            // Chon san 1 trang bi de bang chi so hien ngay (test).
                            for (int k = 0; k < ax.ai.a(); ++k) {
                                Object o = ax.ai.a(k);
                                if (o instanceof ax && ((ax)o).u == 3
                                        && ((ax)o).k != null && ((ax)o).k.length > 0) {
                                    er.F.b = k;
                                    HsoLog.i("TEST: chon trang bi idx=" + k + " \"" + ((ax)o).g + "\"");
                                    break;
                                }
                            }
                            HsoLog.i("TEST: mo hanh trang (cu) de kiem tra bang chi so");
                        } catch (Throwable t) {
                            HsoLog.e("TEST open bag: " + t);
                        }
                        // Tam dung bot de bang khong bi dong do doi map.
                        try {
                            HsoAutoFarm.guildQuestOn = false;
                            HsoAutoFarm.manualOn = false;
                            HsoAutoFarm.cancelQuestRoute();
                            HsoAutoFarm.stopMove();
                        } catch (Throwable t) {
                            // ignore
                        }
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    } else if (nm.equals("hso_resume.txt")) {
                        HsoAutoFarm.manualOn = true;
                        HsoLog.i("TEST: resume manual (Goback). Auto NV mac dinh TAT.");
                        try {
                            files[i].delete();
                        } catch (Throwable t) {
                            // ignore
                        }
                    }
                }
            }
        } catch (Throwable t) {
            // ignore
        }
    }

    public static void tick() {
        long l2 = System.currentTimeMillis();
        if (l2 - lastTick < 150L) {
            return;
        }
        lastTick = l2;
        try {
            int n2;
            // Auto login: dang offline / dang dang nhap lai thi khong xu ly
            // goback/combat tren du lieu cu.
            if (HsoReconnect.tick(l2)) {
                return;
            }
            HsoMapGraph.ensureLoaded();
            HsoSkillSlots.ensure();
            HsoState hsoState = ADAPTER.readState();
            applyTestMarkers(hsoState);
            loadSpot();
            if (!selfTested) {
                selfTested = true;
                try {
                    HsoMenu.selfTest();
                }
                catch (Throwable throwable) {
                    HsoLog.e("menu selfTest: " + throwable);
                }
            }
            if (hsoState.loading) {
                if (!wasLoading) {
                    HsoLog.i("waiting for game state (login/loading)");
                }
                wasLoading = true;
                return;
            }
            if (wasLoading) {
                HsoLog.i("game state ready | " + hsoState);
                wasLoading = false;
            }
            HsoMenu.tick(l2);
            if (!hsoState.isDead) {
                HsoFeed.tick(l2);
            }
            if (HsoDungeon.tick(hsoState, l2)) {
                return;
            }
            if (HsoMecung.tick(hsoState, l2)) {
                return;
            }
            // Phó Bản sở hữu luồng NPC/đối thoại của nó. Không để Auto NV bang
            // bấm Benjamin trong lúc Phó Bản đang bật, kể cả khi đang hồi sinh.
            if (!HsoDungeon.isActive() && HsoQuest.tick(hsoState, l2)) {
                return;
            }
            HsoAutoFarm.onMapChanged(hsoState, l2);
            HsoAutoFarm.learnLiveEdges(hsoState);
            HsoAutoFarm.snapshot(hsoState);
            HsoAutoFarm.tryHarvest(hsoState);
            // Auto nhiem vu bang co state machine rieng; khong duoc bat Goback/farm chung.
            boolean bl2 = manualOn || mineGoback;
            if (bl2 && !started && !hsoState.isDead) {
                started = true;
                moveFails = 0;
                pendingDest = -1;
                lastReviveAt = 0L;
                reviveTries = 0;
                HsoLog.i("START (goback) spot=" + (spot == null ? "-" : (spot.mapId + " (" + HsoMapGraph.name(spot.mapId) + ") (" + spot.x + "," + spot.y + ") khu=" + spot.channel)));
            } else if (!bl2 && started && !hsoState.isDead && !gobackActive) {
                started = false;
                gobackActive = false;
                pendingDest = -1;
                ADAPTER.stopMoving();
                HsoLog.i("STOP (goback off, da huy duong di)");
            }
            // Goback bat ma chua co diem -> tu luu diem hien tai (map + vi tri + khu).
            if (bl2 && !hsoState.isDead && spot == null) {
                spot = new HsoSpot(hsoState.mapId, hsoState.x, hsoState.y, hsoState.channel);
                spotManual = false;
                saveSpot();
                HsoLog.i("GOBACK: tu luu diem hien tai map=" + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId)
                        + ") pos=(" + hsoState.x + "," + hsoState.y + ") khu=" + hsoState.channel);
            }
            if (hsoState.isDead) {
                HsoAutoFarm.handleDeath(hsoState, l2);
                return;
            }
            // Tan cong dac biet / Auto chiem mo la tien ich mac dinh, chay doc lap voi Goback.
            if (HsoCombat.specialOn || HsoCombat.autoMine || HsoSpeed.on()) {
                HsoCombat.tick(hsoState, l2);
            }
            if (deadSince != 0L) {
                HsoLog.i("da hoi sinh | " + hsoState);
                deadSince = 0L;
                reviveTries = 0;
                HsoAutoFarm.resumeAuto();
                if (resumeAfterDeath && spot != null && hsoState.mapId > 0
                        && (manualOn || mineGoback)) {
                    resumeAfterDeath = false;
                    started = true;
                    gobackActive = true;
                    HsoNav.reset(spot.mapId);
                    HsoLog.i("goback: resume armed cur=" + hsoState.mapId + " spot=" + spot.mapId
                            + "(" + spot.x + "," + spot.y + ")");
                } else if (resumeAfterDeath && l2 - resumeSince > 60000L) {
                    resumeAfterDeath = false;
                    HsoLog.e("HSO goback: resume timeout");
                }
            }
            // GoMap: uu tien di toi map duoc chon, doc lap voi Goback.
            if (goMapTarget >= 0) {
                if (hsoState.mapId == goMapTarget) {
                    HsoAutoFarm.arriveGoMap(hsoState);
                } else {
                    HsoAutoFarm.doGoTo(hsoState, l2, goMapTarget);
                }
                return;
            }
            if (goMapHold) {
                return;
            }
            // Sau khi gui lenh doi khu: chi can khu thuc su thay doi la chap nhan,
            // tranh lap vo han o bang khu khi gia tri khu khong khop.
            if (zoneSwitching) {
                if (hsoState.channel != zoneSwitchFrom) {
                    zoneSwitching = false;
                    HsoAutoFarm.spot.channel = hsoState.channel;
                    HsoAutoFarm.saveSpot();
                    HsoLog.i("da doi khu xong (khu hien tai " + hsoState.channel + "), di ve diem farm");
                } else if (l2 - zoneSwitchAt > 8000L) {
                    zoneSwitching = false;
                    HsoLog.e("doi khu khong thay khu thay doi, thu lai");
                }
            }
            // Khu da luu khac khu hien tai -> tim bang "khu" de doi lai khu.
            boolean needZone = started && spot != null && spot.channel >= 0
                    && hsoState.mapId == spot.mapId && hsoState.channel != spot.channel;
            if (needZone) {
                if (HsoAutoFarm.zoneBoardValid) {
                    // Dang di toi bang khu -> khong tinh timeout.
                    needZoneSince = l2;
                } else if (needZoneSince == 0L) {
                    needZoneSince = l2;
                } else if (l2 - needZoneSince > 30000L) {
                    HsoLog.e("khong tim duoc bang khu sau 30s -> bo qua khu, di ve diem farm");
                    spot.channel = -1;
                    needZoneSince = 0L;
                    HsoAutoFarm.zoneBoardValid = false;
                }
                HsoAutoFarm.handleZone(hsoState, l2);
                return;
            }
            needZoneSince = 0L;
            zoneTalkTries = 0;
            HsoAutoFarm.zoneBoardValid = false;
            if ((n2 = HsoBrain.decide(hsoState, spot)) != lastAction) {
                HsoLog.i("state changed -> " + HsoBrain.name(n2) + " | " + hsoState);
                lastAction = n2;
                lastLog = l2;
            } else if (l2 - lastLog >= 3000L) {
                HsoLog.i("observe " + HsoBrain.name(n2) + " | " + hsoState + " spot=" + (spot == null ? "-" : HsoAutoFarm.spot.mapId + "(" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")khu=" + HsoAutoFarm.spot.channel) + " curKhu=" + hsoState.channel + (gobackActive ? " goback" : ""));
                lastLog = l2;
            }
            if (!started || spot == null) {
                return;
            }
            if (gobackActive && hsoState.mapId == HsoAutoFarm.spot.mapId && HsoAdapter.dist(hsoState.x, hsoState.y, HsoAutoFarm.spot.x, HsoAutoFarm.spot.y) <= HsoConfig.ARRIVE_RADIUS_PX) {
                gobackActive = false;
                HsoNav.reset(-1);
                HsoAutoFarm.resumeAuto();
                HsoLog.i("HSO goback: arrived map=" + hsoState.mapId + " (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + "), tiep tuc farm");
            }
            if (n2 == 2) {
                HsoAutoFarm.doGoTo(hsoState, l2, HsoAutoFarm.spot.mapId);
            } else if (n2 == 3) {
                HsoAutoFarm.doGoSpot(hsoState, l2);
            } else if (n2 == 1) {
                HsoAutoFarm.handleDeath(hsoState, l2);
            } else if (n2 == 4) {
                HsoLog.i("TODO HEAL hp=" + hsoState.hp + "/" + hsoState.hpMax);
            } else if (n2 == 5) {
                HsoAutoFarm.resumeAuto();
                if (guildQuestOn || dailyQuestOn) {
                    // Auto NV (bang/thuong): dam bao Auto game bat de danh quai/nhat ngoc.
                    ADAPTER.enableGameAuto();
                }
                if (!HsoCombat.specialOn && !HsoCombat.autoMine && !HsoSpeed.on()) {
                    HsoCombat.tick(hsoState, l2);
                }
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("tick: " + throwable);
        }
    }

    private static int harvestedMap = -1;

    /** Thu hoach danh sach cong THAT cua map hien tai (moi map 1 lan, khi da doc duoc cong). */
    private static void tryHarvest(HsoState s) {
        try {
            if (s.mapId == harvestedMap || s.portalCount <= 0) {
                return;
            }
            int[] ids = new int[s.portalCount];
            int n = 0;
            for (int i = 0; i < s.portalCount; ++i) {
                int id = HsoMapGraph.idByName(s.portalName[i]);
                if (id >= 0 && id != s.mapId) {
                    ids[n++] = id;
                }
            }
            if (n == 0) {
                return;
            }
            HsoMapGraph.harvest(s.mapId, ids, n, n == s.portalCount);
            harvestedMap = s.mapId;
        } catch (Throwable t) {
            // ignore
        }
    }

    private static void onMapChanged(HsoState hsoState, long l2) {
        int n2;
        if (lastMapId == -1) {
            lastMapId = hsoState.mapId;
            mapEnterMs = l2;
            return;
        }
        if (lastMapId == hsoState.mapId) {
            return;
        }
        HsoLog.i("MAP " + lastMapId + " (" + HsoMapGraph.name(lastMapId) + ") -> " + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ")" + (pendingDest >= 0 ? " | du kien " + pendingDest : ""));
        if (manualOn) {
            // Qua map: hien bong bong tin nhan tren dau thay cho hop thong bao.
            ADAPTER.say("Qua map: " + HsoMapGraph.name(hsoState.mapId));
        }
        if (pendingDest >= 0) {
            HsoMapGraph.learn(lastMapId, hsoState.mapId, pendingPx, pendingPy);
            if (hsoState.mapId == pendingDest) {
                HsoLog.i("goback: qua cong dung map " + hsoState.mapId);
            } else {
                HsoLog.i("goback: cong dan sang map " + hsoState.mapId + " (du kien " + pendingDest + ")");
                HsoMapGraph.markBad(lastMapId, pendingDest);
            }
        } else if (!lastDead && (n2 = HsoAutoFarm.nearestLastPortal(lastX, lastY, 64)) >= 0) {
            HsoMapGraph.learn(lastMapId, hsoState.mapId, lastPortalX[n2], lastPortalY[n2]);
            HsoLog.i("graph: hoc canh " + lastMapId + " -> " + hsoState.mapId + " qua cong (" + lastPortalX[n2] + "," + lastPortalY[n2] + ")");
        }
        pendingDest = -1;
        if (gobackActive && hsoState.mapId == HsoAutoFarm.spot.mapId) {
            HsoLog.i("goback: da ve map farm " + hsoState.mapId + ", di toi (" + HsoAutoFarm.spot.x + "," + HsoAutoFarm.spot.y + ")");
        }
        lastMapId = hsoState.mapId;
        mapEnterMs = l2;
    }

    private static int nearestLastPortal(int n2, int n3, int n4) {
        int n5 = -1;
        int n6 = n4 + 1;
        for (int i2 = 0; i2 < lastPortalCount; ++i2) {
            int n7 = HsoAdapter.dist(n2, n3, lastPortalX[i2], lastPortalY[i2]);
            if (n7 >= n6) continue;
            n6 = n7;
            n5 = i2;
        }
        return n5;
    }

    private static void snapshot(HsoState hsoState) {
        lastX = hsoState.x;
        lastY = hsoState.y;
        lastDead = hsoState.isDead;
        if (!hsoState.isDead) {
            lastAliveMap = hsoState.mapId;
            lastAliveX = hsoState.x;
            lastAliveY = hsoState.y;
            lastAliveChannel = hsoState.channel;
            if (!navAutoOff) {
                autoWasOn = hsoState.autoOn;
            }
        }
        lastPortalCount = hsoState.portalCount;
        for (int i2 = 0; i2 < hsoState.portalCount && i2 < lastPortalX.length; ++i2) {
            HsoAutoFarm.lastPortalX[i2] = hsoState.portalX[i2];
            HsoAutoFarm.lastPortalY[i2] = hsoState.portalY[i2];
        }
    }

    private static void learnLiveEdges(HsoState hsoState) {
        int n2;
        if (hsoState.portalCount == 0) {
            return;
        }
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            n2 = HsoMapGraph.idByName(hsoState.portalName[i2]);
            if (n2 < 0 || n2 == hsoState.mapId) continue;
            HsoMapGraph.add(hsoState.mapId, n2);
        }
        if (System.currentTimeMillis() - lastPortalLog > 10000L) {
            lastPortalLog = System.currentTimeMillis();
            StringBuffer stringBuffer = new StringBuffer();
            for (n2 = 0; n2 < hsoState.portalCount; ++n2) {
                stringBuffer.append(" [").append(n2).append("](").append(hsoState.portalX[n2]).append(',').append(hsoState.portalY[n2]).append(")=").append(hsoState.portalName[n2]);
            }
            HsoLog.i("portals map " + hsoState.mapId + ":" + stringBuffer.toString());
        }
    }

    private static void handleDeath(HsoState hsoState, long l2) {
        if (deadSince == 0L) {
            deadSince = l2;
            reviveTries = 0;
            lastReviveAt = 0L;
            if (l2 - deathWindowStart > 600000L) {
                deathWindowStart = l2;
                deathCount = 0;
            }
            HsoLog.i("DEAD lan " + ++deathCount + " tai map " + hsoState.mapId + " (" + HsoMapGraph.name(hsoState.mapId) + ") | hp=" + hsoState.hp + " db=" + hsoState.db + " started=" + started + " manual=" + manualOn + " auto=" + hsoState.autoOn + " spot=" + (spot == null ? "-" : (spot.mapId + "(" + spot.x + "," + spot.y + ") khu=" + spot.channel)));
            if (deathCount > 5 && !mineGoback) {
                HsoLog.e("chet qua 5 lan trong 10 phut -> dung mod");
                started = false;
                gobackActive = false;
                manualOn = false;
                ADAPTER.stopMoving();
                return;
            }
            if (deathCount == 6 && mineGoback) {
                // "Giu mo": theo yeu cau, KHONG tu dung - van hoi sinh va quay lai om mo.
                HsoLog.e("canh bao: chet >5 lan/10 phut (Giu mo) - van tiep tuc quay lai");
            }
        }
        // Chi hoi sinh khi co che do auto (Tu danh / Auto NV bang / Auto NV thuong / Giu mo), va KHONG tu tao spot.
        if (!manualOn && !mineGoback && !guildQuestOn && !dailyQuestOn) {
            return;
        }
        boolean canGoback = spot != null;
        // Goback/Giu mo: hen sau khi hoi sinh se tu dieu huong ve spot.
        if ((manualOn || mineGoback) && canGoback) {
            resumeAfterDeath = true;
            resumeSince = l2;
            HsoLog.i("HSO goback: resume pending deaths=" + deathCount + " spot=" + spot.mapId
                    + "(" + spot.x + "," + spot.y + ")");
        }
        // Bong bong tren dau (lap lai moi ~2.5s).
        if (l2 - lastNotice > 2500L) {
            lastNotice = l2;
            ADAPTER.say(canGoback ? "Dang ve lang hoi sinh..." : "Dang hoi sinh tai cho...");
        }
        if (l2 - deadSince < 1500L) {
            return;
        }
        if (lastReviveAt != 0L && l2 - lastReviveAt < 5000L) {
            return;
        }
        if (reviveTries >= 4) {
            if (l2 - lastLog >= 3000L) {
                HsoLog.e("khong hoi sinh duoc sau " + reviveTries + " lan thu, thu lai");
                lastLog = l2;
                reviveTries = 0;
            }
            return;
        }
        // Co diem da luu -> ve lang roi di bo ve diem; khong co diem -> hoi sinh tai cho.
        byte by2 = canGoback ? (byte)0 : (byte)1;
        if (!HsoConfig.ALLOW_VILLAGE_REVIVE) {
            by2 = 1;
        }
        // Auto NV bang tren map quai manh: uu tien ve lang de thoat khoi bai quai.
        if ((guildQuestOn || dailyQuestOn) && HsoConfig.ALLOW_VILLAGE_REVIVE) {
            by2 = 0;
        }
        gobackActive = by2 == 0 && canGoback;
        pendingDest = -1;
        ADAPTER.stopMoving();
        try {
            if (cy.g != null) {
                if (by2 == 0) {
                    cy.g.a(3, 0);
                } else {
                    cy.g.a(1, 0);
                }
            } else {
                gr.a().c(by2);
            }
            lastReviveAt = l2;
            ++reviveTries;
            HsoLog.i("REVIVE try=" + reviveTries + " " + (by2 == 0 ? "ve lang (0)" : "hoi sinh tai cho (1)")
                    + (spot == null ? " | chua co diem" : " | spot map " + spot.mapId + " (" + HsoMapGraph.name(spot.mapId) + ")"));
            if (by2 == 0) {
                ADAPTER.say("Dang ve lang hoi sinh...");
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("revive: " + throwable);
        }
    }

    private static void handleZone(HsoState hsoState, long l2) {
        if (l2 - lastZoneAt < 2500L) {
            return;
        }
        lastZoneAt = l2;
        if (HsoAutoFarm.spot.channel < 0) {
            return;
        }

        // Tim "bang khu": NPC ten chua khu/chuyen..., hoac cong ten "khu".
        int board = HsoAutoFarm.findZoneBoard(hsoState);
        int bx = -1;
        int by = -1;
        if (board >= 0) {
            bx = hsoState.npcX[board];
            by = hsoState.npcY[board];
        } else {
            int p = HsoAutoFarm.findZonePortal(hsoState);
            if (p >= 0) {
                bx = hsoState.portalX[p];
                by = hsoState.portalY[p];
            }
        }

        if (bx >= 0 && by >= 0) {
            HsoAutoFarm.zoneBoardValid = true;
            HsoAutoFarm.zoneBoardX = bx;
            HsoAutoFarm.zoneBoardY = by;
            int d = HsoAdapter.dist(hsoState.x, hsoState.y, bx, by);
            if (d > 40) {
                // Phai toi gan bang moi doi khu duoc.
                HsoAutoFarm.navDisableAuto();
                ADAPTER.moveTo(bx, by);
                HsoLog.i("di toi bang khu (" + bx + "," + by + ") d=" + d);
                return;
            }
            ADAPTER.stopMoving();
        } else {
            HsoAutoFarm.zoneBoardValid = false;
            if (l2 - lastNoRouteLog > 8000L) {
                lastNoRouteLog = l2;
                HsoAutoFarm.logMapObjects(hsoState);
            }
        }

        // Da co danh sach khu (server tra ve) -> chon dung khu da luu.
        if (hsoState.zoneCount > 0) {
            int idx = HsoAutoFarm.pickZoneIndex(hsoState);
            if (idx >= 0) {
                ADAPTER.closeMenu();
                ADAPTER.switchZone(idx);
                HsoAutoFarm.zoneBoardValid = false;
                zoneTalkTries = 0;
                zoneSwitching = true;
                zoneSwitchFrom = hsoState.channel;
                zoneSwitchAt = l2;
                HsoLog.i("khu " + hsoState.channel + " -> khu da luu " + HsoAutoFarm.spot.channel + " (index " + idx + ")");
                return;
            }
        }

        // Chua co danh sach: bam bang khu (neu la NPC) hoac xin danh sach truc tiep.
        if (board >= 0) {
            if (++zoneTalkTries > 6) {
                HsoLog.e("bam bang khu nhieu lan van khong co danh sach -> bo qua khu");
                HsoAutoFarm.spot.channel = -1;
                HsoAutoFarm.zoneBoardValid = false;
                return;
            }
            ADAPTER.talkTo(hsoState.npcId[board], hsoState.npcCq[board]);
            HsoLog.i("bam bang khu \"" + hsoState.npcName[board] + "\" (da toi gan)");
        } else if (l2 - lastZoneDirect > 4000L) {
            lastZoneDirect = l2;
            ADAPTER.requestZoneList();
            HsoLog.i("xin danh sach khu / doi khu truc tiep -> " + HsoAutoFarm.spot.channel);
        }
    }

    /** Tim NPC "bang khu": ten chua khu/vuc/zone/area hoac "chuyen"/"dich chuyen". */
    private static int findZoneBoard(HsoState s) {
        for (int i = 0; i < s.npcCount; ++i) {
            String n = s.npcName[i];
            if (n == null) {
                continue;
            }
            String low = n.toLowerCase();
            if (low.indexOf("khu") >= 0 || low.indexOf("vuc") >= 0
                    || low.indexOf("zone") >= 0 || low.indexOf("area") >= 0
                    || low.indexOf("chuy") >= 0 || low.indexOf("dich chuyen") >= 0
                    || low.indexOf("dichchuyen") >= 0) {
                return i;
            }
        }
        return -1;
    }

    /** Tim cong co ten "khu" (mot so map dat bang khu nhu mot cong). */
    private static int findZonePortal(HsoState s) {
        for (int i = 0; i < s.portalCount; ++i) {
            String n = s.portalName[i];
            if (n == null) {
                continue;
            }
            String low = n.toLowerCase();
            if (low.indexOf("khu") >= 0 || low.indexOf("chuy") >= 0
                    || low.indexOf("zone") >= 0 || low.indexOf("area") >= 0) {
                return i;
            }
        }
        return -1;
    }

    /** Tim index khu trong danh sach (uu tien khop id ge.F, sau do coi channel la index). */
    private static int pickZoneIndex(HsoState s) {
        int target = HsoAutoFarm.spot.channel;
        for (int i = 0; i < s.zoneCount; ++i) {
            if (s.zoneIds[i] == target) {
                return i;
            }
        }
        if (target >= 0 && target < s.zoneCount) {
            return target;
        }
        return -1;
    }

    /** Log tat ca NPC (cQ, ten, toa do) de nguoi dung chi ra "bang khu" nao. */
    private static void logMapObjects(HsoState s) {
        try {
            StringBuffer sb = new StringBuffer();
            t all = cy.k;
            if (all != null) {
                int n = all.a();
                for (int i = 0; i < n; ++i) {
                    Object o = all.a(i);
                    if (o instanceof bj) {
                        bj b = (bj)o;
                        sb.append(" [cq=").append(b.cQ).append("]\"").append(b.cX).append("\"(")
                                .append(b.bg).append(",").append(b.bh).append(")");
                    }
                }
            }
            HsoLog.e("chua thay bang khu. objects map " + s.mapId + ":" + sb.toString());
        } catch (Throwable th) {
            HsoLog.e("logMapObjects: " + th);
        }
    }

    private static void resumeAuto() {
        navAutoOff = false;
        try {
            if (autoWasOn && cm.p < 0) {
                cm.p = 0;
                cm.fX = true;
                HsoLog.i("bat lai Auto cua game");
            }
        }
        catch (Throwable throwable) {
            HsoLog.e("resumeAuto: " + throwable);
        }
    }

    /** Tam tat Auto de mod tu di (nho lai trang thai de bat lai sau). */
    private static void navDisableAuto() {
        if (!navAutoOff) {
            navAutoOff = true;
            ADAPTER.disableGameAuto();
            HsoLog.i("Auto cua game: TAM TAT de mod tu di");
        }
    }

    /** Cho HsoQuest: mo hoi thoai NPC bang ac() (giong click). */
    static boolean talkNpcObj(int id) {
        return ADAPTER.talkNpcObj(id);
    }

    /** Cho HsoQuest: di toi (x,y) va tam tat Auto de khong bi keo di. */
    static boolean questMoveTo(int x, int y) {
        navDisableAuto();
        return ADAPTER.moveTo(x, y);
    }

    /** Start/continue map-graph navigation for a quest; normal tick owns the actual movement. */
    static boolean questRouteToMap(int mapId) {
        if (!HsoMapGraph.valid(mapId)) return false;
        HsoState s = ADAPTER.readState();
        if (!s.loading && s.mapId == mapId) return true;
        if (goMapTarget != mapId) {
            goMapTarget = mapId;
            questRouteTarget = mapId;
            goMapHold = false;
            pendingDest = -1;
            lastPortalMove = 0L;
            HsoLog.i("Auto NV: BFS route map=" + mapId + " (" + HsoMapGraph.name(mapId) + ")");
        }
        return true;
    }

    static boolean questRouteActive(int mapId) {
        return goMapTarget == mapId;
    }

    static void cancelQuestRoute() {
        if (questRouteTarget >= 0 && goMapTarget == questRouteTarget) {
            goMapTarget = -1;
            goMapHold = false;
            pendingDest = -1;
            lastPortalMove = 0L;
            ADAPTER.stopMoving();
            resumeAuto();
        }
        questRouteTarget = -1;
    }

    static void questResumeAuto() {
        resumeAuto();
    }

    /** Public cho HsoQuest: bat Auto cua game (de danh quai/nhat nguyen lieu). */
    public static void gameAuto() {
        try {
            ADAPTER.enableGameAuto();
        } catch (Throwable t) {
            // ignore
        }
    }

    /** Cho HsoQuest: dung di chuyen. */
    static void stopMove() {
        ADAPTER.stopMoving();
    }

    /** Cho HsoCombat: co dang di chuyen theo lo trinh (GoMap/Goback) khong. */
    public static boolean isNavigating() {
        return goMapTarget >= 0 || gobackActive;
    }

    private static void doGoTo(HsoState hsoState, long l2, int targetMap) {
        boolean bl2;
        if (hsoState.mapId == targetMap) {
            gobackActive = true;
            return;
        }
        int n2 = HsoMapGraph.nextHop(hsoState.mapId, targetMap);
        if (n2 < 0) {
            // Chua biet duong: neu dang o lang thi thu di vao cong gan nhat de hoc duong,
            // den map khac thi dung yen cho (tranh di loan).
            if (hsoState.mapId == 0 && hsoState.portalCount > 0) {
                if (!hsoState.moving && l2 - lastPortalMove > 1200L) {
                    lastPortalMove = l2;
                    pendingDest = -1;
                    int px = hsoState.portalX[0];
                    int py = hsoState.portalY[0];
                    int best = HsoAdapter.dist(hsoState.x, hsoState.y, px, py);
                    for (int i = 1; i < hsoState.portalCount; ++i) {
                        int d = HsoAdapter.dist(hsoState.x, hsoState.y, hsoState.portalX[i], hsoState.portalY[i]);
                        if (d < best) {
                            best = d;
                            px = hsoState.portalX[i];
                            py = hsoState.portalY[i];
                        }
                    }
                    HsoAutoFarm.navDisableAuto();
                    boolean ok = ADAPTER.moveTo(px, py);
                    if (l2 - lastNoRouteLog > 5000L) {
                        lastNoRouteLog = l2;
                        HsoLog.i("GO_MAP: chua biet duong, thu qua cong gan nhat (" + px + "," + py + ") "
                                + (ok ? "ok" : "khong toi duoc"));
                        ADAPTER.say("Chua biet duong, dang do duong...");
                    }
                }
                return;
            }
            if (!HsoQuest.isWorking()) {
                int r = HsoNav.step(hsoState.mapId, targetMap, l2, mapEnterMs);
                if (r == HsoNav.R_MOVING) {
                    targetMap = HsoNav.fMap;
                    n2 = HsoMapGraph.nextHop(hsoState.mapId, targetMap);
                } else if (r == HsoNav.R_WAIT) {
                    return;
                } else {
                    logNoRoute(hsoState, targetMap, l2);
                    return;
                }
            } else {
                logNoRoute(hsoState, targetMap, l2);
                return;
            }
        }
        if (HsoBoat.needed(hsoState, n2)) {
            HsoBoat.tick(hsoState, l2);
            return;
        }
        int[] nArray = HsoAutoFarm.findPortal(hsoState, n2);
        if (nArray == null) {
            HsoMapGraph.markBad(hsoState.mapId, n2);
            if (l2 - lastNoRouteLog > 2000L) {
                lastNoRouteLog = l2;
                HsoLog.e("GO_MAP: map " + hsoState.mapId + " khong co cong sang map " + n2 + " (" + HsoMapGraph.name(n2) + ")");
            }
            return;
        }
        int n3 = nArray[0];
        int n4 = nArray[1];
        boolean bl3 = HsoAdapter.dist(hsoState.x, hsoState.y, n3, n4) <= 30;
        boolean bl4 = bl2 = pendingDest == n2 && l2 - pendingSince > 2500L && l2 - lastPortalMove > 8000L;
        if (!hsoState.moving && l2 - lastPortalMove > 700L || bl2) {
            lastPortalMove = l2;
            pendingDest = n2;
            pendingPx = n3;
            pendingPy = n4;
            pendingSince = l2;
            HsoAutoFarm.navDisableAuto();
            boolean bl5 = ADAPTER.moveTo(n3, n4);
            HsoLog.i("GO_MAP: map " + hsoState.mapId + " -> " + n2 + " (" + HsoMapGraph.name(n2) + ") qua cong (" + n3 + "," + n4 + ")" + (bl3 ? " [dang dung tai cong]" : "") + (bl5 ? "" : " [path=null, thu lai]"));
        }
    }

    /** Log "khong co duong" co gioi han tan suat (5s/lan). */
    private static void logNoRoute(HsoState s, int target, long now) {
        if (now - lastNoRouteLog <= 5000L) {
            return;
        }
        lastNoRouteLog = now;
        HsoLog.e("GO_MAP: khong co duong cur=" + s.mapId + " (" + HsoMapGraph.name(s.mapId)
                + ") -> " + target + " (" + HsoMapGraph.name(target)
                + ") nav=" + (HsoNav.blocked(now) ? "cooldown/gaveup" : "none")
                + " " + HsoMapGraph.describe(s.mapId, target, null));
    }

    private static int[] findPortal(HsoState hsoState, int n2) {
        int n3;
        int[] nArray = new int[2];
        if (HsoMapGraph.learnedPortal(hsoState.mapId, n2, nArray) && (n3 = HsoAutoFarm.nearestPortal(hsoState, nArray[0], nArray[1], 64)) >= 0) {
            return new int[]{hsoState.portalX[n3], hsoState.portalY[n3]};
        }
        n3 = -1;
        int n4 = 0x40000000;
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            int n5;
            if (!HsoMapGraph.nameMatches(n2, hsoState.portalName[i2]) || (n5 = HsoAdapter.dist(hsoState.x, hsoState.y, hsoState.portalX[i2], hsoState.portalY[i2])) >= n4) continue;
            n4 = n5;
            n3 = i2;
        }
        if (n3 >= 0) {
            return new int[]{hsoState.portalX[n3], hsoState.portalY[n3]};
        }
        if (hsoState.portalCount == 1) {
            return new int[]{hsoState.portalX[0], hsoState.portalY[0]};
        }
        return null;
    }

    private static int nearestPortal(HsoState hsoState, int n2, int n3, int n4) {
        int n5 = -1;
        int n6 = n4 + 1;
        for (int i2 = 0; i2 < hsoState.portalCount; ++i2) {
            int n7 = HsoAdapter.dist(n2, n3, hsoState.portalX[i2], hsoState.portalY[i2]);
            if (n7 >= n6) continue;
            n6 = n7;
            n5 = i2;
        }
        return n5;
    }

    private static void doGoSpot(HsoState hsoState, long l2) {
        if (!hsoState.moving && l2 - lastMoveAt > 800L) {
            lastMoveAt = l2;
            HsoAutoFarm.navDisableAuto();
            if (ADAPTER.moveTo(HsoAutoFarm.spot.x, HsoAutoFarm.spot.y)) {
                moveFails = 0;
            } else if (++moveFails >= 3) {
                moveFails = 0;
                lastMoveAt = l2 + 5000L;
                HsoLog.e("GO_SPOT: khong tim duoc duong, thu lai sau 5s");
            }
        }
    }

    static {
        lastAction = -1;
        lastMapId = -1;
        lastAliveMap = -1;
        lastPortalX = new int[16];
        lastPortalY = new int[16];
        pendingDest = -1;
    }
}

