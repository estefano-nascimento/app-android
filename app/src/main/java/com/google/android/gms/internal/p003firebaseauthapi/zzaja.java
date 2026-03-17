package com.google.android.gms.internal.p003firebaseauthapi;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class zzaja extends zzajb {
    zzaja(Unsafe unsafe) {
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

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.firebase-auth-api.zzajc.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.firebase-auth-api.zzajc.zzj(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.firebase-auth-api.zzajc.zzi(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.firebase-auth-api.zzajc.zzj(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzajb
    public final void zzc(Object obj, long j, boolean z) {
        if (zzajc.zzb) {
            zzajc.zzi(obj, j, z);
        } else {
            zzajc.zzj(obj, j, z);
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
