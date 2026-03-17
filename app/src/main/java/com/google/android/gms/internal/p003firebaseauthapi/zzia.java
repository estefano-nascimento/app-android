package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzia {
    public static final String zza;

    @Deprecated
    static final zztw zzb;

    @Deprecated
    static final zztw zzc;

    static {
        new zzhp();
        zza = "type.googleapis.com/google.crypto.tink.AesSivKey";
        zzb = zztw.zzb();
        zzc = zztw.zzb();
        try {
            zzie.zze();
            if (zzhi.zzb()) {
                return;
            }
            zzco.zzi(new zzhp(), true);
            int i = zzhz.zza;
            zzhz.zzb(zzkr.zzb());
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
