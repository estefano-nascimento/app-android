package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlt extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        zzqw<?> zzqwVarZzi;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = zzqwVarArr[1];
        boolean z = zzqwVar instanceof zzrh;
        Preconditions.checkArgument(z || !zzri.zzj(zzqwVar));
        Preconditions.checkArgument(!zzri.zzi(zzqwVar));
        Preconditions.checkArgument(true ^ zzri.zzi(zzqwVar2));
        String strZzd = zzju.zzd(zzqwVar2);
        if (zzqwVar instanceof zzrd) {
            zzrd zzrdVar = (zzrd) zzqwVar;
            if ("length".equals(strZzd)) {
                return new zzqy(Double.valueOf(zzrdVar.zzk().size()));
            }
            double dZzb = zzju.zzb(zzqwVar2);
            if (dZzb == Math.floor(dZzb)) {
                int i = (int) dZzb;
                if (strZzd.equals(Integer.toString(i)) && (zzqwVarZzi = zzrdVar.zzi(i)) != zzra.zze) {
                    return zzqwVarZzi;
                }
            }
        } else if (z) {
            zzrh zzrhVar = (zzrh) zzqwVar;
            if ("length".equals(strZzd)) {
                return new zzqy(Double.valueOf(zzrhVar.zzk().length()));
            }
            double dZzb2 = zzju.zzb(zzqwVar2);
            if (dZzb2 == Math.floor(dZzb2)) {
                int i2 = (int) dZzb2;
                if (strZzd.equals(Integer.toString(i2))) {
                    return zzrhVar.zzi(i2);
                }
            }
            return zzra.zze;
        }
        return zzqwVar.zzb(strZzd);
    }
}
