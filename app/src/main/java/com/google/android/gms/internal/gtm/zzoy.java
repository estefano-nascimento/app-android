package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoy extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        if (length == 2) {
            z = true;
        } else if (length == 3) {
            z = true;
            length = 3;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        try {
            return new zzqx(Boolean.valueOf(Pattern.compile(zzju.zzd(zzqwVarArr[1]), (length >= 3 && "true".equalsIgnoreCase(zzju.zzd(zzqwVarArr[2]))) ? 66 : 64).matcher(zzju.zzd(zzqwVarArr[0])).find()));
        } catch (PatternSyntaxException unused) {
            return new zzqx(false);
        }
    }
}
