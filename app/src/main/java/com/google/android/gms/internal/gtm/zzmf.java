package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmf extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        double dZzb = zzju.zzb(zzqwVarArr[0]);
        double dZzb2 = zzju.zzb(zzqwVarArr[1]);
        if (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        if (Double.isInfinite(dZzb) && Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(Double.NaN));
        }
        boolean z = (((double) Double.compare(dZzb, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ^ (((double) Double.compare(dZzb2, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (Double.isInfinite(dZzb) && !Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(true != z ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY));
        }
        if (!Double.isInfinite(dZzb) && Double.isInfinite(dZzb2)) {
            return new zzqy(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        }
        if (dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? new zzqy(Double.valueOf(Double.NaN)) : new zzqy(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        }
        if (Double.isInfinite(dZzb) || dZzb == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dZzb2 != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return new zzqy(Double.valueOf(dZzb / dZzb2));
        }
        return new zzqy(Double.valueOf(true != z ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY));
    }
}
