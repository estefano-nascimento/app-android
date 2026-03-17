package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes11.dex */
public class ECNamedCurveGenParameterSpec implements AlgorithmParameterSpec {
    private String name;

    public String getName() {
        return this.name;
    }

    public ECNamedCurveGenParameterSpec(String str) {
        this.name = str;
    }
}
