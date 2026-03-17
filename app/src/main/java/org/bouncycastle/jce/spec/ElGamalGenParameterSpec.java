package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes11.dex */
public class ElGamalGenParameterSpec implements AlgorithmParameterSpec {
    private int primeSize;

    public int getPrimeSize() {
        return this.primeSize;
    }

    public ElGamalGenParameterSpec(int i) {
        this.primeSize = i;
    }
}
