package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public class IESParameters implements CipherParameters {
    private byte[] derivation;
    private byte[] encoding;
    private int macKeySize;

    public int getMacKeySize() {
        return this.macKeySize;
    }

    public byte[] getEncodingV() {
        return Arrays.clone(this.encoding);
    }

    public byte[] getDerivationV() {
        return Arrays.clone(this.derivation);
    }

    public IESParameters(byte[] bArr, byte[] bArr2, int i) {
        this.derivation = Arrays.clone(bArr);
        this.encoding = Arrays.clone(bArr2);
        this.macKeySize = i;
    }
}
