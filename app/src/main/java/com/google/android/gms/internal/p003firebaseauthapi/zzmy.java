package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes9.dex */
final class zzmy extends zzle {
    zzmy(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzle
    public final /* synthetic */ Object zza(zzahp zzahpVar) throws GeneralSecurityException {
        zzro zzroVar = (zzro) zzahpVar;
        int iZzf = zzroVar.zzf().zzf();
        SecretKeySpec secretKeySpec = new SecretKeySpec(zzroVar.zzg().zzq(), "HMAC");
        int iZza = zzroVar.zzf().zza();
        int i = iZzf - 2;
        if (i == 1) {
            return new zzvo(new zzvn("HMACSHA1", secretKeySpec), iZza);
        }
        if (i == 2) {
            return new zzvo(new zzvn("HMACSHA384", secretKeySpec), iZza);
        }
        if (i == 3) {
            return new zzvo(new zzvn("HMACSHA256", secretKeySpec), iZza);
        }
        if (i == 4) {
            return new zzvo(new zzvn("HMACSHA512", secretKeySpec), iZza);
        }
        if (i == 5) {
            return new zzvo(new zzvn("HMACSHA224", secretKeySpec), iZza);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
