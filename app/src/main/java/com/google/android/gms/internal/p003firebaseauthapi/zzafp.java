package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzafp extends IOException {
    zzafp() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    public zzafp(String str, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(str)), th);
    }

    zzafp(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
