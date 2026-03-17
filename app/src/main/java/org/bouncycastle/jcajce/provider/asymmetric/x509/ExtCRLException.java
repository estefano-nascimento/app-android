package org.bouncycastle.jcajce.provider.asymmetric.x509;

import java.security.cert.CRLException;

/* JADX INFO: loaded from: classes11.dex */
class ExtCRLException extends CRLException {
    Throwable cause;

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.cause;
    }

    ExtCRLException(String str, Throwable th) {
        super(str);
        this.cause = th;
    }
}
