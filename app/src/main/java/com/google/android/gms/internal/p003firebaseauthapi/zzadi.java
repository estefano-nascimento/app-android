package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzadi {
    public static long zza(String str) {
        Preconditions.checkNotEmpty(str);
        List listZzd = zzaf.zzb(zzn.zzb('.')).zzd(str);
        if (listZzd.size() < 2) {
            throw new RuntimeException("Invalid idToken ".concat(String.valueOf(str)));
        }
        try {
            zzadj zzadjVarZza = zzadj.zza(new String(Base64Utils.decodeUrlSafeNoPadding((String) listZzd.get(1)), "UTF-8"));
            return zzadjVarZza.zzb().longValue() - zzadjVarZza.zzc().longValue();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Unable to decode token", e);
        }
    }
}
