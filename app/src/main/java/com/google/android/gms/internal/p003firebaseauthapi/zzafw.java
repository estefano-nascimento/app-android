package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzafw {
    private final Object zza;
    private final int zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzafw)) {
            return false;
        }
        zzafw zzafwVar = (zzafw) obj;
        return this.zza == zzafwVar.zza && this.zzb == zzafwVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }

    zzafw(Object obj, int i) {
        this.zza = obj;
        this.zzb = i;
    }
}
