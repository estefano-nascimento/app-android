package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdh {
    public static final zzdh zza = new zzdh("SHA1");
    public static final zzdh zzb = new zzdh("SHA224");
    public static final zzdh zzc = new zzdh("SHA256");
    public static final zzdh zzd = new zzdh("SHA384");
    public static final zzdh zze = new zzdh("SHA512");
    private final String zzf;

    public final String toString() {
        return this.zzf;
    }

    private zzdh(String str) {
        this.zzf = str;
    }
}
