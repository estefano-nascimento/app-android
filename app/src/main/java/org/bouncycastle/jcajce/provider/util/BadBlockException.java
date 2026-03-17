package org.bouncycastle.jcajce.provider.util;

import javax.crypto.BadPaddingException;

/* JADX INFO: loaded from: classes11.dex */
public class BadBlockException extends BadPaddingException {
    private final Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public BadBlockException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
