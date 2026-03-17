package org.bouncycastle.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes11.dex */
public class ECPrivateKeyParameters extends ECKeyParameters {
    private final BigInteger d;

    public BigInteger getD() {
        return this.d;
    }

    public ECPrivateKeyParameters(BigInteger bigInteger, ECDomainParameters eCDomainParameters) {
        super(true, eCDomainParameters);
        this.d = eCDomainParameters.validatePrivateScalar(bigInteger);
    }
}
