/*
 * Decompiled with CFR 0.152.
 */
public final class HsoState {
    public boolean loading;
    public boolean isDead;
    public boolean reviveDialogVisible;
    public boolean autoOn;
    public boolean moving;
    public int mapId;
    public int x;
    public int y;
    public int hp;
    public int hpMax;
    public int db;
    public long gold;
    public int channel;
    public int tileSize = 24;
    public int portalCount;
    public int[] portalX = new int[16];
    public int[] portalY = new int[16];
    public String[] portalName = new String[16];
    public int mobCount;
    public int[] mobId = new int[64];
    public int[] mobTemplate = new int[64];
    public int[] mobX = new int[64];
    public int[] mobY = new int[64];
    public int[] mobHp = new int[64];

    public int hpPct() {
        if (this.hpMax <= 0) {
            return 0;
        }
        return this.hp * 100 / this.hpMax;
    }

    public String toString() {
        return "map=" + this.mapId + " pos=(" + this.x + "," + this.y + ") hp=" + this.hp + "/" + this.hpMax + " dead=" + this.isDead + " mobs=" + this.mobCount;
    }
}

