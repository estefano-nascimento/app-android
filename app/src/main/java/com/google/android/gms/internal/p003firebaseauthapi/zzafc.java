package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
class zzafc extends zzafb {
    protected final byte[] zza;

    zzafc(byte[] bArr) {
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzaff) || zzd() != ((zzaff) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzafc)) {
            return obj.equals(this);
        }
        zzafc zzafcVar = (zzafc) obj;
        int iZzm = zzm();
        int iZzm2 = zzafcVar.zzm();
        if (iZzm != 0 && iZzm2 != 0 && iZzm != iZzm2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzafcVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + iZzd + zzd());
        }
        if (iZzd > zzafcVar.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iZzd + ", " + zzafcVar.zzd());
        }
        if (!(zzafcVar instanceof zzafc)) {
            return zzafcVar.zzg(0, iZzd).equals(zzg(0, iZzd));
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzafcVar.zza;
        zzafcVar.zzc();
        int i = 0;
        int i2 = 0;
        while (i < iZzd) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    protected void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    protected final int zzf(int i, int i2, int i3) {
        return zzagq.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final zzaff zzg(int i, int i2) {
        int iZzl = zzl(0, i2, zzd());
        return iZzl == 0 ? zzaff.zzb : new zzaez(this.zza, 0, iZzl);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final zzafl zzh() {
        return zzafl.zzH(this.zza, 0, zzd(), true);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    final void zzj(zzaev zzaevVar) throws IOException {
        zzaevVar.zza(this.zza, 0, zzd());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public final boolean zzk() {
        return zzajh.zzf(this.zza, 0, zzd());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    protected final String zzi(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaff
    public int zzd() {
        return this.zza.length;
    }
}
