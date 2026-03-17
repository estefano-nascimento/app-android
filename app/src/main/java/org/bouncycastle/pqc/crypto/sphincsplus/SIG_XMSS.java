package org.bouncycastle.pqc.crypto.sphincsplus;

/* JADX INFO: loaded from: classes11.dex */
class SIG_XMSS {
    final byte[][] auth;
    final byte[] sig;

    public byte[][] getXMSSAUTH() {
        return this.auth;
    }

    public byte[] getWOTSSig() {
        return this.sig;
    }

    public SIG_XMSS(byte[] bArr, byte[][] bArr2) {
        this.sig = bArr;
        this.auth = bArr2;
    }
}
