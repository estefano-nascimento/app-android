package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjh {
    public static final byte[] zza = zzc(1, 0);
    public static final byte[] zzb = zzc(2, 32);
    public static final byte[] zzc = zzc(2, 16);
    public static final byte[] zzd = zzc(2, 17);
    public static final byte[] zze = zzc(2, 18);
    public static final byte[] zzf = zzc(2, 1);
    public static final byte[] zzg = zzc(2, 2);
    public static final byte[] zzh = zzc(2, 3);
    public static final byte[] zzi = zzc(2, 1);
    public static final byte[] zzj = zzc(2, 2);
    public static final byte[] zzk = zzc(2, 3);
    public static final byte[] zzl = new byte[0];
    private static final byte[] zzm = "KEM".getBytes(zzlw.zza);
    private static final byte[] zzn = "HPKE".getBytes(zzlw.zza);
    private static final byte[] zzo = "HPKE-v1".getBytes(zzlw.zza);

    static void zza(zzsc zzscVar) throws GeneralSecurityException {
        if (zzscVar.zzf() == 2 || zzscVar.zzf() == 1) {
            throw new GeneralSecurityException("Invalid KEM param: ".concat(zzrw.zza(zzscVar.zzf())));
        }
        String str = "UNRECOGNIZED";
        if (zzscVar.zze() == 2 || zzscVar.zze() == 1) {
            int iZze = zzscVar.zze();
            if (iZze == 2) {
                str = "KDF_UNKNOWN";
            } else if (iZze == 3) {
                str = "HKDF_SHA256";
            } else if (iZze == 4) {
                str = "HKDF_SHA384";
            } else if (iZze == 5) {
                str = "HKDF_SHA512";
            }
            throw new GeneralSecurityException("Invalid KDF param: ".concat(str));
        }
        if (zzscVar.zzd() == 2 || zzscVar.zzd() == 1) {
            int iZzd = zzscVar.zzd();
            if (iZzd == 2) {
                str = "AEAD_UNKNOWN";
            } else if (iZzd == 3) {
                str = "AES_128_GCM";
            } else if (iZzd == 4) {
                str = "AES_256_GCM";
            } else if (iZzd == 5) {
                str = "CHACHA20_POLY1305";
            }
            throw new GeneralSecurityException("Invalid AEAD param: ".concat(str));
        }
    }

    static byte[] zzb(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        return zzuk.zzb(zzn, bArr, bArr2, bArr3);
    }

    public static byte[] zzc(int i, int i2) {
        byte[] bArr = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) ((i2 >> (((i - i3) - 1) * 8)) & 255);
        }
        return bArr;
    }

    static byte[] zzd(byte[] bArr) throws GeneralSecurityException {
        return zzuk.zzb(zzm, bArr);
    }

    static byte[] zze(String str, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        return zzuk.zzb(zzo, bArr2, str.getBytes(zzlw.zza), bArr);
    }

    static byte[] zzf(String str, byte[] bArr, byte[] bArr2, int i) throws GeneralSecurityException {
        return zzuk.zzb(zzc(2, i), zzo, bArr2, str.getBytes(zzlw.zza), bArr);
    }

    static int zzg(int i) throws GeneralSecurityException {
        int i2 = i - 2;
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 3) {
            return 2;
        }
        if (i2 == 4) {
            return 3;
        }
        throw new GeneralSecurityException("Unrecognized NIST HPKE KEM identifier");
    }
}
