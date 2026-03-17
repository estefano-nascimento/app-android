package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmr extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkArgument(true);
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
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        ArrayList arrayList = new ArrayList();
        if (length == 1) {
            arrayList.add(zzqwVarArr[0]);
        } else {
            String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
            String strZzd = zzju.zzd(zzqwVarArr[1]);
            boolean zEquals = strZzd.equals("");
            String[] strArrSplit = strZzk.split(strZzd, true != zEquals ? -1 : 0);
            for (int i = (zEquals && strArrSplit.length > 0 && strArrSplit[0].equals("")) ? 1 : 0; i < strArrSplit.length; i++) {
                arrayList.add(new zzrh(strArrSplit[i]));
            }
        }
        return new zzrd(arrayList);
    }
}
