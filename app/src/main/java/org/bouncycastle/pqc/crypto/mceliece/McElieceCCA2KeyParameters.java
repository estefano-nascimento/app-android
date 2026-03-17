package org.bouncycastle.pqc.crypto.mceliece;

import org.bouncycastle.crypto.params.AsymmetricKeyParameter;

/* JADX INFO: loaded from: classes11.dex */
public class McElieceCCA2KeyParameters extends AsymmetricKeyParameter {
    private String params;

    public String getDigest() {
        return this.params;
    }

    public McElieceCCA2KeyParameters(boolean z, String str) {
        super(z);
        this.params = str;
    }
}
