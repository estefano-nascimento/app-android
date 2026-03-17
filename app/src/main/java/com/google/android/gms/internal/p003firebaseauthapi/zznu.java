package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zznu implements zzmp {
    private final zzmw zza;

    public zznu(zzmw zzmwVar) throws GeneralSecurityException {
        if (!zzhh.zza(2)) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.zza = zzmwVar;
    }
}
