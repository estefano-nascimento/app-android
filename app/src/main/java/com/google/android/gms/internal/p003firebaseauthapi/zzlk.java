package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzlk extends zzkh {
    private final Class zza;

    @SafeVarargs
    protected zzlk(Class cls, Class cls2, zzle... zzleVarArr) {
        super(cls, zzleVarArr);
        this.zza = cls2;
    }

    public abstract zzahp zzg(zzahp zzahpVar) throws GeneralSecurityException;
}
