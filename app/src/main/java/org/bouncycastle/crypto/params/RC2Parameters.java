package org.bouncycastle.crypto.params;

/* JADX INFO: loaded from: classes11.dex */
public class RC2Parameters extends KeyParameter {
    private int bits;

    public int getEffectiveKeyBits() {
        return this.bits;
    }

    public RC2Parameters(byte[] bArr, int i) {
        super(bArr);
        this.bits = i;
    }

    public RC2Parameters(byte[] bArr) {
        this(bArr, bArr.length > 128 ? 1024 : bArr.length * 8);
    }
}
