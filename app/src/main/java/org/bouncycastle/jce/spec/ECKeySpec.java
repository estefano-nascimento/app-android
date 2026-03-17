package org.bouncycastle.jce.spec;

import java.security.spec.KeySpec;

/* JADX INFO: loaded from: classes11.dex */
public class ECKeySpec implements KeySpec {
    private ECParameterSpec spec;

    public ECParameterSpec getParams() {
        return this.spec;
    }

    protected ECKeySpec(ECParameterSpec eCParameterSpec) {
        this.spec = eCParameterSpec;
    }
}
