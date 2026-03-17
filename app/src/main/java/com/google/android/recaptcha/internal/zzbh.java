package com.google.android.recaptcha.internal;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbh {
    public zzm zza;
    private final zzbj zzb;
    private int zzd;
    private final zzbi zze;
    private final zzbb zzf;
    private final zzn zzg;
    private String zzc = "recaptcha.m.Main.rge";
    private final zzm zzh = new zzm();

    public zzbh(zzbj zzbjVar) {
        this.zzb = zzbjVar;
        this.zze = zzbjVar.zzd();
        this.zzf = zzbjVar.zzc();
        this.zzg = zzbjVar.zzb();
    }

    public final void zzg() {
        this.zzb.zze();
    }

    public final void zzj(byte b) {
        this.zzb.zzf(b);
    }

    public final void zzi(int i) {
        this.zzd = i;
    }

    public final void zzh(String str) {
        this.zzc = str;
    }

    public final String zzf() {
        return this.zzc;
    }

    public final zzbi zze() {
        return this.zze;
    }

    public final zzbb zzd() {
        return this.zzf;
    }

    public final zzm zzc() {
        return this.zzh;
    }

    public final int zzb() {
        return this.zzd;
    }

    public final byte zza() {
        return this.zzb.zza();
    }
}
