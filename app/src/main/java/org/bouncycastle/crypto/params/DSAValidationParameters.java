package org.bouncycastle.crypto.params;

import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class DSAValidationParameters {
    private int counter;
    private byte[] seed;
    private int usageIndex;

    public int hashCode() {
        return this.counter ^ Arrays.hashCode(this.seed);
    }

    public int getUsageIndex() {
        return this.usageIndex;
    }

    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }

    public int getCounter() {
        return this.counter;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAValidationParameters)) {
            return false;
        }
        DSAValidationParameters dSAValidationParameters = (DSAValidationParameters) obj;
        if (dSAValidationParameters.counter != this.counter) {
            return false;
        }
        return Arrays.areEqual(this.seed, dSAValidationParameters.seed);
    }

    public DSAValidationParameters(byte[] bArr, int i, int i2) {
        this.seed = Arrays.clone(bArr);
        this.counter = i;
        this.usageIndex = i2;
    }

    public DSAValidationParameters(byte[] bArr, int i) {
        this(bArr, i, -1);
    }
}
