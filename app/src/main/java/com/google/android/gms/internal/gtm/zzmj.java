package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmj extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 1) {
            z = true;
        } else if (length == 2) {
            z = true;
            length = 2;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarArr[0]).zzk();
        int iZza = length == 2 ? (int) zzju.zza(zzqwVarArr[1]) : 0;
        return (iZza < 0 || iZza >= strZzk.length()) ? new zzrh("") : new zzrh(String.valueOf(strZzk.charAt(iZza)));
    }
}
