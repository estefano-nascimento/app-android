package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public class FPEParameterSpec implements AlgorithmParameterSpec {
    private final int radix;
    private final byte[] tweak;
    private final boolean useInverse;

    public boolean isUsingInverseFunction() {
        return this.useInverse;
    }

    public byte[] getTweak() {
        return Arrays.clone(this.tweak);
    }

    public int getRadix() {
        return this.radix;
    }

    public FPEParameterSpec(int i, byte[] bArr, boolean z) {
        this.radix = i;
        this.tweak = Arrays.clone(bArr);
        this.useInverse = z;
    }

    public FPEParameterSpec(int i, byte[] bArr) {
        this(i, bArr, false);
    }
}
