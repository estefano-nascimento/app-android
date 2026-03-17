package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class zzfr extends IOException {
    zzfr() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzfr(String str, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th);
    }

    zzfr(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
