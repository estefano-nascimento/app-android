package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes5.dex */
public class DecoderException extends IllegalStateException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    DecoderException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
