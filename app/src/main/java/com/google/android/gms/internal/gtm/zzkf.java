package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkf extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        int size = zzrdVar.zzk().size();
        zzrdVar.zzm((length + size) - 1);
        for (int i = 1; i < zzqwVarArr.length; i++) {
            zzrdVar.zzl(size, zzqwVarArr[i]);
            size++;
        }
        return new zzqy(Double.valueOf(size));
    }
}
