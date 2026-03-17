package com.google.android.recaptcha.internal;

import java.io.IOException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
final class zzeh extends zzej {
    zzeh(String str, String str2, @CheckForNull Character ch) {
        zzef zzefVar = new zzef(str, str2.toCharArray());
        super(zzefVar, ch);
        zzdr.zza(zzefVar.zzf.length == 64);
    }

    @Override // com.google.android.recaptcha.internal.zzej, com.google.android.recaptcha.internal.zzek
    final int zza(byte[] bArr, CharSequence charSequence) throws zzei {
        CharSequence charSequenceZze = zze(charSequence);
        if (!this.zzb.zzc(charSequenceZze.length())) {
            int length = charSequenceZze.length();
            StringBuilder sb = new StringBuilder("Invalid input length ");
            sb.append(length);
            throw new zzei(sb.toString());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceZze.length()) {
            int i3 = i2 + 1;
            int iZzb = (this.zzb.zzb(charSequenceZze.charAt(i)) << 18) | (this.zzb.zzb(charSequenceZze.charAt(i + 1)) << 12);
            bArr[i2] = (byte) (iZzb >>> 16);
            int i4 = i + 2;
            if (i4 < charSequenceZze.length()) {
                int i5 = i + 3;
                int iZzb2 = iZzb | (this.zzb.zzb(charSequenceZze.charAt(i4)) << 6);
                int i6 = i2 + 2;
                bArr[i3] = (byte) ((iZzb2 >>> 8) & 255);
                if (i5 < charSequenceZze.length()) {
                    i += 4;
                    i2 += 3;
                    bArr[i6] = (byte) ((iZzb2 | this.zzb.zzb(charSequenceZze.charAt(i5))) & 255);
                } else {
                    i2 = i6;
                    i = i5;
                }
            } else {
                i = i4;
                i2 = i3;
            }
        }
        return i2;
    }

    @Override // com.google.android.recaptcha.internal.zzej, com.google.android.recaptcha.internal.zzek
    final void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzdr.zzd(0, i2, bArr.length);
        for (int i4 = i2; i4 >= 3; i4 -= 3) {
            int i5 = ((bArr[i3] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8) | (bArr[i3 + 2] & 255);
            appendable.append(this.zzb.zza(i5 >>> 18));
            appendable.append(this.zzb.zza((i5 >>> 12) & 63));
            appendable.append(this.zzb.zza((i5 >>> 6) & 63));
            appendable.append(this.zzb.zza(i5 & 63));
            i3 += 3;
        }
        if (i3 < i2) {
            zzf(appendable, bArr, i3, i2 - i3);
        }
    }
}
