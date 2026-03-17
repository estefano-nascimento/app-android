package com.google.android.gms.internal.p003firebaseauthapi;

import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.util.Arrays;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes9.dex */
public final class zzju {
    static final byte[][] zza = {new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new byte[]{-32, -21, 122, 124, 59, 65, -72, -82, Ascii.SYN, 86, -29, -6, -15, -97, -60, 106, -38, 9, -115, -21, -100, 50, -79, -3, -122, 98, 5, Ascii.SYN, 95, 73, -72, 0}, new byte[]{95, -100, -107, PSSSigner.TRAILER_IMPLICIT, -93, 80, -116, 36, -79, -48, -79, 85, -100, -125, ByteSourceJsonBootstrapper.UTF8_BOM_1, 91, 4, 68, 92, -60, 88, Ascii.FS, -114, -122, -40, 34, 78, -35, -48, -97, 17, 87}, new byte[]{-20, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-19, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}, new byte[]{-18, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 127}};

    public static void zza(long[] jArr, byte[] bArr, byte[] bArr2) throws InvalidKeyException {
        int i = 32;
        if (bArr2.length != 32) {
            throw new InvalidKeyException("Public key length is not 32-byte");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr2, 32);
        bArrCopyOf[31] = (byte) (bArrCopyOf[31] & 127);
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            byte[][] bArr3 = zza;
            if (MessageDigest.isEqual(bArr3[i3], bArrCopyOf)) {
                throw new InvalidKeyException("Banned public key: ".concat(zzvj.zza(bArr3[i3])));
            }
        }
        long[] jArrZzk = zzjw.zzk(bArrCopyOf);
        long[] jArr2 = new long[19];
        long[] jArr3 = new long[19];
        jArr3[0] = 1;
        long[] jArr4 = new long[19];
        jArr4[0] = 1;
        long[] jArr5 = new long[19];
        long[] jArr6 = new long[19];
        long[] jArr7 = new long[19];
        jArr7[0] = 1;
        long[] jArr8 = new long[19];
        long[] jArr9 = new long[19];
        jArr9[0] = 1;
        int i4 = 10;
        System.arraycopy(jArrZzk, 0, jArr2, 0, 10);
        int i5 = 0;
        while (i5 < i) {
            int i6 = bArr[31 - i5] & 255;
            while (i2 < 8) {
                int i7 = (i6 >> (7 - i2)) & 1;
                zzb(jArr4, jArr2, i7);
                zzb(jArr5, jArr3, i7);
                long[] jArrCopyOf = Arrays.copyOf(jArr4, i4);
                int i8 = i6;
                long[] jArr10 = new long[19];
                long[] jArr11 = new long[19];
                int i9 = i5;
                long[] jArr12 = new long[19];
                int i10 = i2;
                long[] jArr13 = new long[19];
                long[] jArr14 = new long[19];
                long[] jArr15 = jArr9;
                long[] jArr16 = new long[19];
                long[] jArr17 = new long[19];
                zzjw.zzi(jArr4, jArr4, jArr5);
                zzjw.zzh(jArr5, jArrCopyOf, jArr5);
                long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
                zzjw.zzi(jArr2, jArr2, jArr3);
                zzjw.zzh(jArr3, jArrCopyOf2, jArr3);
                zzjw.zzb(jArr13, jArr2, jArr5);
                zzjw.zzb(jArr14, jArr4, jArr3);
                zzjw.zze(jArr13);
                zzjw.zzd(jArr13);
                zzjw.zze(jArr14);
                zzjw.zzd(jArr14);
                long[] jArr18 = jArr2;
                System.arraycopy(jArr13, 0, jArrCopyOf2, 0, 10);
                zzjw.zzi(jArr13, jArr13, jArr14);
                zzjw.zzh(jArr14, jArrCopyOf2, jArr14);
                zzjw.zzg(jArr17, jArr13);
                zzjw.zzg(jArr16, jArr14);
                zzjw.zzb(jArr14, jArr16, jArrZzk);
                zzjw.zze(jArr14);
                zzjw.zzd(jArr14);
                System.arraycopy(jArr17, 0, jArr6, 0, 10);
                System.arraycopy(jArr14, 0, jArr7, 0, 10);
                zzjw.zzg(jArr11, jArr4);
                zzjw.zzg(jArr12, jArr5);
                zzjw.zzb(jArr8, jArr11, jArr12);
                zzjw.zze(jArr8);
                zzjw.zzd(jArr8);
                zzjw.zzh(jArr12, jArr11, jArr12);
                Arrays.fill(jArr10, 10, 18, 0L);
                zzjw.zzf(jArr10, jArr12, 121665L);
                zzjw.zzd(jArr10);
                zzjw.zzi(jArr10, jArr10, jArr11);
                zzjw.zzb(jArr15, jArr12, jArr10);
                zzjw.zze(jArr15);
                zzjw.zzd(jArr15);
                zzb(jArr8, jArr6, i7);
                zzb(jArr15, jArr7, i7);
                i2 = i10 + 1;
                jArr2 = jArr6;
                i6 = i8;
                i5 = i9;
                jArr6 = jArr18;
                i4 = 10;
                long[] jArr19 = jArr7;
                jArr7 = jArr3;
                jArr3 = jArr19;
                long[] jArr20 = jArr8;
                jArr8 = jArr4;
                jArr4 = jArr20;
                jArr9 = jArr5;
                jArr5 = jArr15;
            }
            i5++;
            i = 32;
            i2 = 0;
            i4 = 10;
        }
        int i11 = i4;
        long[] jArr21 = new long[i11];
        long[] jArr22 = new long[i11];
        long[] jArr23 = new long[i11];
        long[] jArr24 = new long[i11];
        long[] jArr25 = new long[i11];
        long[] jArr26 = new long[i11];
        long[] jArr27 = new long[i11];
        long[] jArr28 = new long[i11];
        long[] jArr29 = new long[i11];
        long[] jArr30 = new long[i11];
        long[] jArr31 = jArr2;
        long[] jArr32 = new long[i11];
        zzjw.zzg(jArr22, jArr5);
        zzjw.zzg(jArr32, jArr22);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zza(jArr23, jArr30, jArr5);
        zzjw.zza(jArr24, jArr23, jArr22);
        zzjw.zzg(jArr30, jArr24);
        zzjw.zza(jArr25, jArr30, jArr23);
        zzjw.zzg(jArr30, jArr25);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zza(jArr26, jArr30, jArr25);
        zzjw.zzg(jArr30, jArr26);
        zzjw.zzg(jArr32, jArr30);
        for (int i12 = 2; i12 < 10; i12 += 2) {
            zzjw.zzg(jArr30, jArr32);
            zzjw.zzg(jArr32, jArr30);
        }
        zzjw.zza(jArr27, jArr32, jArr26);
        zzjw.zzg(jArr30, jArr27);
        zzjw.zzg(jArr32, jArr30);
        for (int i13 = 2; i13 < 20; i13 += 2) {
            zzjw.zzg(jArr30, jArr32);
            zzjw.zzg(jArr32, jArr30);
        }
        zzjw.zza(jArr30, jArr32, jArr27);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zzg(jArr30, jArr32);
        for (int i14 = 2; i14 < 10; i14 += 2) {
            zzjw.zzg(jArr32, jArr30);
            zzjw.zzg(jArr30, jArr32);
        }
        zzjw.zza(jArr28, jArr30, jArr26);
        zzjw.zzg(jArr30, jArr28);
        zzjw.zzg(jArr32, jArr30);
        for (int i15 = 2; i15 < 50; i15 += 2) {
            zzjw.zzg(jArr30, jArr32);
            zzjw.zzg(jArr32, jArr30);
        }
        zzjw.zza(jArr29, jArr32, jArr28);
        zzjw.zzg(jArr32, jArr29);
        zzjw.zzg(jArr30, jArr32);
        for (int i16 = 2; i16 < 100; i16 += 2) {
            zzjw.zzg(jArr32, jArr30);
            zzjw.zzg(jArr30, jArr32);
        }
        zzjw.zza(jArr32, jArr30, jArr29);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zzg(jArr32, jArr30);
        for (int i17 = 2; i17 < 50; i17 += 2) {
            zzjw.zzg(jArr30, jArr32);
            zzjw.zzg(jArr32, jArr30);
        }
        zzjw.zza(jArr30, jArr32, jArr28);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zzg(jArr30, jArr32);
        zzjw.zzg(jArr32, jArr30);
        zzjw.zza(jArr21, jArr32, jArr24);
        zzjw.zza(jArr, jArr4, jArr21);
        long[] jArr33 = new long[10];
        long[] jArr34 = new long[10];
        long[] jArr35 = new long[11];
        long[] jArr36 = new long[11];
        long[] jArr37 = new long[11];
        zzjw.zza(jArr33, jArrZzk, jArr);
        zzjw.zzi(jArr34, jArrZzk, jArr);
        long[] jArr38 = new long[10];
        jArr38[0] = 486662;
        zzjw.zzi(jArr36, jArr34, jArr38);
        zzjw.zza(jArr36, jArr36, jArr3);
        zzjw.zzi(jArr36, jArr36, jArr31);
        zzjw.zza(jArr36, jArr36, jArr33);
        zzjw.zza(jArr36, jArr36, jArr31);
        zzjw.zzf(jArr35, jArr36, 4L);
        zzjw.zzd(jArr35);
        zzjw.zza(jArr36, jArr33, jArr3);
        zzjw.zzh(jArr36, jArr36, jArr3);
        zzjw.zza(jArr37, jArr34, jArr31);
        zzjw.zzi(jArr36, jArr36, jArr37);
        zzjw.zzg(jArr36, jArr36);
        if (!MessageDigest.isEqual(zzjw.zzj(jArr35), zzjw.zzj(jArr36))) {
            throw new IllegalStateException("Arithmetic error in curve multiplication with the public key: ".concat(zzvj.zza(bArr2)));
        }
    }

    static void zzb(long[] jArr, long[] jArr2, int i) {
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = (-i) & (((int) jArr2[i2]) ^ ((int) jArr[i2]));
            jArr[i2] = r2 ^ i3;
            jArr2[i2] = i3 ^ ((int) jArr2[i2]);
        }
    }
}
