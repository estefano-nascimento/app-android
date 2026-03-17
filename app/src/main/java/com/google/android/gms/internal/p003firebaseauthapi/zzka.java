package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzka {
    private final zzvv zza;
    private final Class zzb;

    public abstract zzbj zza(zzln zzlnVar, @Nullable zzcp zzcpVar) throws GeneralSecurityException;

    public final Class zzd() {
        return this.zzb;
    }

    public final zzvv zzc() {
        return this.zza;
    }

    public static zzka zzb(zzjy zzjyVar, zzvv zzvvVar, Class cls) {
        return new zzjx(zzvvVar, cls, zzjyVar);
    }

    /* synthetic */ zzka(zzvv zzvvVar, Class cls, zzjz zzjzVar) {
        this.zza = zzvvVar;
        this.zzb = cls;
    }
}
