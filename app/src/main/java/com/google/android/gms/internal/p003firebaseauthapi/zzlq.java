package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzlq {
    private final Class zza;
    private final zzvv zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzlq)) {
            return false;
        }
        zzlq zzlqVar = (zzlq) obj;
        return zzlqVar.zza.equals(this.zza) && zzlqVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return this.zza.getSimpleName() + ", object identifier: " + String.valueOf(this.zzb);
    }

    /* synthetic */ zzlq(Class cls, zzvv zzvvVar, zzlp zzlpVar) {
        this.zza = cls;
        this.zzb = zzvvVar;
    }
}
