package org.bouncycastle.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes11.dex */
public class ECPrivateKeySpec extends ECKeySpec {
    private BigInteger d;

    public BigInteger getD() {
        return this.d;
    }

    public ECPrivateKeySpec(BigInteger bigInteger, ECParameterSpec eCParameterSpec) {
        super(eCParameterSpec);
        this.d = bigInteger;
    }
}
