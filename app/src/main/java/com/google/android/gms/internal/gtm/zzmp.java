package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class zzmp extends zzjv {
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
        return Pattern.compile(length < 2 ? "" : zzju.zzd(zzqwVarArr[1])).matcher(((zzrh) zzqwVarArr[0]).zzk()).find() ? new zzqy(Double.valueOf(r5.start())) : new zzqy(Double.valueOf(-1.0d));
    }
}
