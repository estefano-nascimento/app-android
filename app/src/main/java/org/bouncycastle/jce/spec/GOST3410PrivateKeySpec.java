package org.bouncycastle.jce.spec;

import java.math.BigInteger;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes11.dex */
public class GOST3410PrivateKeySpec implements KeySpec {
    private BigInteger a;
    private BigInteger p;
    private BigInteger q;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f288x;

    public BigInteger getX() {
        return this.f288x;
    }

    public BigInteger getQ() {
        return this.q;
    }

    public BigInteger getP() {
        return this.p;
    }

    public BigInteger getA() {
        return this.a;
    }

    public GOST3410PrivateKeySpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        this.f288x = bigInteger;
        this.p = bigInteger2;
        this.q = bigInteger3;
        this.a = bigInteger4;
    }
}
