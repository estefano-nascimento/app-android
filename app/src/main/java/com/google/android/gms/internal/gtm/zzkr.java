package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkr extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length > 0);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i < zzqwVarArr.length; i++) {
            arrayList.add(zzqwVarArr[i]);
        }
        zzrdVar.zzk().addAll(0, arrayList);
        return new zzqy(Double.valueOf(zzrdVar.zzk().size()));
    }
}
