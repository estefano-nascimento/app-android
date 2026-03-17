package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.common.base.Ascii;
import io.flutter.embedding.android.KeyboardMap;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhe {
    public static byte[] zza(byte[] bArr, byte[] bArr2) {
        long jZzb = zzb(bArr, 0, 0);
        long jZzb2 = zzb(bArr, 3, 2) & 67108611;
        long jZzb3 = zzb(bArr, 6, 4) & 67092735;
        long jZzb4 = zzb(bArr, 9, 6) & 66076671;
        long jZzb5 = zzb(bArr, 12, 8) & 1048575;
        int i = 17;
        byte[] bArr3 = new byte[17];
        long j = 0;
        int i2 = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j5 + ((j10 >> 26) * 5);
                long j13 = j12 & 67108863;
                long j14 = j13 + 5;
                long j15 = (j2 & 67108863) + (j12 >> 26);
                long j16 = (j14 >> 26) + j15;
                long j17 = (j16 >> 26) + j7;
                long j18 = j9 + (j17 >> 26);
                long j19 = (j11 + (j18 >> 26)) - 67108864;
                long j20 = j19 >> 63;
                long j21 = ~j20;
                long j22 = (j15 & j20) | (j16 & 67108863 & j21);
                long j23 = (j7 & j20) | (j17 & 67108863 & j21);
                long j24 = (j9 & j20) | (j18 & 67108863 & j21);
                long jZzc = (((j13 & j20) | (j14 & 67108863 & j21) | (j22 << 26)) & KeyboardMap.kValueMask) + zzc(bArr, 16);
                long jZzc2 = zzc(bArr, 20);
                long jZzc3 = zzc(bArr, 24);
                long jZzc4 = zzc(bArr, 28);
                byte[] bArr4 = new byte[16];
                zzd(bArr4, jZzc & KeyboardMap.kValueMask, 0);
                long j25 = (((j22 >> 6) | (j23 << 20)) & KeyboardMap.kValueMask) + jZzc2 + (jZzc >> 32);
                zzd(bArr4, j25 & KeyboardMap.kValueMask, 4);
                long j26 = (((j24 << 14) | (j23 >> 12)) & KeyboardMap.kValueMask) + jZzc3 + (j25 >> 32);
                zzd(bArr4, j26 & KeyboardMap.kValueMask, 8);
                zzd(bArr4, ((((j24 >> 18) | (((j20 & j11) | (j19 & j21)) << 8)) & KeyboardMap.kValueMask) + jZzc4 + (j26 >> 32)) & KeyboardMap.kValueMask, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i, (byte) 0);
            }
            long j27 = jZzb5 * 5;
            long j28 = jZzb4 * 5;
            long j29 = jZzb3 * 5;
            long jZzb6 = j5 + zzb(bArr3, 0, 0);
            long jZzb7 = j2 + zzb(bArr3, 3, 2);
            long jZzb8 = j + zzb(bArr3, 6, 4);
            long jZzb9 = j3 + zzb(bArr3, 9, 6);
            long jZzb10 = j4 + (zzb(bArr3, 12, 8) | ((long) (bArr3[16] << Ascii.CAN)));
            long j30 = (jZzb6 * jZzb) + (jZzb7 * j27) + (jZzb8 * j28) + (jZzb9 * j29) + (jZzb2 * 5 * jZzb10);
            long j31 = (jZzb6 * jZzb2) + (jZzb7 * jZzb) + (jZzb8 * j27) + (jZzb9 * j28) + (j29 * jZzb10) + (j30 >> 26);
            long j32 = (jZzb6 * jZzb3) + (jZzb7 * jZzb2) + (jZzb8 * jZzb) + (jZzb9 * j27) + (j28 * jZzb10) + (j31 >> 26);
            long j33 = (jZzb6 * jZzb4) + (jZzb7 * jZzb3) + (jZzb8 * jZzb2) + (jZzb9 * jZzb) + (j27 * jZzb10) + (j32 >> 26);
            long j34 = (jZzb6 * jZzb5) + (jZzb7 * jZzb4) + (jZzb8 * jZzb3) + (jZzb9 * jZzb2) + (jZzb10 * jZzb) + (j33 >> 26);
            long j35 = (j30 & 67108863) + ((j34 >> 26) * 5);
            j2 = (j31 & 67108863) + (j35 >> 26);
            i2 += 16;
            j = j32 & 67108863;
            j3 = j33 & 67108863;
            j4 = j34 & 67108863;
            j5 = j35 & 67108863;
            i = 17;
        }
    }

    private static long zzb(byte[] bArr, int i, int i2) {
        return (zzc(bArr, i) >> i2) & 67108863;
    }

    private static long zzc(byte[] bArr, int i) {
        byte b = bArr[i];
        return ((long) (((bArr[i + 3] & 255) << 24) | ((bArr[i + 1] & 255) << 8) | (b & 255) | ((bArr[i + 2] & 255) << 16))) & KeyboardMap.kValueMask;
    }

    private static void zzd(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }
}
