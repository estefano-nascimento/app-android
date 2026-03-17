package org.bouncycastle.util.encoders;

/* JADX INFO: loaded from: classes5.dex */
public class EncoderException extends IllegalStateException {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    EncoderException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
