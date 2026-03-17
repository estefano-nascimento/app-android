package com.google.android.gms.internal.measurement;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbd implements zzbf {
    public static int ColorUtilsCompanion;
    public static int IsEnabledMessage;
    private final zzg zza;
    private final String zzb;

    @Override // com.google.android.gms.internal.measurement.zzbf
    public final zzg zza(zzap zzapVar) {
        zzg zzgVarZza = this.zza.zza();
        zzgVarZza.zzf(this.zzb, zzapVar);
        return zzgVarZza;
    }

    public static int IsEnabledMessageCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 7860823;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        ColorUtilsCompanion = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public zzbd(zzg zzgVar, String str) {
        this.zza = zzgVar;
        this.zzb = str;
    }
}
