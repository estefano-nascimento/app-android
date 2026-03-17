package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmd implements zzjt {
    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzra zzraVarZzf;
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 4);
        zzqw zzqwVarZzc = zzri.zzc(zzibVar, zzqwVarArr[3]);
        Preconditions.checkArgument(zzqwVarZzc instanceof zzrd);
        List<zzqw<?>> listZzk = ((zzrd) zzqwVarZzc).zzk();
        zzqw<?> zzqwVar = zzqwVarArr[2];
        Preconditions.checkArgument(zzqwVar instanceof zzqx);
        if (((zzqx) zzqwVar).zzi().booleanValue()) {
            zzra zzraVarZzf2 = zzri.zzf(zzibVar, listZzk);
            if (zzraVarZzf2 == zzra.zzb) {
                return zzra.zze;
            }
            if (zzraVarZzf2.zzj()) {
                return zzraVarZzf2;
            }
        }
        while (zzju.zzg(zzri.zzc(zzibVar, zzqwVarArr[0])) && (zzraVarZzf = zzri.zzf(zzibVar, listZzk)) != zzra.zzb) {
            if (zzraVarZzf.zzj()) {
                return zzraVarZzf;
            }
            zzri.zzc(zzibVar, zzqwVarArr[1]);
        }
        return zzra.zze;
    }
}
