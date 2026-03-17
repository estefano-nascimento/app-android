package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmh extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        double dZzb = zzju.zzb(zzqwVarArr[0]);
        double dZzb2 = zzju.zzb(zzqwVarArr[1]);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        if ((Double.isInfinite(dZzb) && dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) || (dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && Double.isInfinite(dZzb2))) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        if (Double.isInfinite(dZzb) || Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(true != (((((double) Double.compare(dZzb, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (((double) Double.compare(dZzb, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) < 0) ^ (((double) Double.compare(dZzb2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY));
        }
        return new zzqy(Double.valueOf(dZzb * dZzb2));
    }
}
