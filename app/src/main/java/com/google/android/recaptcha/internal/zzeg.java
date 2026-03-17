package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzeg extends zzej {
    final char[] zza;

    zzeg(String str, String str2) {
        zzef zzefVar = new zzef("base16()", "0123456789ABCDEF".toCharArray());
        super(zzefVar, null);
        this.zza = new char[512];
        zzdr.zza(zzefVar.zzf.length == 16);
        for (int i = 0; i < 256; i++) {
            this.zza[i] = zzefVar.zza(i >>> 4);
            this.zza[i | 256] = zzefVar.zza(i & 15);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzej, com.google.android.recaptcha.internal.zzek
    final int zza(byte[] bArr, CharSequence charSequence) throws zzei {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            StringBuilder sb = new StringBuilder("Invalid input length ");
            sb.append(length);
            throw new zzei(sb.toString());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            bArr[i2] = (byte) ((this.zzb.zzb(charSequence.charAt(i)) << 4) | this.zzb.zzb(charSequence.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // com.google.android.recaptcha.internal.zzej, com.google.android.recaptcha.internal.zzek
    final void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzdr.zzd(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & 255;
            appendable.append(this.zza[i4]);
            appendable.append(this.zza[i4 | 256]);
        }
    }
}
