package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public final class zzca {
    private static final CopyOnWriteArrayList zza = new CopyOnWriteArrayList();

    public static zzbz zza(String str) throws GeneralSecurityException {
        for (zzbz zzbzVar : zza) {
            if (zzbzVar.zzb(str)) {
                return zzbzVar;
            }
        }
        throw new GeneralSecurityException("No KMS client does support: ".concat(String.valueOf(str)));
    }
}
