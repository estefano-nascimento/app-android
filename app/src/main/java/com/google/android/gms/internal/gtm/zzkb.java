package com.google.android.gms.internal.gtm;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkb extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkNotNull(zzqwVarArr);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z = true;
        } else if (length == 2) {
            length = 2;
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrd);
        List<zzqw<?>> listZzk = ((zzrd) zzqwVarArr[0]).zzk();
        zzqw<?> zzqwVar = length < 2 ? zzra.zze : zzqwVarArr[1];
        String strZzd = zzqwVar == zzra.zze ? "," : zzju.zzd(zzqwVar);
        ArrayList arrayList = new ArrayList();
        for (zzqw<?> zzqwVar2 : listZzk) {
            if (zzqwVar2 == zzra.zzd || zzqwVar2 == zzra.zze) {
                arrayList.add("");
            } else {
                arrayList.add(zzju.zzd(zzqwVar2));
            }
        }
        return new zzrh(TextUtils.join(strZzd, arrayList));
    }
}
