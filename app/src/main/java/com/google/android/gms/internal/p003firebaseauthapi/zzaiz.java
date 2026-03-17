package com.google.android.gms.internal.p003firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class zzaiz extends zzajb {
    zzaiz(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final double zza(Object obj, long j) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final float zzb(Object obj, long j) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final void zzc(Object obj, long j, boolean z) {
        if (zzajc.zzb) {
            zzajc.zzD(obj, j, z ? (byte) 1 : (byte) 0);
        } else {
            zzajc.zzE(obj, j, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final void zzd(Object obj, long j, byte b) {
        if (zzajc.zzb) {
            zzajc.zzD(obj, j, b);
        } else {
            zzajc.zzE(obj, j, b);
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final void zze(Object obj, long j, double d) {
        this.zza.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final void zzf(Object obj, long j, float f) {
        this.zza.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final boolean zzg(Object obj, long j) {
        return zzajc.zzb ? zzajc.zzt(obj, j) : zzajc.zzu(obj, j);
    }
}
