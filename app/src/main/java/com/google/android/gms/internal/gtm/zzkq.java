package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkq extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkNotNull(zzqwVarArr);
        Preconditions.checkArgument(zzqwVarArr.length >= 3);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        int iZza = (int) zzju.zza(zzqwVarArr[1]);
        int iMax = iZza < 0 ? Math.max(zzrdVar.zzk().size() + iZza, 0) : Math.min(iZza, zzrdVar.zzk().size());
        int iMin = Math.min(Math.max((int) zzju.zza(zzqwVarArr[2]), 0), zzrdVar.zzk().size() - iMax) + iMax;
        ArrayList arrayList = new ArrayList(zzrdVar.zzk().subList(iMax, iMin));
        zzrdVar.zzk().subList(iMax, iMin).clear();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 3; i < zzqwVarArr.length; i++) {
            arrayList2.add(zzqwVarArr[i]);
        }
        zzrdVar.zzk().addAll(iMax, arrayList2);
        return new zzrd(arrayList);
    }
}
