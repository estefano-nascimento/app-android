package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkm {
    public static final zzny zza = new zzkl(null);

    public static zzoe zza(zzcj zzcjVar) {
        zzbr zzbrVar;
        zzoa zzoaVar = new zzoa();
        zzoaVar.zzb(zzcjVar.zzb());
        Iterator it = zzcjVar.zzd().iterator();
        while (it.hasNext()) {
            for (zzcf zzcfVar : (List) it.next()) {
                int iZzh = zzcfVar.zzh() - 2;
                if (iZzh == 1) {
                    zzbrVar = zzbr.zza;
                } else if (iZzh == 2) {
                    zzbrVar = zzbr.zzb;
                } else {
                    if (iZzh != 3) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    zzbrVar = zzbr.zzc;
                }
                int iZza = zzcfVar.zza();
                String strZzf = zzcfVar.zzf();
                if (strZzf.startsWith("type.googleapis.com/google.crypto.")) {
                    strZzf = strZzf.substring(34);
                }
                zzoaVar.zza(zzbrVar, iZza, strZzf, zzcfVar.zzc().name());
            }
        }
        if (zzcjVar.zza() != null) {
            zzoaVar.zzc(zzcjVar.zza().zza());
        }
        try {
            return zzoaVar.zzd();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
