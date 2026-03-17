package org.bouncycastle.jce.provider;

/* JADX INFO: loaded from: classes11.dex */
public class PKIXNameConstraintValidatorException extends Exception {
    private Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    public PKIXNameConstraintValidatorException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }

    public PKIXNameConstraintValidatorException(String str) {
        super(str);
    }
}
