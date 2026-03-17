package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzair extends RuntimeException {
    public zzair(zzahp zzahpVar) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzags zza() {
        return new zzags(getMessage());
    }
}
