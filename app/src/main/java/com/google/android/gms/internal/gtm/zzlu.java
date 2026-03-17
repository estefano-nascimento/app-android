package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlu extends zzjv {
    public static final zzlu zza = new zzlu();

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = zzqwVarArr[1];
        Preconditions.checkArgument(!zzri.zzi(zzqwVar));
        Preconditions.checkArgument(true ^ zzri.zzi(zzqwVar2));
        String strZzd = zzju.zzd(zzqwVar2);
        if (zzqwVar instanceof zzrd) {
            if ("length".equals(strZzd)) {
                return new zzqx(true);
            }
            double dZzb = zzju.zzb(zzqwVar2);
            if (dZzb == Math.floor(dZzb)) {
                int i = (int) dZzb;
                if (strZzd.equals(Integer.toString(i)) && i >= 0 && i < ((zzrd) zzqwVar).zzk().size()) {
                    return new zzqx(true);
                }
            }
        } else if (zzqwVar instanceof zzrh) {
            if ("length".equals(strZzd)) {
                return new zzqx(true);
            }
            double dZzb2 = zzju.zzb(zzqwVar2);
            if (dZzb2 == Math.floor(dZzb2)) {
                int i2 = (int) dZzb2;
                if (strZzd.equals(Integer.toString(i2)) && i2 >= 0 && i2 < ((zzrh) zzqwVar).zzk().length()) {
                    return new zzqx(true);
                }
            }
            return new zzqx(false);
        }
        return new zzqx(Boolean.valueOf(zzqwVar.zzh(strZzd)));
    }
}
