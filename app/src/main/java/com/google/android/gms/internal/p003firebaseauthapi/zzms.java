package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzms implements zzck {
    private static final zzms zza = new zzms();

    static void zzd() throws GeneralSecurityException {
        zzco.zzj(zza);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzck
    public final /* synthetic */ Object zzc(zzcj zzcjVar) throws GeneralSecurityException {
        if (zzcjVar.zza() == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        Iterator it = zzcjVar.zzd().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                ((zzcf) it2.next()).zzd();
            }
        }
        return new zzmr(zzcjVar, null);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzck
    public final Class zzb() {
        return zzmp.class;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzck
    public final Class zza() {
        return zzmp.class;
    }

    private zzms() {
    }
}
