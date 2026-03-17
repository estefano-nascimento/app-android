package com.google.android.recaptcha.internal;

import java.util.HashMap;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbj {
    private final zzbb zza;
    private final zzn zzb;
    private final zzbi zzc;
    private byte zzd;
    private final HashMap zze;

    public zzbj(zzbb zzbbVar, zzn zznVar) {
        this.zza = zzbbVar;
        this.zzb = zznVar;
        zzbi zzbiVar = new zzbi();
        this.zzc = zzbiVar;
        this.zzd = (byte) RangesKt.random(new IntRange(1, 127), Random.INSTANCE);
        HashMap map = new HashMap();
        this.zze = map;
        zzbiVar.zze(173, map);
    }

    public final void zze() {
        this.zzc.zzd();
        this.zzc.zze(173, this.zze);
    }

    public final void zzg(int i, Object obj) {
        this.zze.put(Integer.valueOf(i - 2), obj);
    }

    public final void zzf(byte b) {
        this.zzd = b;
    }

    public final zzbi zzd() {
        return this.zzc;
    }

    public final zzbb zzc() {
        return this.zza;
    }

    public final zzn zzb() {
        return this.zzb;
    }

    public final byte zza() {
        return this.zzd;
    }
}
