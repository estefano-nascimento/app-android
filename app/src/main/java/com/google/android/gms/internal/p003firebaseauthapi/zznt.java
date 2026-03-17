package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zznt implements zzmp {
    private final zzma zza;

    public zznt(zzma zzmaVar) throws GeneralSecurityException {
        if (!zzhh.zza(1)) {
            throw new GeneralSecurityException("Can not use AES-CMAC in FIPS-mode.");
        }
        this.zza = zzmaVar;
    }
}
