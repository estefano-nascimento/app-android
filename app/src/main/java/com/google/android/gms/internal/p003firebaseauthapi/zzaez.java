package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
final class zzaez extends zzafc {
    private final int zzc;

    zzaez(byte[] bArr, int i, int i2) {
        super(bArr);
        zzl(0, i2, bArr.length);
        this.zzc = i2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafc, com.google.android.gms.internal.p003firebaseauthapi.zzaff
    final byte zzb(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafc
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafc, com.google.android.gms.internal.p003firebaseauthapi.zzaff
    protected final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafc, com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final byte zza(int i) {
        int i2 = this.zzc;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.zza[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzafc, com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final int zzd() {
        return this.zzc;
    }
}
