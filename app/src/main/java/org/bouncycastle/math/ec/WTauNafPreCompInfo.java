package org.bouncycastle.math.ec;

import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes11.dex */
public class WTauNafPreCompInfo implements PreCompInfo {
    protected ECPoint.AbstractF2m[] preComp = null;

    public void setPreComp(ECPoint.AbstractF2m[] abstractF2mArr) {
        this.preComp = abstractF2mArr;
    }

    public ECPoint.AbstractF2m[] getPreComp() {
        return this.preComp;
    }
}
