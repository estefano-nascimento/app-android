package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzlu {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    /* synthetic */ zzlu(zzlo zzloVar, zzlt zzltVar) {
        this.zza = new HashMap(zzloVar.zza);
        this.zzb = new HashMap(zzloVar.zzb);
        this.zzc = new HashMap(zzloVar.zzc);
        this.zzd = new HashMap(zzloVar.zzd);
    }

    public final zzbj zza(zzln zzlnVar, @Nullable zzcp zzcpVar) throws GeneralSecurityException {
        zzlq zzlqVar = new zzlq(zzlnVar.getClass(), zzlnVar.zzd(), null);
        if (this.zzb.containsKey(zzlqVar)) {
            return ((zzka) this.zzb.get(zzlqVar)).zza(zzlnVar, zzcpVar);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + zzlqVar.toString() + " available");
    }

    public final boolean zzf(zzln zzlnVar) {
        return this.zzb.containsKey(new zzlq(zzlnVar.getClass(), zzlnVar.zzd(), null));
    }
}
