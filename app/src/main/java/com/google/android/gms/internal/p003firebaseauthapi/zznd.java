package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zznd {
    public static final zznd zza = new zznd("SHA1");
    public static final zznd zzb = new zznd("SHA224");
    public static final zznd zzc = new zznd("SHA256");
    public static final zznd zzd = new zznd("SHA384");
    public static final zznd zze = new zznd("SHA512");
    private final String zzf;

    public final String toString() {
        return this.zzf;
    }

    private zznd(String str) {
        this.zzf = str;
    }
}
