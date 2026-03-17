package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzld {
    private final Class zza;
    private final Class zzb;

    public abstract Object zza(zzbj zzbjVar) throws GeneralSecurityException;

    public final Class zzd() {
        return this.zzb;
    }

    public final Class zzc() {
        return this.zza;
    }

    public static zzld zzb(zzlb zzlbVar, Class cls, Class cls2) {
        return new zzla(cls, cls2, zzlbVar);
    }

    /* synthetic */ zzld(Class cls, Class cls2, zzlc zzlcVar) {
        this.zza = cls;
        this.zzb = cls2;
    }
}
