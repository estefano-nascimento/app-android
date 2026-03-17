package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzsx extends zzagg implements zzahq {
    private zzsx() {
        super(zzta.zzb);
    }

    public final int zza() {
        return ((zzta) this.zza).zza();
    }

    public final zzsx zzb(zzsz zzszVar) {
        zzm();
        zzta.zzk((zzta) this.zza, zzszVar);
        return this;
    }

    public final zzsx zzc(int i) {
        zzm();
        ((zzta) this.zza).zzd = i;
        return this;
    }

    public final zzsz zzd(int i) {
        return ((zzta) this.zza).zzd(i);
    }

    public final List zze() {
        return Collections.unmodifiableList(((zzta) this.zza).zzh());
    }

    /* synthetic */ zzsx(zzsw zzswVar) {
        super(zzta.zzb);
    }
}
