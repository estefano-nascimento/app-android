package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
class zzff extends zzfe {
    protected final byte[] zza;

    zzff(byte[] bArr) {
        this.zza = bArr;
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzfi) || zzd() != ((zzfi) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzff)) {
            return obj.equals(this);
        }
        zzff zzffVar = (zzff) obj;
        int iZzl = zzl();
        int iZzl2 = zzffVar.zzl();
        if (iZzl != 0 && iZzl2 != 0 && iZzl != iZzl2) {
            return false;
        }
        int iZzd = zzd();
        if (iZzd > zzffVar.zzd()) {
            int iZzd2 = zzd();
            StringBuilder sb = new StringBuilder("Length too large: ");
            sb.append(iZzd);
            sb.append(iZzd2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (iZzd > zzffVar.zzd()) {
            int iZzd3 = zzffVar.zzd();
            StringBuilder sb2 = new StringBuilder("Ran off end of other: 0, ");
            sb2.append(iZzd);
            sb2.append(", ");
            sb2.append(iZzd3);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (!(zzffVar instanceof zzff)) {
            return zzffVar.zzg(0, iZzd).equals(zzg(0, iZzd));
        }
        byte[] bArr = this.zza;
        byte[] bArr2 = zzffVar.zza;
        zzffVar.zzc();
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

    @Override // com.google.android.recaptcha.internal.zzfi
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    byte zzb(int i) {
        return this.zza[i];
    }

    protected int zzc() {
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    protected void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, 0, bArr, 0, i3);
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    protected final int zzf(int i, int i2, int i3) {
        return zzhn.zzb(i, this.zza, 0, i3);
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    public final zzfi zzg(int i, int i2) {
        int iZzk = zzk(0, i2, zzd());
        return iZzk == 0 ? zzfi.zzb : new zzfc(this.zza, 0, iZzk);
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    final void zzi(zzey zzeyVar) throws IOException {
        ((zzfq) zzeyVar).zzc(this.zza, 0, zzd());
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    public final boolean zzj() {
        return zzkl.zzf(this.zza, 0, zzd());
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    protected final String zzh(Charset charset) {
        return new String(this.zza, 0, zzd(), charset);
    }

    @Override // com.google.android.recaptcha.internal.zzfi
    public int zzd() {
        return this.zza.length;
    }
}
