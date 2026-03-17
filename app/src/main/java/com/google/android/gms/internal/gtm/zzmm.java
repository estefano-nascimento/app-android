package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmm extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z = true;
        } else if (length == 3) {
            z = true;
            length = 3;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        return new zzqy(Double.valueOf(strZzk.lastIndexOf(zzju.zzd(zzqwVarArr[1]), (int) Math.min(Math.max((length != 3 || Double.isNaN(zzju.zzb(zzqwVarArr[2]))) ? Double.POSITIVE_INFINITY : zzju.zza(zzqwVarArr[2]), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), strZzk.length()))));
    }
}
