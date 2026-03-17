package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes9.dex */
final class zzes {
    private final zzds<com.google.android.gms.internal.gtm.zzak> zza;
    private final com.google.android.gms.internal.gtm.zzak zzb;

    public final int zza() {
        int iZzX = this.zza.zza().zzX();
        com.google.android.gms.internal.gtm.zzak zzakVar = this.zzb;
        return iZzX + (zzakVar == null ? 0 : zzakVar.zzX());
    }

    public final zzds<com.google.android.gms.internal.gtm.zzak> zzc() {
        return this.zza;
    }

    public final com.google.android.gms.internal.gtm.zzak zzb() {
        return this.zzb;
    }

    public zzes(zzds<com.google.android.gms.internal.gtm.zzak> zzdsVar, com.google.android.gms.internal.gtm.zzak zzakVar) {
        this.zza = zzdsVar;
        this.zzb = zzakVar;
    }
}
