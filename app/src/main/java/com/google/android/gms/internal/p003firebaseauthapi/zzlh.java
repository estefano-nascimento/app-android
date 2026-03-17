package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
final class zzlh {
    private final Class zza;
    private final Class zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzlh)) {
            return false;
        }
        zzlh zzlhVar = (zzlh) obj;
        return zzlhVar.zza.equals(this.zza) && zzlhVar.zzb.equals(this.zzb);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return this.zza.getSimpleName() + " with primitive type: " + this.zzb.getSimpleName();
    }

    /* synthetic */ zzlh(Class cls, Class cls2, zzlg zzlgVar) {
        this.zza = cls;
        this.zzb = cls2;
    }
}
