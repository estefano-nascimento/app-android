package org.bouncycastle.math.ec;

/* JADX INFO: loaded from: classes11.dex */
public class FixedPointPreCompInfo implements PreCompInfo {
    protected ECPoint offset = null;
    protected ECLookupTable lookupTable = null;
    protected int width = -1;

    public void setWidth(int i) {
        this.width = i;
    }

    public void setOffset(ECPoint eCPoint) {
        this.offset = eCPoint;
    }

    public void setLookupTable(ECLookupTable eCLookupTable) {
        this.lookupTable = eCLookupTable;
    }

    public int getWidth() {
        return this.width;
    }

    public ECPoint getOffset() {
        return this.offset;
    }

    public ECLookupTable getLookupTable() {
        return this.lookupTable;
    }
}
