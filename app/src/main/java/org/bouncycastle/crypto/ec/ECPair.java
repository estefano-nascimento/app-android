package org.bouncycastle.crypto.ec;

import org.bouncycastle.math.ec.ECPoint;

/* JADX INFO: loaded from: classes11.dex */
public class ECPair {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final ECPoint f271x;
    private final ECPoint y;

    public int hashCode() {
        return this.f271x.hashCode() + (this.y.hashCode() * 37);
    }

    public ECPoint getY() {
        return this.y;
    }

    public ECPoint getX() {
        return this.f271x;
    }

    public boolean equals(ECPair eCPair) {
        return eCPair.getX().equals(getX()) && eCPair.getY().equals(getY());
    }

    public boolean equals(Object obj) {
        if (obj instanceof ECPair) {
            return equals((ECPair) obj);
        }
        return false;
    }

    public ECPair(ECPoint eCPoint, ECPoint eCPoint2) {
        this.f271x = eCPoint;
        this.y = eCPoint2;
    }
}
