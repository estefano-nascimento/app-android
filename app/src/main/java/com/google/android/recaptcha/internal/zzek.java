package com.google.android.recaptcha.internal;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzek {
    private static final zzek zza = new zzeh("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    private static final zzek zzb = new zzeh("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    private static final zzek zzc = new zzej("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    private static final zzek zzd = new zzej("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    private static final zzek zze = new zzeg("base16()", "0123456789ABCDEF");

    abstract int zza(byte[] bArr, CharSequence charSequence) throws zzei;

    abstract void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException;

    abstract int zzc(int i);

    abstract int zzd(int i);

    public final String zzi(byte[] bArr, int i, int i2) {
        zzdr.zzd(0, i2, bArr.length);
        StringBuilder sb = new StringBuilder(zzd(i2));
        try {
            zzb(sb, bArr, 0, i2);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final byte[] zzj(CharSequence charSequence) {
        try {
            CharSequence charSequenceZze = zze(charSequence);
            int iZzc = zzc(charSequenceZze.length());
            byte[] bArr = new byte[iZzc];
            int iZza = zza(bArr, charSequenceZze);
            if (iZza == iZzc) {
                return bArr;
            }
            byte[] bArr2 = new byte[iZza];
            System.arraycopy(bArr, 0, bArr2, 0, iZza);
            return bArr2;
        } catch (zzei e) {
            throw new IllegalArgumentException(e);
        }
    }

    CharSequence zze(CharSequence charSequence) {
        throw null;
    }

    public static zzek zzh() {
        return zzb;
    }

    public static zzek zzg() {
        return zza;
    }

    zzek() {
    }
}
