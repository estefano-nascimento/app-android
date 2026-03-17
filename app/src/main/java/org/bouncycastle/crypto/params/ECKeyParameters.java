package org.bouncycastle.crypto.params;

/* JADX INFO: loaded from: classes11.dex */
public class ECKeyParameters extends AsymmetricKeyParameter {
    private final ECDomainParameters parameters;

    public ECDomainParameters getParameters() {
        return this.parameters;
    }

    protected ECKeyParameters(boolean z, ECDomainParameters eCDomainParameters) {
        super(z);
        if (eCDomainParameters == null) {
            throw new NullPointerException("'parameters' cannot be null");
        }
        this.parameters = eCDomainParameters;
    }
}
