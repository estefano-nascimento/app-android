package com.google.firebase.auth.internal;

import android.text.TextUtils;
import com.google.android.gms.safetynet.SafetyNetApi;

/* JADX INFO: loaded from: classes10.dex */
public final class zzbw {
    private static final String zza = "zzbw";

    public static boolean zza(SafetyNetApi.AttestationResponse attestationResponse) {
        zzbv zzbvVarZza;
        if (attestationResponse == null || TextUtils.isEmpty(attestationResponse.getJwsResult()) || (zzbvVarZza = zzbv.zza(attestationResponse.getJwsResult())) == null || !zzbvVarZza.zzc()) {
            return false;
        }
        if (TextUtils.isEmpty(zzbvVarZza.zzb())) {
            return true;
        }
        zzbvVarZza.zzb();
        return false;
    }

    private zzbw() {
    }
}
