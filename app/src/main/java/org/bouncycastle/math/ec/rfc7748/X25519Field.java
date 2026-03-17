package org.bouncycastle.math.ec.rfc7748;

import com.google.common.base.Ascii;
import org.bouncycastle.math.raw.Mod;

/* JADX INFO: loaded from: classes11.dex */
public abstract class X25519Field {
    private static final int M24 = 16777215;
    private static final int M25 = 33554431;
    private static final int M26 = 67108863;
    private static final int[] P32 = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] ROOT_NEG_ONE = {34513072, 59165138, 4688974, 3500415, 6194736, 33281959, 54535759, 32551604, 163342, 5703241};
    public static final int SIZE = 10;

    public static void zero(int[] iArr) {
        for (int i = 0; i < 10; i++) {
            iArr[i] = 0;
        }
    }

    public static void subOne(int[] iArr) {
        iArr[0] = iArr[0] - 1;
    }

    public static void sub(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] - iArr2[i];
        }
    }

    public static boolean sqrtRatioVar(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = create();
        int[] iArrCreate2 = create();
        mul(iArr, iArr2, iArrCreate);
        sqr(iArr2, iArrCreate2);
        mul(iArrCreate, iArrCreate2, iArrCreate);
        sqr(iArrCreate2, iArrCreate2);
        mul(iArrCreate2, iArrCreate, iArrCreate2);
        int[] iArrCreate3 = create();
        int[] iArrCreate4 = create();
        powPm5d8(iArrCreate2, iArrCreate3, iArrCreate4);
        mul(iArrCreate4, iArrCreate, iArrCreate4);
        int[] iArrCreate5 = create();
        sqr(iArrCreate4, iArrCreate5);
        mul(iArrCreate5, iArr2, iArrCreate5);
        sub(iArrCreate5, iArr, iArrCreate3);
        normalize(iArrCreate3);
        if (isZeroVar(iArrCreate3)) {
            copy(iArrCreate4, 0, iArr3, 0);
            return true;
        }
        add(iArrCreate5, iArr, iArrCreate3);
        normalize(iArrCreate3);
        if (!isZeroVar(iArrCreate3)) {
            return false;
        }
        mul(iArrCreate4, ROOT_NEG_ONE, iArr3);
        return true;
    }

    public static void sqr(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = iArr[9];
        long j = i;
        long j2 = i2 * 2;
        long j3 = i3 * 2;
        long j4 = i2;
        long j5 = i4 * 2;
        long j6 = i5 * 2;
        long j7 = (((long) i3) * j3) + (j * j6) + (j4 * j5);
        long j8 = i4;
        long j9 = i6;
        long j10 = i7 * 2;
        long j11 = i8 * 2;
        long j12 = i7;
        long j13 = i9 * 2;
        long j14 = i10 * 2;
        long j15 = (((long) i8) * j11) + (j9 * j14) + (j12 * j13);
        long j16 = i9;
        long j17 = (j * j) - (((j10 * j14) + (j13 * j11)) * 38);
        long j18 = (j * j2) - (((j11 * j14) + (j16 * j16)) * 38);
        long j19 = ((j * j3) + (j4 * j4)) - ((j16 * j14) * 38);
        long j20 = ((j2 * j3) + (j * j5)) - ((((long) i10) * j14) * 38);
        long j21 = ((j2 * j6) + (j5 * j3)) - (j9 * j9);
        long j22 = ((j3 * j6) + (j8 * j8)) - (j9 * j10);
        long j23 = (j8 * j6) - ((j9 * j11) + (j12 * j12));
        long j24 = (((long) i5) * j6) - ((j11 * j10) + (j9 * j13));
        int i11 = i2 + i7;
        int i12 = i3 + i8;
        int i13 = i4 + i9;
        int i14 = i5 + i10;
        long j25 = i + i6;
        long j26 = i11 * 2;
        long j27 = i12 * 2;
        long j28 = i11;
        long j29 = i13 * 2;
        long j30 = i14 * 2;
        long j31 = i13;
        long j32 = j24 + (((j26 * j27) + (j25 * j29)) - j20);
        int i15 = (int) j32;
        long j33 = (j32 >> 26) + (((((((long) i12) * j27) + (j25 * j30)) + (j28 * j29)) - j7) - j15);
        int i16 = (int) j33;
        long j34 = j17 + ((((j33 >> 25) + ((j26 * j30) + (j29 * j27))) - j21) * 38);
        iArr2[0] = ((int) j34) & M26;
        long j35 = (j34 >> 26) + j18 + ((((j27 * j30) + (j31 * j31)) - j22) * 38);
        iArr2[1] = ((int) j35) & M26;
        long j36 = (j35 >> 26) + j19 + (((j31 * j30) - j23) * 38);
        iArr2[2] = ((int) j36) & M25;
        long j37 = (j36 >> 25) + j20 + (((((long) i14) * j30) - j24) * 38);
        iArr2[3] = ((int) j37) & M26;
        long j38 = (j37 >> 26) + j7 + (j15 * 38);
        iArr2[4] = ((int) j38) & M25;
        long j39 = (j38 >> 25) + j21 + ((j25 * j25) - j17);
        iArr2[5] = ((int) j39) & M26;
        long j40 = (j39 >> 26) + j22 + ((j26 * j25) - j18);
        iArr2[6] = ((int) j40) & M26;
        long j41 = (j40 >> 26) + j23 + (((j25 * j27) + (j28 * j28)) - j19);
        iArr2[7] = ((int) j41) & M25;
        long j42 = (j41 >> 25) + ((long) (i15 & M26));
        iArr2[8] = M26 & ((int) j42);
        iArr2[9] = (i16 & M25) + ((int) (j42 >> 26));
    }

    public static void sqr(int[] iArr, int i, int[] iArr2) {
        sqr(iArr, iArr2);
        while (true) {
            i--;
            if (i <= 0) {
                return;
            } else {
                sqr(iArr2, iArr2);
            }
        }
    }

    private static void reduce(int[] iArr, int i) {
        int i2 = iArr[9];
        long j = ((long) (((i2 >> 24) + i) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j) & M26;
        long j2 = (j >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j2) & M26;
        long j3 = (j2 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j3) & M25;
        long j4 = (j3 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j4) & M26;
        long j5 = (j4 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j5) & M25;
        long j6 = (j5 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j6) & M26;
        long j7 = (j6 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j7) & M26;
        long j8 = (j7 >> 26) + ((long) iArr[7]);
        iArr[7] = M25 & ((int) j8);
        long j9 = (j8 >> 25) + ((long) iArr[8]);
        iArr[8] = M26 & ((int) j9);
        iArr[9] = (i2 & 16777215) + ((int) (j9 >> 26));
    }

    private static void powPm5d8(int[] iArr, int[] iArr2, int[] iArr3) {
        sqr(iArr, iArr2);
        mul(iArr, iArr2, iArr2);
        int[] iArrCreate = create();
        sqr(iArr2, iArrCreate);
        mul(iArr, iArrCreate, iArrCreate);
        sqr(iArrCreate, 2, iArrCreate);
        mul(iArr2, iArrCreate, iArrCreate);
        int[] iArrCreate2 = create();
        sqr(iArrCreate, 5, iArrCreate2);
        mul(iArrCreate, iArrCreate2, iArrCreate2);
        int[] iArrCreate3 = create();
        sqr(iArrCreate2, 5, iArrCreate3);
        mul(iArrCreate, iArrCreate3, iArrCreate3);
        sqr(iArrCreate3, 10, iArrCreate);
        mul(iArrCreate2, iArrCreate, iArrCreate);
        sqr(iArrCreate, 25, iArrCreate2);
        mul(iArrCreate, iArrCreate2, iArrCreate2);
        sqr(iArrCreate2, 25, iArrCreate3);
        mul(iArrCreate, iArrCreate3, iArrCreate3);
        sqr(iArrCreate3, 50, iArrCreate);
        mul(iArrCreate2, iArrCreate, iArrCreate);
        sqr(iArrCreate, 125, iArrCreate2);
        mul(iArrCreate, iArrCreate2, iArrCreate2);
        sqr(iArrCreate2, 2, iArrCreate);
        mul(iArrCreate, iArr, iArr3);
    }

    public static void one(int[] iArr) {
        iArr[0] = 1;
        for (int i = 1; i < 10; i++) {
            iArr[i] = 0;
        }
    }

    public static void normalize(int[] iArr) {
        int i = (iArr[9] >>> 23) & 1;
        reduce(iArr, i);
        reduce(iArr, -i);
    }

    public static void negate(int[] iArr, int[] iArr2) {
        for (int i = 0; i < 10; i++) {
            iArr2[i] = -iArr[i];
        }
    }

    public static void mul(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        int i5 = iArr[2];
        int i6 = iArr2[2];
        int i7 = iArr[3];
        int i8 = iArr2[3];
        int i9 = iArr[4];
        int i10 = iArr2[4];
        int i11 = iArr[5];
        int i12 = iArr2[5];
        int i13 = iArr[6];
        int i14 = iArr2[6];
        int i15 = iArr[7];
        int i16 = iArr2[7];
        int i17 = iArr[8];
        int i18 = iArr2[8];
        int i19 = iArr[9];
        int i20 = iArr2[9];
        long j = i;
        long j2 = i2;
        long j3 = i4;
        long j4 = i3;
        long j5 = i6;
        long j6 = i5;
        long j7 = i8;
        long j8 = i7;
        long j9 = i10;
        long j10 = i9;
        long j11 = ((j6 * j5) << 1) + (j * j9) + (j4 * j7) + (j8 * j3) + (j2 * j10);
        long j12 = i11;
        long j13 = i12;
        long j14 = i14;
        long j15 = i13;
        long j16 = i16;
        long j17 = i15;
        long j18 = i18;
        long j19 = i17;
        long j20 = i20;
        long j21 = i19;
        long j22 = ((j17 * j16) << 1) + (j12 * j20) + (j15 * j18) + (j19 * j14) + (j13 * j21);
        long j23 = (j * j2) - (((((j15 * j20) + (j17 * j18)) + (j19 * j16)) + (j21 * j14)) * 76);
        long j24 = ((j * j3) + (j4 * j2)) - (((((j17 * j20) + (j21 * j16)) << 1) + (j19 * j18)) * 38);
        long j25 = (((j * j5) + (j4 * j3)) + (j6 * j2)) - (((j19 * j20) + (j18 * j21)) * 38);
        long j26 = ((((j4 * j5) + (j6 * j3)) << 1) + ((j * j7) + (j2 * j8))) - ((j21 * j20) * 76);
        long j27 = (((((j4 * j9) + (j6 * j7)) + (j8 * j5)) + (j10 * j3)) << 1) - (j12 * j13);
        long j28 = ((((j6 * j9) + (j10 * j5)) << 1) + (j8 * j7)) - ((j12 * j14) + (j15 * j13));
        long j29 = ((j8 * j9) + (j10 * j7)) - (((j12 * j16) + (j15 * j14)) + (j17 * j13));
        long j30 = ((j10 * j9) << 1) - ((((j16 * j15) + (j17 * j14)) << 1) + ((j12 * j18) + (j19 * j13)));
        long j31 = i + i11;
        long j32 = i2 + i12;
        long j33 = i4 + i14;
        long j34 = i3 + i13;
        long j35 = i6 + i16;
        long j36 = i5 + i15;
        long j37 = i8 + i18;
        long j38 = i7 + i17;
        long j39 = i10 + i20;
        long j40 = i9 + i19;
        long j41 = j30 + (((((j34 * j35) + (j36 * j33)) << 1) + ((j31 * j37) + (j38 * j32))) - j26);
        int i21 = (int) j41;
        long j42 = (j41 >> 26) + (((((j36 * j35) << 1) + ((((j31 * j39) + (j34 * j37)) + (j38 * j33)) + (j32 * j40))) - j11) - j22);
        int i22 = (int) j42;
        long j43 = j23 + ((((j42 >> 25) + (((((j34 * j39) + (j36 * j37)) + (j38 * j35)) + (j40 * j33)) << 1)) - j27) * 38);
        iArr3[0] = ((int) j43) & M26;
        long j44 = (j43 >> 26) + j24 + ((((((j36 * j39) + (j40 * j35)) << 1) + (j38 * j37)) - j28) * 38);
        iArr3[1] = ((int) j44) & M26;
        long j45 = (j44 >> 26) + j25 + ((((j38 * j39) + (j37 * j40)) - j29) * 38);
        iArr3[2] = ((int) j45) & M25;
        long j46 = (j45 >> 25) + j26 + ((((j40 * j39) << 1) - j30) * 38);
        iArr3[3] = ((int) j46) & M26;
        long j47 = (j46 >> 26) + j11 + (j22 * 38);
        iArr3[4] = ((int) j47) & M25;
        long j48 = (j47 >> 25) + j27 + ((j31 * j32) - j23);
        iArr3[5] = ((int) j48) & M26;
        long j49 = (j48 >> 26) + j28 + (((j31 * j33) + (j34 * j32)) - j24);
        iArr3[6] = ((int) j49) & M26;
        long j50 = (j49 >> 26) + j29 + ((((j31 * j35) + (j34 * j33)) + (j36 * j32)) - j25);
        iArr3[7] = ((int) j50) & M25;
        long j51 = (j50 >> 25) + ((long) (i21 & M26));
        iArr3[8] = ((int) j51) & M26;
        iArr3[9] = (i22 & M25) + ((int) (j51 >> 26));
    }

    public static void mul(int[] iArr, int i, int[] iArr2) {
        int i2 = iArr[0];
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        int i6 = iArr[4];
        int i7 = iArr[5];
        int i8 = iArr[6];
        int i9 = iArr[7];
        int i10 = iArr[8];
        long j = i;
        long j2 = ((long) i4) * j;
        int i11 = (int) j2;
        long j3 = ((long) i6) * j;
        int i12 = (int) j3;
        long j4 = ((long) i9) * j;
        int i13 = (int) j4;
        long j5 = ((long) iArr[9]) * j;
        int i14 = (int) j5;
        long j6 = ((j5 >> 25) * 38) + (((long) i2) * j);
        iArr2[0] = ((int) j6) & M26;
        long j7 = (j3 >> 25) + (((long) i7) * j);
        iArr2[5] = ((int) j7) & M26;
        long j8 = (j6 >> 26) + (((long) i3) * j);
        iArr2[1] = ((int) j8) & M26;
        long j9 = (j2 >> 25) + (((long) i5) * j);
        iArr2[3] = ((int) j9) & M26;
        long j10 = (j7 >> 26) + (((long) i8) * j);
        iArr2[6] = ((int) j10) & M26;
        long j11 = (j4 >> 25) + (((long) i10) * j);
        iArr2[8] = ((int) j11) & M26;
        iArr2[2] = (i11 & M25) + ((int) (j8 >> 26));
        iArr2[4] = (i12 & M25) + ((int) (j9 >> 26));
        iArr2[7] = (i13 & M25) + ((int) (j10 >> 26));
        iArr2[9] = (i14 & M25) + ((int) (j11 >> 26));
    }

    public static boolean isZeroVar(int[] iArr) {
        return isZero(iArr) != 0;
    }

    public static int isZero(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static boolean isOneVar(int[] iArr) {
        return isOne(iArr) != 0;
    }

    public static int isOne(int[] iArr) {
        int i = iArr[0] ^ 1;
        for (int i2 = 1; i2 < 10; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void invVar(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[8];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        Mod.modOddInverseVar(P32, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    public static void inv(int[] iArr, int[] iArr2) {
        int[] iArrCreate = create();
        int[] iArr3 = new int[8];
        copy(iArr, 0, iArrCreate, 0);
        normalize(iArrCreate);
        encode(iArrCreate, iArr3, 0);
        Mod.modOddInverse(P32, iArr3, iArr3);
        decode(iArr3, 0, iArr2);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    private static void encode128(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        iArr2[i2] = (i4 << 26) | i3;
        iArr2[i2 + 1] = (i4 >>> 6) | (i5 << 20);
        iArr2[i2 + 2] = (i5 >>> 12) | (i6 << 13);
        iArr2[i2 + 3] = (i7 << 7) | (i6 >>> 19);
    }

    private static void encode128(int[] iArr, int i, byte[] bArr, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        encode32((i4 << 26) | i3, bArr, i2);
        encode32((i4 >>> 6) | (i5 << 20), bArr, i2 + 4);
        encode32((i5 >>> 12) | (i6 << 13), bArr, i2 + 8);
        encode32((i7 << 7) | (i6 >>> 19), bArr, i2 + 12);
    }

    public static void encode(int[] iArr, int[] iArr2, int i) {
        encode128(iArr, 0, iArr2, i);
        encode128(iArr, 5, iArr2, i + 4);
    }

    public static void encode(int[] iArr, byte[] bArr, int i) {
        encode128(iArr, 0, bArr, i);
        encode128(iArr, 5, bArr, i + 16);
    }

    private static int decode32(byte[] bArr, int i) {
        return (bArr[i + 3] << Ascii.CAN) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static void decode128(int[] iArr, int i, int[] iArr2, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        iArr2[i2] = i3 & M26;
        iArr2[i2 + 1] = ((i3 >>> 26) | (i4 << 6)) & M26;
        iArr2[i2 + 2] = ((i4 >>> 20) | (i5 << 12)) & M25;
        iArr2[i2 + 3] = M26 & ((i6 << 19) | (i5 >>> 13));
        iArr2[i2 + 4] = i6 >>> 7;
    }

    private static void decode128(byte[] bArr, int i, int[] iArr, int i2) {
        int iDecode32 = decode32(bArr, i);
        int iDecode322 = decode32(bArr, i + 4);
        int iDecode323 = decode32(bArr, i + 8);
        int iDecode324 = decode32(bArr, i + 12);
        iArr[i2] = iDecode32 & M26;
        iArr[i2 + 1] = ((iDecode32 >>> 26) | (iDecode322 << 6)) & M26;
        iArr[i2 + 2] = ((iDecode322 >>> 20) | (iDecode323 << 12)) & M25;
        iArr[i2 + 3] = M26 & ((iDecode324 << 19) | (iDecode323 >>> 13));
        iArr[i2 + 4] = iDecode324 >>> 7;
    }

    public static void decode(int[] iArr, int i, int[] iArr2) {
        decode128(iArr, i, iArr2, 0);
        decode128(iArr, i + 4, iArr2, 5);
        iArr2[9] = iArr2[9] & 16777215;
    }

    public static void decode(byte[] bArr, int i, int[] iArr) {
        decode128(bArr, i, iArr, 0);
        decode128(bArr, i + 16, iArr, 5);
        iArr[9] = iArr[9] & 16777215;
    }

    public static void cswap(int i, int[] iArr, int[] iArr2) {
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = iArr[i2];
            int i4 = iArr2[i2];
            int i5 = (i3 ^ i4) & (0 - i);
            iArr[i2] = i3 ^ i5;
            iArr2[i2] = i4 ^ i5;
        }
    }

    public static int[] createTable(int i) {
        return new int[i * 10];
    }

    public static int[] create() {
        return new int[10];
    }

    public static void copy(int[] iArr, int i, int[] iArr2, int i2) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr2[i2 + i3] = iArr[i + i3];
        }
    }

    public static void cnegate(int i, int[] iArr) {
        int i2 = 0 - i;
        for (int i3 = 0; i3 < 10; i3++) {
            iArr[i3] = (iArr[i3] ^ i2) - i2;
        }
    }

    public static void cmov(int i, int[] iArr, int i2, int[] iArr2, int i3) {
        for (int i4 = 0; i4 < 10; i4++) {
            int i5 = i3 + i4;
            int i6 = iArr2[i5];
            iArr2[i5] = i6 ^ ((iArr[i2 + i4] ^ i6) & i);
        }
    }

    public static void carry(int[] iArr) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = iArr[8];
        int i10 = i3 + (i2 >> 26);
        int i11 = i5 + (i4 >> 26);
        int i12 = i8 + (i7 >> 26);
        int i13 = iArr[9] + (i9 >> 26);
        int i14 = (i4 & M26) + (i10 >> 25);
        int i15 = i6 + (i11 >> 25);
        int i16 = (i9 & M26) + (i12 >> 25);
        int i17 = i + ((i13 >> 25) * 38);
        int i18 = (i2 & M26) + (i17 >> 26);
        int i19 = (i7 & M26) + (i15 >> 26);
        iArr[0] = i17 & M26;
        iArr[1] = i18 & M26;
        iArr[2] = (i10 & M25) + (i18 >> 26);
        iArr[3] = i14 & M26;
        iArr[4] = (i11 & M25) + (i14 >> 26);
        iArr[5] = i15 & M26;
        iArr[6] = i19 & M26;
        iArr[7] = (i12 & M25) + (i19 >> 26);
        iArr[8] = i16 & M26;
        iArr[9] = (i13 & M25) + (i16 >> 26);
    }

    public static boolean areEqualVar(int[] iArr, int[] iArr2) {
        return areEqual(iArr, iArr2) != 0;
    }

    public static int areEqual(int[] iArr, int[] iArr2) {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            i |= iArr[i2] ^ iArr2[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void apm(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            iArr3[i] = i2 + i3;
            iArr4[i] = i2 - i3;
        }
    }

    public static void addOne(int[] iArr, int i) {
        iArr[i] = iArr[i] + 1;
    }

    public static void addOne(int[] iArr) {
        iArr[0] = iArr[0] + 1;
    }

    public static void add(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] + iArr2[i];
        }
    }
}
