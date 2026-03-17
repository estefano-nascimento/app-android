package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbt {
    public static zzbs zza(String str) throws GeneralSecurityException {
        zzbs zzbsVar = (zzbs) zzco.zzg().get(str);
        if (zzbsVar != null) {
            return zzbsVar;
        }
        throw new GeneralSecurityException("cannot find key template: ".concat(str));
    }
}
