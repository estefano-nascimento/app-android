package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcf {

    @Nullable
    private final Object zza;

    @Nullable
    private final Object zzb;
    private final byte[] zzc;
    private final zztt zzd;
    private final int zze;
    private final String zzf;
    private final zzbj zzg;
    private final int zzh;

    zzcf(@Nullable Object obj, @Nullable Object obj2, byte[] bArr, int i, zztt zzttVar, int i2, String str, zzbj zzbjVar) {
        this.zza = obj;
        this.zzb = obj2;
        this.zzc = Arrays.copyOf(bArr, bArr.length);
        this.zzh = i;
        this.zzd = zzttVar;
        this.zze = i2;
        this.zzf = str;
        this.zzg = zzbjVar;
    }

    @Nullable
    public final byte[] zzg() {
        byte[] bArr = this.zzc;
        if (bArr == null) {
            return null;
        }
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final int zzh() {
        return this.zzh;
    }

    public final String zzf() {
        return this.zzf;
    }

    @Nullable
    public final Object zze() {
        return this.zzb;
    }

    @Nullable
    public final Object zzd() {
        return this.zza;
    }

    public final zztt zzc() {
        return this.zzd;
    }

    public final zzbj zzb() {
        return this.zzg;
    }

    public final int zza() {
        return this.zze;
    }
}
