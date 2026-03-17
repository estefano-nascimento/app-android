package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkk extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z = true;
        } else if (length == 3) {
            length = 3;
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        int iZza = (int) zzju.zza(zzqwVarArr[1]);
        int iMax = iZza < 0 ? Math.max(zzrdVar.zzk().size() + iZza, 0) : Math.min(iZza, zzrdVar.zzk().size());
        int size = zzrdVar.zzk().size();
        if (length == 3) {
            int iZza2 = (int) zzju.zza(zzqwVarArr[2]);
            size = iZza2 < 0 ? Math.max(iZza2 + zzrdVar.zzk().size(), 0) : Math.min(iZza2, zzrdVar.zzk().size());
        }
        return new zzrd(new ArrayList(zzrdVar.zzk().subList(iMax, Math.max(iMax, size))));
    }
}
