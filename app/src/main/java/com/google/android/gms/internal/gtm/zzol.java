package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public final class zzol extends zzjv {
    private static final zzqy zza = new zzqy(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
    private static final zzqy zzb = new zzqy(Double.valueOf(2.147483647E9d));

    private static final boolean zzb(zzqw<?> zzqwVar) {
        return (zzqwVar instanceof zzqy) && !Double.isNaN(((zzqy) zzqwVar).zzi().doubleValue());
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        double dDoubleValue;
        double dDoubleValue2;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        zzqw<?> zzqwVar = length > 0 ? zzqwVarArr[0] : zza;
        zzqw<?> zzqwVar2 = length > 1 ? zzqwVarArr[1] : zzb;
        if (zzb(zzqwVar) && zzb(zzqwVar2) && zzju.zzf(zzqwVar, zzqwVar2)) {
            dDoubleValue2 = ((zzqy) zzqwVar).zzi().doubleValue();
            dDoubleValue = ((zzqy) zzqwVar2).zzi().doubleValue();
        } else {
            dDoubleValue = 2.147483647E9d;
            dDoubleValue2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        return new zzqy(Double.valueOf(Math.round((Math.random() * (dDoubleValue - dDoubleValue2)) + dDoubleValue2)));
    }
}
