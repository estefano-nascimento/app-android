package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkg extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        zzqw<?> zzqwVarZzi;
        int i;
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
        Preconditions.checkArgument(zzqwVarArr[1] instanceof zzqz);
        zzrd zzrdVar = (zzrd) zzqwVarArr[0];
        zzqz zzqzVar = (zzqz) zzqwVarArr[1];
        List<zzqw<?>> listZzk = zzrdVar.zzk();
        int size = listZzk.size();
        if (length == 3) {
            zzqwVarZzi = zzqwVarArr[2];
            i = 0;
        } else {
            Preconditions.checkState(size > 0);
            zzqwVarZzi = zzrdVar.zzi(0);
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    i = 1;
                    break;
                }
                if (zzrdVar.zzn(i2)) {
                    zzqwVarZzi = zzrdVar.zzi(i2);
                    i = i2 + 1;
                    break;
                }
                i2++;
            }
            Preconditions.checkState(i2 < size);
        }
        while (i < size && i < zzrdVar.zzk().size()) {
            if (zzrdVar.zzn(i)) {
                zzqwVarZzi = zzqzVar.zzi().zzd(zzibVar, zzqwVarZzi, listZzk.get(i), new zzqy(Double.valueOf(i)), zzrdVar);
            }
            i++;
        }
        return zzqwVarZzi;
    }
}
