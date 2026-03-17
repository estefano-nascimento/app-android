package org.bouncycastle.crypto.io;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.crypto.Signer;

/* JADX INFO: loaded from: classes11.dex */
public class SignerOutputStream extends OutputStream {
    protected Signer signer;

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.signer.update(bArr, i, i2);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        this.signer.update((byte) i);
    }

    public Signer getSigner() {
        return this.signer;
    }

    public SignerOutputStream(Signer signer) {
        this.signer = signer;
    }
}
