package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmk extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length > 0);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        StringBuilder sb = new StringBuilder(((zzrh) zzqwVarArr[0]).zzk());
        for (int i = 1; i < zzqwVarArr.length; i++) {
            sb.append(zzju.zzd(zzqwVarArr[i]));
        }
        return new zzrh(sb.toString());
    }
}
