package com.google.android.recaptcha.internal;

import java.io.IOException;
import java.math.RoundingMode;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
class zzej extends zzek {
    final zzef zzb;

    @CheckForNull
    final Character zzc;

    zzej(zzef zzefVar, @CheckForNull Character ch) {
        this.zzb = zzefVar;
        if (ch != null && zzefVar.zzd('=')) {
            throw new IllegalArgumentException(zzdu.zza("Padding character %s was already in alphabet", ch));
        }
        this.zzc = ch;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof zzej)) {
            return false;
        }
        zzej zzejVar = (zzej) obj;
        if (!this.zzb.equals(zzejVar.zzb)) {
            return false;
        }
        Character ch = this.zzc;
        Character ch2 = zzejVar.zzc;
        if (ch != ch2) {
            return ch != null && ch.equals(ch2);
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = this.zzb.hashCode();
        Character ch = this.zzc;
        return iHashCode ^ (ch == null ? 0 : ch.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zzb);
        if (8 % this.zzb.zzb != 0) {
            if (this.zzc == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzc);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.recaptcha.internal.zzek
    int zza(byte[] bArr, CharSequence charSequence) throws zzei {
        zzef zzefVar;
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
            long jZzb = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                zzefVar = this.zzb;
                if (i3 >= zzefVar.zzc) {
                    break;
                }
                jZzb <<= zzefVar.zzb;
                if (i + i3 < charSequenceZze.length()) {
                    jZzb |= (long) this.zzb.zzb(charSequenceZze.charAt(i4 + i));
                    i4++;
                }
                i3++;
            }
            int i5 = zzefVar.zzd;
            int i6 = zzefVar.zzb;
            int i7 = (i5 - 1) * 8;
            while (i7 >= (i5 * 8) - (i4 * i6)) {
                bArr[i2] = (byte) ((jZzb >>> i7) & 255);
                i7 -= 8;
                i2++;
            }
            i += this.zzb.zzc;
        }
        return i2;
    }

    @Override // com.google.android.recaptcha.internal.zzek
    void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzdr.zzd(0, i2, bArr.length);
        while (i3 < i2) {
            zzf(appendable, bArr, i3, Math.min(this.zzb.zzd, i2 - i3));
            i3 += this.zzb.zzd;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzek
    final int zzd(int i) {
        zzef zzefVar = this.zzb;
        return zzefVar.zzc * zzem.zza(i, zzefVar.zzd, RoundingMode.CEILING);
    }

    final void zzf(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzdr.zzd(i, i + i2, bArr.length);
        int i3 = 0;
        zzdr.zza(i2 <= this.zzb.zzd);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & 255))) << 8;
        }
        int i5 = this.zzb.zzb;
        while (i3 < i2 * 8) {
            zzef zzefVar = this.zzb;
            appendable.append(zzefVar.zza(zzefVar.zza & ((int) (j >>> ((((i2 + 1) * 8) - i5) - i3)))));
            i3 += this.zzb.zzb;
        }
        if (this.zzc != null) {
            while (i3 < this.zzb.zzd * 8) {
                appendable.append('=');
                i3 += this.zzb.zzb;
            }
        }
    }

    zzej(String str, String str2, @CheckForNull Character ch) {
        this(new zzef(str, str2.toCharArray()), ch);
    }

    @Override // com.google.android.recaptcha.internal.zzek
    final CharSequence zze(CharSequence charSequence) {
        if (this.zzc == null) {
            return charSequence;
        }
        int length = charSequence.length();
        while (true) {
            int i = length - 1;
            if (i < 0 || charSequence.charAt(i) != '=') {
                break;
            }
            length = i;
        }
        return charSequence.subSequence(0, length);
    }

    @Override // com.google.android.recaptcha.internal.zzek
    final int zzc(int i) {
        return (int) (((((long) this.zzb.zzb) * ((long) i)) + 7) / 8);
    }
}
