package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlf {
    private final Map zza;
    private final Map zzb;

    public zzlf() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
    }

    public final zzlf zza(zzld zzldVar) throws GeneralSecurityException {
        zzlh zzlhVar = new zzlh(zzldVar.zzc(), zzldVar.zzd(), null);
        if (this.zza.containsKey(zzlhVar)) {
            zzld zzldVar2 = (zzld) this.zza.get(zzlhVar);
            if (!zzldVar2.equals(zzldVar) || !zzldVar.equals(zzldVar2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(zzlhVar.toString()));
            }
        } else {
            this.zza.put(zzlhVar, zzldVar);
        }
        return this;
    }

    public final zzlf zzb(zzck zzckVar) throws GeneralSecurityException {
        if (zzckVar == null) {
            throw new NullPointerException("wrapper must be non-null");
        }
        Map map = this.zzb;
        Class clsZzb = zzckVar.zzb();
        if (map.containsKey(clsZzb)) {
            zzck zzckVar2 = (zzck) this.zzb.get(clsZzb);
            if (!zzckVar2.equals(zzckVar) || !zzckVar.equals(zzckVar2)) {
                throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(clsZzb.toString()));
            }
        } else {
            this.zzb.put(clsZzb, zzckVar);
        }
        return this;
    }

    public zzlf(zzlj zzljVar) {
        this.zza = new HashMap(zzljVar.zza);
        this.zzb = new HashMap(zzljVar.zzb);
    }
}
