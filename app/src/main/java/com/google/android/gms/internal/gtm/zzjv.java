package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzjv implements zzjt {
    protected abstract zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr);

    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr != null);
        zzqw<?>[] zzqwVarArr2 = new zzqw[zzqwVarArr.length];
        for (int i = 0; i < zzqwVarArr.length; i++) {
            Preconditions.checkArgument(zzqwVarArr[i] != null);
            Preconditions.checkArgument(zzqwVarArr[i] != zzra.zzb);
            Preconditions.checkArgument(zzqwVarArr[i] != zzra.zzc);
            zzqwVarArr2[i] = zzri.zzc(zzibVar, zzqwVarArr[i]);
            Preconditions.checkArgument(true);
            Preconditions.checkArgument(zzqwVarArr2[i] != zzra.zzb);
            Preconditions.checkArgument(zzqwVarArr2[i] != zzra.zzc);
        }
        zzqw<?> zzqwVarZza = zza(zzibVar, zzqwVarArr2);
        Preconditions.checkState(zzqwVarZza != null);
        return zzqwVarZza;
    }
}
