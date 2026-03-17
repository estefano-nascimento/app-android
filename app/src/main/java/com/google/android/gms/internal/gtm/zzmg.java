package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmg extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 2);
        double dZzb = zzju.zzb(zzqwVarArr[0]);
        double dZzb2 = zzju.zzb(zzqwVarArr[1]);
        return (Double.isNaN(dZzb) || Double.isNaN(dZzb2)) ? new zzqy(Double.valueOf(Double.NaN)) : (Double.isInfinite(dZzb) || dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? new zzqy(Double.valueOf(Double.NaN)) : (Double.isInfinite(dZzb) || !Double.isInfinite(dZzb2)) ? (dZzb != FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dZzb2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || Double.isInfinite(dZzb2)) ? new zzqy(Double.valueOf(dZzb % dZzb2)) : new zzqy(Double.valueOf(dZzb)) : new zzqy(Double.valueOf(dZzb));
    }
}
