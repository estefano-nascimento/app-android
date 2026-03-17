package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes5.dex */
public class CryptoException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public CryptoException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public CryptoException(String str) {
        super(str);
    }

    public CryptoException() {
    }
}
