package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzom extends zzjv {
    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        int i = 1;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length >= 2);
        if (zzqwVarArr[0] == zzra.zze || zzqwVarArr[1] == zzra.zze) {
            return zzra.zze;
        }
        String strZzd = zzju.zzd(zzqwVarArr[0]);
        String strZzd2 = zzju.zzd(zzqwVarArr[1]);
        int i2 = (length <= 2 || zzqwVarArr[2] == zzra.zze || !zzju.zzg(zzqwVarArr[2])) ? 64 : 66;
        if (length > 3 && zzqwVarArr[3] != zzra.zze) {
            zzqw<?> zzqwVar = zzqwVarArr[3];
            if (!(zzqwVar instanceof zzqy)) {
                return zzra.zze;
            }
            double dZza = zzju.zza(zzqwVar);
            if (Double.isInfinite(dZza) || dZza < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return zzra.zze;
            }
            i = (int) dZza;
        }
        try {
            Matcher matcher = Pattern.compile(strZzd2, i2).matcher(strZzd);
            String strGroup = (!matcher.find() || matcher.groupCount() < i) ? null : matcher.group(i);
            return strGroup == null ? zzra.zze : new zzrh(strGroup);
        } catch (PatternSyntaxException unused) {
            return zzra.zze;
        }
    }
}
