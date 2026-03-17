package com.google.android.gms.internal.gtm;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zztj {
    public static final /* synthetic */ int zzd = 0;
    private static volatile int zze = 100;
    int zza;
    final int zzb = zze;
    zztk zzc;

    public static int zzs(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    public static long zzt(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public abstract int zza();

    public abstract int zzb(int i) throws zzvk;

    public abstract int zzc() throws IOException;

    public abstract zztd zzd() throws IOException;

    public abstract String zze() throws IOException;

    public abstract String zzf() throws IOException;

    public abstract void zzg(int i) throws zzvk;

    public abstract void zzh(int i);

    public abstract boolean zzi() throws IOException;

    public abstract boolean zzj() throws IOException;

    public abstract boolean zzk(int i) throws IOException;

    /* synthetic */ zztj(zzti zztiVar) {
    }
}
