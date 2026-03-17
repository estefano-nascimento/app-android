package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzra extends zzqw<zzqw<?>> {
    public static final zzra zzb = new zzra("BREAK");
    public static final zzra zzc = new zzra("CONTINUE");
    public static final zzra zzd = new zzra("NULL");
    public static final zzra zze = new zzra("UNDEFINED");
    private final String zzf;
    private final boolean zzg;
    private final zzqw<?> zzh;

    public zzra(zzqw<?> zzqwVar) {
        Preconditions.checkNotNull(zzqwVar);
        this.zzf = "RETURN";
        this.zzg = true;
        this.zzh = zzqwVar;
    }

    public final boolean zzj() {
        return this.zzg;
    }

    public final zzqw zzi() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    public final /* bridge */ /* synthetic */ zzqw<?> zzc() {
        return this.zzh;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    /* JADX INFO: renamed from: toString */
    public final String zzc() {
        return this.zzf;
    }

    private zzra(String str) {
        this.zzf = str;
        this.zzg = false;
        this.zzh = null;
    }
}
