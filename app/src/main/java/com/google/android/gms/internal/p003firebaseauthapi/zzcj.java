package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcj {
    private final ConcurrentMap zza;
    private final List zzb;
    private final zzcf zzc;
    private final Class zzd;
    private final zznx zze;

    public final Collection zzd() {
        return this.zza.values();
    }

    public final List zze(byte[] bArr) {
        List list = (List) this.zza.get(new zzch(bArr, null));
        return list != null ? list : Collections.emptyList();
    }

    public final boolean zzf() {
        return !this.zze.zza().isEmpty();
    }

    public final Class zzc() {
        return this.zzd;
    }

    public final zznx zzb() {
        return this.zze;
    }

    @Nullable
    public final zzcf zza() {
        return this.zzc;
    }

    /* synthetic */ zzcj(ConcurrentMap concurrentMap, List list, zzcf zzcfVar, zznx zznxVar, Class cls, zzci zzciVar) {
        this.zza = concurrentMap;
        this.zzb = list;
        this.zzc = zzcfVar;
        this.zzd = cls;
        this.zze = zznxVar;
    }
}
