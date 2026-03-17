package org.bouncycastle.pqc.crypto.sphincsplus;

/* JADX INFO: loaded from: classes11.dex */
class SIG_FORS {
    final byte[][] authPath;
    final byte[] sk;

    byte[] getSK() {
        return this.sk;
    }

    public byte[][] getAuthPath() {
        return this.authPath;
    }

    SIG_FORS(byte[] bArr, byte[][] bArr2) {
        this.authPath = bArr2;
        this.sk = bArr;
    }
}
