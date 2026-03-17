package org.bouncycastle.math.ec.rfc8032;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.security.SecureRandom;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.math.ec.rfc7748.X25519;
import org.bouncycastle.math.ec.rfc7748.X25519Field;
import org.bouncycastle.math.raw.Interleave;
import org.bouncycastle.math.raw.Nat;
import org.bouncycastle.math.raw.Nat256;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public abstract class Ed25519 {
    private static final int COORD_INTS = 8;
    private static final int L0 = -50998291;
    private static final int L1 = 19280294;
    private static final int L2 = 127719000;
    private static final int L3 = -6428113;
    private static final int L4 = 5343;
    private static final long M08L = 255;
    private static final long M28L = 268435455;
    private static final long M32L = 4294967295L;
    private static final int POINT_BYTES = 32;
    private static final int PRECOMP_BLOCKS = 8;
    private static final int PRECOMP_MASK = 7;
    private static final int PRECOMP_POINTS = 8;
    private static final int PRECOMP_SPACING = 8;
    private static final int PRECOMP_TEETH = 4;
    public static final int PREHASH_SIZE = 64;
    public static final int PUBLIC_KEY_SIZE = 32;
    private static final int SCALAR_BYTES = 32;
    private static final int SCALAR_INTS = 8;
    public static final int SECRET_KEY_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;
    private static final int WNAF_WIDTH_BASE = 7;
    private static final byte[] DOM2_PREFIX = {83, 105, 103, 69, 100, 50, 53, 53, 49, 57, 32, 110, 111, 32, 69, 100, 50, 53, 53, 49, 57, 32, 99, 111, 108, 108, 105, 115, 105, 111, 110, 115};
    private static final int[] P = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] L = {1559614445, 1477600026, -1560830762, 350157278, 0, 0, 0, 268435456};
    private static final int[] B_x = {52811034, 25909283, 8072341, 50637101, 13785486, 30858332, 20483199, 20966410, 43936626, 4379245};
    private static final int[] B_y = {40265304, 26843545, 6710886, 53687091, 13421772, 40265318, 26843545, 6710886, 53687091, 13421772};
    private static final int[] C_d = {56195235, 47411844, 25868126, 40503822, 57364, 58321048, 30416477, 31930572, 57760639, 10749657};
    private static final int[] C_d2 = {45281625, 27714825, 18181821, 13898781, 114729, 49533232, 60832955, 30306712, 48412415, 4722099};
    private static final int[] C_d4 = {23454386, 55429651, 2809210, 27797563, 229458, 31957600, 54557047, 27058993, 29715967, 9444199};
    private static final Object precompLock = new Object();
    private static PointExt[] precompBaseTable = null;
    private static int[] precompBase = null;

    public static final class Algorithm {
        public static final int Ed25519 = 0;
        public static final int Ed25519ctx = 1;
        public static final int Ed25519ph = 2;
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64);
    }

    public static boolean verifyPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Digest digest) {
        byte[] bArr4 = new byte[64];
        if (64 == digest.doFinal(bArr4, 0)) {
            return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, 0, 64);
        }
        throw new IllegalArgumentException("ph");
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4) {
        return implVerify(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4);
    }

    public static boolean verify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4) {
        return implVerify(bArr, i, bArr2, i2, null, (byte) 0, bArr3, i3, i4);
    }

    public static boolean validatePublicKeyPartial(byte[] bArr, int i) {
        return decodePointVar(bArr, i, false, new PointAffine());
    }

    public static boolean validatePublicKeyFull(byte[] bArr, int i) {
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArr, i, false, pointAffine)) {
            return false;
        }
        F.normalize(pointAffine.f315x);
        F.normalize(pointAffine.y);
        if (isNeutralElementVar(pointAffine.f315x, pointAffine.y)) {
            return false;
        }
        PointAccum pointAccum = new PointAccum();
        scalarMultOrderVar(pointAffine, pointAccum);
        F.normalize(pointAccum.f314x);
        F.normalize(pointAccum.y);
        F.normalize(pointAccum.z);
        return isNeutralElementVar(pointAccum.f314x, pointAccum.y, pointAccum.z);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4, int i3) {
        implSign(bArr, i, bArr2, (byte) 1, bArr3, i2, 64, bArr4, i3);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, Digest digest, byte[] bArr3, int i2) {
        byte[] bArr4 = new byte[64];
        if (64 != digest.doFinal(bArr4, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, (byte) 1, bArr4, 0, 64, bArr3, i2);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, byte[] bArr5, int i4) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr4, i3, 64, bArr5, i4);
    }

    public static void signPrehash(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, Digest digest, byte[] bArr4, int i3) {
        byte[] bArr5 = new byte[64];
        if (64 != digest.doFinal(bArr5, 0)) {
            throw new IllegalArgumentException("ph");
        }
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 1, bArr5, 0, 64, bArr4, i3);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        implSign(bArr, i, bArr2, (byte) 0, bArr3, i2, i3, bArr4, i4);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        implSign(bArr, i, bArr2, i2, bArr3, (byte) 0, bArr4, i3, i4, bArr5, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, int i4, byte[] bArr4, int i5) {
        implSign(bArr, i, bArr2, i2, null, (byte) 0, bArr3, i3, i4, bArr4, i5);
    }

    public static void sign(byte[] bArr, int i, byte[] bArr2, int i2, int i3, byte[] bArr3, int i4) {
        implSign(bArr, i, null, (byte) 0, bArr2, i2, i3, bArr3, i4);
    }

    private static void scalarMultStrausVar(int[] iArr, int[] iArr2, PointAffine pointAffine, PointAccum pointAccum) {
        precompute();
        byte[] wnafVar = getWnafVar(iArr, 7);
        byte[] wnafVar2 = getWnafVar(iArr2, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointCopy(pointAffine), 8);
        pointSetNeutral(pointAccum);
        int i = 252;
        while (true) {
            byte b = wnafVar[i];
            if (b != 0) {
                int i2 = b >> Ascii.US;
                pointAddVar(i2 != 0, precompBaseTable[(b ^ i2) >>> 1], pointAccum);
            }
            byte b2 = wnafVar2[i];
            if (b2 != 0) {
                int i3 = b2 >> Ascii.US;
                pointAddVar(i3 != 0, pointExtArrPointPrecomputeVar[(b2 ^ i3) >>> 1], pointAccum);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMultOrderVar(PointAffine pointAffine, PointAccum pointAccum) {
        byte[] wnafVar = getWnafVar(L, 5);
        PointExt[] pointExtArrPointPrecomputeVar = pointPrecomputeVar(pointCopy(pointAffine), 8);
        pointSetNeutral(pointAccum);
        int i = 252;
        while (true) {
            byte b = wnafVar[i];
            if (b != 0) {
                int i2 = b >> Ascii.US;
                pointAddVar(i2 != 0, pointExtArrPointPrecomputeVar[(b ^ i2) >>> 1], pointAccum);
            }
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    public static void scalarMultBaseYZ(X25519.Friend friend, byte[] bArr, int i, int[] iArr, int[] iArr2) {
        if (friend == null) {
            throw new NullPointerException("This method is only for use by X25519");
        }
        byte[] bArr2 = new byte[32];
        pruneScalar(bArr, i, bArr2);
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr2, pointAccum);
        if (checkPoint(pointAccum.f314x, pointAccum.y, pointAccum.z) == 0) {
            throw new IllegalStateException();
        }
        F.copy(pointAccum.y, 0, iArr, 0);
        F.copy(pointAccum.z, 0, iArr2, 0);
    }

    private static void scalarMultBaseEncoded(byte[] bArr, byte[] bArr2, int i) {
        PointAccum pointAccum = new PointAccum();
        scalarMultBase(bArr, pointAccum);
        if (encodePoint(pointAccum, bArr2, i) == 0) {
            throw new IllegalStateException();
        }
    }

    private static void scalarMultBase(byte[] bArr, PointAccum pointAccum) {
        precompute();
        int[] iArr = new int[8];
        decodeScalar(bArr, 0, iArr);
        Nat.cadd(8, (~iArr[0]) & 1, iArr, L, iArr);
        Nat.shiftDownBit(8, iArr, 1);
        for (int i = 0; i < 8; i++) {
            iArr[i] = Interleave.shuffle2(iArr[i]);
        }
        PointPrecomp pointPrecomp = new PointPrecomp();
        pointSetNeutral(pointAccum);
        int i2 = 28;
        while (true) {
            for (int i3 = 0; i3 < 8; i3++) {
                int i4 = iArr[i3] >>> i2;
                int i5 = (i4 >>> 3) & 1;
                pointLookup(i3, (i4 ^ (-i5)) & 7, pointPrecomp);
                F.cswap(i5, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                F.cnegate(i5, pointPrecomp.xyd);
                pointAddPrecomp(pointPrecomp, pointAccum);
            }
            i2 -= 4;
            if (i2 < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static void scalarMult(byte[] bArr, PointAffine pointAffine, PointAccum pointAccum) {
        int[] iArr = new int[8];
        decodeScalar(bArr, 0, iArr);
        Nat.shiftDownBits(8, iArr, 3, 1);
        Nat.cadd(8, (~iArr[0]) & 1, iArr, L, iArr);
        Nat.shiftDownBit(8, iArr, 0);
        int[] iArrPointPrecompute = pointPrecompute(pointAffine, 8);
        PointExt pointExt = new PointExt();
        pointCopy(pointAffine, pointAccum);
        pointLookup(iArrPointPrecompute, 7, pointExt);
        pointAdd(pointExt, pointAccum);
        int i = 62;
        while (true) {
            pointLookup(iArr, i, iArrPointPrecompute, pointExt);
            pointAdd(pointExt, pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            pointDouble(pointAccum);
            i--;
            if (i < 0) {
                return;
            } else {
                pointDouble(pointAccum);
            }
        }
    }

    private static byte[] reduceScalar(byte[] bArr) {
        long jDecode32 = decode32(bArr, 0);
        long jDecode24 = decode24(bArr, 4) << 4;
        long jDecode322 = decode32(bArr, 7);
        long jDecode242 = decode24(bArr, 11) << 4;
        long jDecode323 = decode32(bArr, 14);
        long jDecode243 = decode24(bArr, 18) << 4;
        long jDecode324 = decode32(bArr, 21);
        long jDecode244 = decode24(bArr, 25) << 4;
        long jDecode325 = decode32(bArr, 28);
        long jDecode245 = decode24(bArr, 32) << 4;
        long jDecode326 = decode32(bArr, 35);
        long jDecode246 = decode24(bArr, 39) << 4;
        long jDecode327 = decode32(bArr, 42);
        long jDecode247 = decode24(bArr, 46) << 4;
        long jDecode328 = decode32(bArr, 49);
        long jDecode248 = decode24(bArr, 53) << 4;
        long jDecode329 = decode32(bArr, 56);
        long jDecode249 = decode24(bArr, 60) << 4;
        long j = ((long) bArr[63]) & M08L;
        long j2 = (jDecode249 & 4294967295L) + ((jDecode329 & 4294967295L) >> 28);
        long j3 = jDecode329 & M28L;
        long j4 = ((jDecode327 & 4294967295L) - (j * (-6428113))) - (j2 * 5343);
        long j5 = (((jDecode246 & 4294967295L) - (j * 127719000)) - (j2 * (-6428113))) - (j3 * 5343);
        long j6 = (jDecode248 & 4294967295L) + ((jDecode328 & 4294967295L) >> 28);
        long j7 = jDecode328 & M28L;
        long j8 = ((((jDecode326 & 4294967295L) - (j * 19280294)) - (j2 * 127719000)) - (j3 * (-6428113))) - (j6 * 5343);
        long j9 = (((((jDecode245 & 4294967295L) - (j * (-50998291))) - (j2 * 19280294)) - (j3 * 127719000)) - (j6 * (-6428113))) - (j7 * 5343);
        long j10 = ((jDecode247 & 4294967295L) - (j * 5343)) + (j4 >> 28);
        long j11 = (j4 & M28L) + (j5 >> 28);
        long j12 = (((((jDecode244 & 4294967295L) - (j3 * (-50998291))) - (j6 * 19280294)) - (j7 * 127719000)) - (j10 * (-6428113))) - (j11 * 5343);
        long j13 = (j5 & M28L) + (j8 >> 28);
        long j14 = (j8 & M28L) + (j9 >> 28);
        long j15 = ((((((jDecode325 & 4294967295L) - (j2 * (-50998291))) - (j3 * 19280294)) - (j6 * 127719000)) - (j7 * (-6428113))) - (j10 * 5343)) + (j12 >> 28);
        long j16 = j15 & M28L;
        long j17 = j16 >>> 27;
        long j18 = (j9 & M28L) + (j15 >> 28) + j17;
        long j19 = (jDecode32 & 4294967295L) - (j18 * (-50998291));
        long j20 = (((jDecode24 & 4294967295L) - (j14 * (-50998291))) - (j18 * 19280294)) + (j19 >> 28);
        long j21 = ((((jDecode322 & 4294967295L) - (j13 * (-50998291))) - (j14 * 19280294)) - (j18 * 127719000)) + (j20 >> 28);
        long j22 = (((((jDecode242 & 4294967295L) - (j11 * (-50998291))) - (j13 * 19280294)) - (j14 * 127719000)) - (j18 * (-6428113))) + (j21 >> 28);
        long j23 = ((((((jDecode323 & 4294967295L) - (j10 * (-50998291))) - (j11 * 19280294)) - (j13 * 127719000)) - (j14 * (-6428113))) - (j18 * 5343)) + (j22 >> 28);
        long j24 = ((((((jDecode243 & 4294967295L) - (j7 * (-50998291))) - (j10 * 19280294)) - (j11 * 127719000)) - (j13 * (-6428113))) - (j14 * 5343)) + (j23 >> 28);
        long j25 = ((((((jDecode324 & 4294967295L) - (j6 * (-50998291))) - (j7 * 19280294)) - (j10 * 127719000)) - (j11 * (-6428113))) - (j13 * 5343)) + (j24 >> 28);
        long j26 = (j12 & M28L) + (j25 >> 28);
        long j27 = j16 + (j26 >> 28);
        long j28 = (j27 >> 28) - j17;
        long j29 = (j19 & M28L) + (j28 & (-50998291));
        long j30 = (j20 & M28L) + (j28 & 19280294) + (j29 >> 28);
        long j31 = (j21 & M28L) + (j28 & 127719000) + (j30 >> 28);
        long j32 = (j22 & M28L) + (j28 & (-6428113)) + (j31 >> 28);
        long j33 = (j23 & M28L) + (j28 & 5343) + (j32 >> 28);
        long j34 = (j24 & M28L) + (j33 >> 28);
        long j35 = (j25 & M28L) + (j34 >> 28);
        long j36 = (j26 & M28L) + (j35 >> 28);
        byte[] bArr2 = new byte[32];
        encode56((j29 & M28L) | ((j30 & M28L) << 28), bArr2, 0);
        encode56(((j32 & M28L) << 28) | (j31 & M28L), bArr2, 7);
        encode56(((j34 & M28L) << 28) | (j33 & M28L), bArr2, 14);
        encode56((j35 & M28L) | ((j36 & M28L) << 28), bArr2, 21);
        encode32((int) ((j27 & M28L) + (j36 >> 28)), bArr2, 28);
        return bArr2;
    }

    private static void pruneScalar(byte[] bArr, int i, byte[] bArr2) {
        System.arraycopy(bArr, i, bArr2, 0, 32);
        bArr2[0] = (byte) (bArr2[0] & 248);
        byte b = (byte) (bArr2[31] & 127);
        bArr2[31] = b;
        bArr2[31] = (byte) (b | SignedBytes.MAX_POWER_OF_TWO);
    }

    public static void precompute() {
        int i;
        synchronized (precompLock) {
            if (precompBase != null) {
                return;
            }
            PointExt pointExt = new PointExt();
            int[] iArr = B_x;
            F.copy(iArr, 0, pointExt.f316x, 0);
            int[] iArr2 = B_y;
            F.copy(iArr2, 0, pointExt.y, 0);
            pointExtendXY(pointExt);
            precompBaseTable = pointPrecomputeVar(pointExt, 32);
            PointAccum pointAccum = new PointAccum();
            F.copy(iArr, 0, pointAccum.f314x, 0);
            F.copy(iArr2, 0, pointAccum.y, 0);
            pointExtendXY(pointAccum);
            precompBase = F.createTable(192);
            int i2 = 0;
            for (int i3 = 0; i3 < 8; i3++) {
                PointExt[] pointExtArr = new PointExt[4];
                PointExt pointExt2 = new PointExt();
                pointSetNeutral(pointExt2);
                int i4 = 0;
                while (true) {
                    i = 1;
                    if (i4 >= 4) {
                        break;
                    }
                    pointAddVar(true, pointExt2, pointCopy(pointAccum), pointExt2);
                    pointDouble(pointAccum);
                    pointExtArr[i4] = pointCopy(pointAccum);
                    if (i3 + i4 != 10) {
                        while (i < 8) {
                            pointDouble(pointAccum);
                            i++;
                        }
                    }
                    i4++;
                }
                PointExt[] pointExtArr2 = new PointExt[8];
                pointExtArr2[0] = pointExt2;
                int i5 = 0;
                int i6 = 1;
                while (i5 < 3) {
                    int i7 = i << i5;
                    int i8 = 0;
                    while (i8 < i7) {
                        PointExt pointExt3 = pointExtArr2[i6 - i7];
                        PointExt pointExt4 = pointExtArr[i5];
                        PointExt pointExt5 = new PointExt();
                        pointExtArr2[i6] = pointExt5;
                        pointAddVar(false, pointExt3, pointExt4, pointExt5);
                        i8++;
                        i6++;
                    }
                    i5++;
                    i = 1;
                }
                int[] iArrCreateTable = F.createTable(8);
                int[] iArrCreate = F.create();
                F.copy(pointExtArr2[0].z, 0, iArrCreate, 0);
                F.copy(iArrCreate, 0, iArrCreateTable, 0);
                int i9 = 0;
                while (true) {
                    int i10 = i9 + 1;
                    if (i10 >= 8) {
                        break;
                    }
                    F.mul(iArrCreate, pointExtArr2[i10].z, iArrCreate);
                    F.copy(iArrCreate, 0, iArrCreateTable, i10 * 10);
                    i9 = i10;
                }
                F.add(iArrCreate, iArrCreate, iArrCreate);
                F.invVar(iArrCreate, iArrCreate);
                int[] iArrCreate2 = F.create();
                while (i9 > 0) {
                    int i11 = i9 - 1;
                    F.copy(iArrCreateTable, i11 * 10, iArrCreate2, 0);
                    F.mul(iArrCreate2, iArrCreate, iArrCreate2);
                    F.copy(iArrCreate2, 0, iArrCreateTable, i9 * 10);
                    F.mul(iArrCreate, pointExtArr2[i9].z, iArrCreate);
                    i9 = i11;
                }
                F.copy(iArrCreate, 0, iArrCreateTable, 0);
                for (int i12 = 0; i12 < 8; i12++) {
                    PointExt pointExt6 = pointExtArr2[i12];
                    int[] iArrCreate3 = F.create();
                    int[] iArrCreate4 = F.create();
                    F.copy(iArrCreateTable, i12 * 10, iArrCreate4, 0);
                    F.mul(pointExt6.f316x, iArrCreate4, iArrCreate3);
                    F.mul(pointExt6.y, iArrCreate4, iArrCreate4);
                    PointPrecomp pointPrecomp = new PointPrecomp();
                    F.apm(iArrCreate4, iArrCreate3, pointPrecomp.ypx_h, pointPrecomp.ymx_h);
                    F.mul(iArrCreate3, iArrCreate4, pointPrecomp.xyd);
                    F.mul(pointPrecomp.xyd, C_d4, pointPrecomp.xyd);
                    F.normalize(pointPrecomp.ypx_h);
                    F.normalize(pointPrecomp.ymx_h);
                    F.copy(pointPrecomp.ypx_h, 0, precompBase, i2);
                    F.copy(pointPrecomp.ymx_h, 0, precompBase, i2 + 10);
                    F.copy(pointPrecomp.xyd, 0, precompBase, i2 + 20);
                    i2 += 30;
                }
            }
        }
    }

    private static void pointSetNeutral(PointExt pointExt) {
        F.zero(pointExt.f316x);
        F.one(pointExt.y);
        F.one(pointExt.z);
        F.zero(pointExt.t);
    }

    private static void pointSetNeutral(PointAccum pointAccum) {
        F.zero(pointAccum.f314x);
        F.one(pointAccum.y);
        F.one(pointAccum.z);
        F.zero(pointAccum.u);
        F.one(pointAccum.v);
    }

    private static PointExt[] pointPrecomputeVar(PointExt pointExt, int i) {
        PointExt pointExt2 = new PointExt();
        pointAddVar(false, pointExt, pointExt, pointExt2);
        PointExt[] pointExtArr = new PointExt[i];
        pointExtArr[0] = pointCopy(pointExt);
        for (int i2 = 1; i2 < i; i2++) {
            PointExt pointExt3 = pointExtArr[i2 - 1];
            PointExt pointExt4 = new PointExt();
            pointExtArr[i2] = pointExt4;
            pointAddVar(false, pointExt3, pointExt2, pointExt4);
        }
        return pointExtArr;
    }

    private static int[] pointPrecompute(PointAffine pointAffine, int i) {
        PointExt pointExtPointCopy = pointCopy(pointAffine);
        PointExt pointExtPointCopy2 = pointCopy(pointExtPointCopy);
        pointAdd(pointExtPointCopy, pointExtPointCopy2);
        int[] iArrCreateTable = F.createTable(i * 4);
        int i2 = 0;
        int i3 = 0;
        while (true) {
            F.copy(pointExtPointCopy.f316x, 0, iArrCreateTable, i2);
            F.copy(pointExtPointCopy.y, 0, iArrCreateTable, i2 + 10);
            F.copy(pointExtPointCopy.z, 0, iArrCreateTable, i2 + 20);
            F.copy(pointExtPointCopy.t, 0, iArrCreateTable, i2 + 30);
            i2 += 40;
            i3++;
            if (i3 == i) {
                return iArrCreateTable;
            }
            pointAdd(pointExtPointCopy2, pointExtPointCopy);
        }
    }

    private static void pointLookup(int[] iArr, int i, int[] iArr2, PointExt pointExt) {
        int window4 = (getWindow4(iArr, i) >>> 3) ^ 1;
        int i2 = -window4;
        int i3 = 0;
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = ((((r7 ^ i2) & 7) ^ i4) - 1) >> 31;
            F.cmov(i5, iArr2, i3, pointExt.f316x, 0);
            F.cmov(i5, iArr2, i3 + 10, pointExt.y, 0);
            F.cmov(i5, iArr2, i3 + 20, pointExt.z, 0);
            F.cmov(i5, iArr2, i3 + 30, pointExt.t, 0);
            i3 += 40;
        }
        F.cnegate(window4, pointExt.f316x);
        F.cnegate(window4, pointExt.t);
    }

    private static void pointLookup(int[] iArr, int i, PointExt pointExt) {
        int i2 = i * 40;
        F.copy(iArr, i2, pointExt.f316x, 0);
        F.copy(iArr, i2 + 10, pointExt.y, 0);
        F.copy(iArr, i2 + 20, pointExt.z, 0);
        F.copy(iArr, i2 + 30, pointExt.t, 0);
    }

    private static void pointLookup(int i, int i2, PointPrecomp pointPrecomp) {
        int i3 = i * PsExtractor.VIDEO_STREAM_MASK;
        for (int i4 = 0; i4 < 8; i4++) {
            int i5 = ((i4 ^ i2) - 1) >> 31;
            F.cmov(i5, precompBase, i3, pointPrecomp.ypx_h, 0);
            F.cmov(i5, precompBase, i3 + 10, pointPrecomp.ymx_h, 0);
            F.cmov(i5, precompBase, i3 + 20, pointPrecomp.xyd, 0);
            i3 += 30;
        }
    }

    private static void pointExtendXY(PointExt pointExt) {
        F.one(pointExt.z);
        F.mul(pointExt.f316x, pointExt.y, pointExt.t);
    }

    private static void pointExtendXY(PointAccum pointAccum) {
        F.one(pointAccum.z);
        F.copy(pointAccum.f314x, 0, pointAccum.u, 0);
        F.copy(pointAccum.y, 0, pointAccum.v, 0);
    }

    private static void pointDouble(PointAccum pointAccum) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArr = pointAccum.u;
        int[] iArrCreate4 = F.create();
        int[] iArrCreate5 = F.create();
        int[] iArr2 = pointAccum.v;
        F.sqr(pointAccum.f314x, iArrCreate);
        F.sqr(pointAccum.y, iArrCreate2);
        F.sqr(pointAccum.z, iArrCreate3);
        F.add(iArrCreate3, iArrCreate3, iArrCreate3);
        F.apm(iArrCreate, iArrCreate2, iArr2, iArrCreate5);
        F.add(pointAccum.f314x, pointAccum.y, iArr);
        F.sqr(iArr, iArr);
        F.sub(iArr2, iArr, iArr);
        F.add(iArrCreate3, iArrCreate5, iArrCreate4);
        F.carry(iArrCreate4);
        F.mul(iArr, iArrCreate4, pointAccum.f314x);
        F.mul(iArrCreate5, iArr2, pointAccum.y);
        F.mul(iArrCreate4, iArrCreate5, pointAccum.z);
    }

    private static void pointCopy(PointExt pointExt, PointExt pointExt2) {
        F.copy(pointExt.f316x, 0, pointExt2.f316x, 0);
        F.copy(pointExt.y, 0, pointExt2.y, 0);
        F.copy(pointExt.z, 0, pointExt2.z, 0);
        F.copy(pointExt.t, 0, pointExt2.t, 0);
    }

    private static void pointCopy(PointAffine pointAffine, PointAccum pointAccum) {
        F.copy(pointAffine.f315x, 0, pointAccum.f314x, 0);
        F.copy(pointAffine.y, 0, pointAccum.y, 0);
        pointExtendXY(pointAccum);
    }

    private static PointExt pointCopy(PointExt pointExt) {
        PointExt pointExt2 = new PointExt();
        pointCopy(pointExt, pointExt2);
        return pointExt2;
    }

    private static PointExt pointCopy(PointAffine pointAffine) {
        PointExt pointExt = new PointExt();
        F.copy(pointAffine.f315x, 0, pointExt.f316x, 0);
        F.copy(pointAffine.y, 0, pointExt.y, 0);
        pointExtendXY(pointExt);
        return pointExt;
    }

    private static PointExt pointCopy(PointAccum pointAccum) {
        PointExt pointExt = new PointExt();
        F.copy(pointAccum.f314x, 0, pointExt.f316x, 0);
        F.copy(pointAccum.y, 0, pointExt.y, 0);
        F.copy(pointAccum.z, 0, pointExt.z, 0);
        F.mul(pointAccum.u, pointAccum.v, pointExt.t);
        return pointExt;
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointExt pointExt2, PointExt pointExt3) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArrCreate4 = F.create();
        int[] iArrCreate5 = F.create();
        int[] iArrCreate6 = F.create();
        int[] iArrCreate7 = F.create();
        int[] iArrCreate8 = F.create();
        if (z) {
            iArr2 = iArrCreate3;
            iArr = iArrCreate4;
            iArr4 = iArrCreate6;
            iArr3 = iArrCreate7;
        } else {
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
            iArr3 = iArrCreate6;
            iArr4 = iArrCreate7;
        }
        F.apm(pointExt.y, pointExt.f316x, iArrCreate2, iArrCreate);
        F.apm(pointExt2.y, pointExt2.f316x, iArr2, iArr);
        F.mul(iArrCreate, iArrCreate3, iArrCreate);
        F.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        F.mul(pointExt.t, pointExt2.t, iArrCreate3);
        F.mul(iArrCreate3, C_d2, iArrCreate3);
        F.mul(pointExt.z, pointExt2.z, iArrCreate4);
        F.add(iArrCreate4, iArrCreate4, iArrCreate4);
        F.apm(iArrCreate2, iArrCreate, iArrCreate8, iArrCreate5);
        F.apm(iArrCreate4, iArrCreate3, iArr4, iArr3);
        F.carry(iArr4);
        F.mul(iArrCreate5, iArrCreate6, pointExt3.f316x);
        F.mul(iArrCreate7, iArrCreate8, pointExt3.y);
        F.mul(iArrCreate6, iArrCreate7, pointExt3.z);
        F.mul(iArrCreate5, iArrCreate8, pointExt3.t);
    }

    private static void pointAddVar(boolean z, PointExt pointExt, PointAccum pointAccum) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArrCreate4 = F.create();
        int[] iArr5 = pointAccum.u;
        int[] iArrCreate5 = F.create();
        int[] iArrCreate6 = F.create();
        int[] iArr6 = pointAccum.v;
        if (z) {
            iArr2 = iArrCreate3;
            iArr = iArrCreate4;
            iArr4 = iArrCreate5;
            iArr3 = iArrCreate6;
        } else {
            iArr = iArrCreate3;
            iArr2 = iArrCreate4;
            iArr3 = iArrCreate5;
            iArr4 = iArrCreate6;
        }
        F.apm(pointAccum.y, pointAccum.f314x, iArrCreate2, iArrCreate);
        F.apm(pointExt.y, pointExt.f316x, iArr2, iArr);
        F.mul(iArrCreate, iArrCreate3, iArrCreate);
        F.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        F.mul(pointAccum.u, pointAccum.v, iArrCreate3);
        F.mul(iArrCreate3, pointExt.t, iArrCreate3);
        F.mul(iArrCreate3, C_d2, iArrCreate3);
        F.mul(pointAccum.z, pointExt.z, iArrCreate4);
        F.add(iArrCreate4, iArrCreate4, iArrCreate4);
        F.apm(iArrCreate2, iArrCreate, iArr6, iArr5);
        F.apm(iArrCreate4, iArrCreate3, iArr4, iArr3);
        F.carry(iArr4);
        F.mul(iArr5, iArrCreate5, pointAccum.f314x);
        F.mul(iArrCreate6, iArr6, pointAccum.y);
        F.mul(iArrCreate5, iArrCreate6, pointAccum.z);
    }

    private static void pointAddPrecomp(PointPrecomp pointPrecomp, PointAccum pointAccum) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArr = pointAccum.u;
        int[] iArrCreate4 = F.create();
        int[] iArrCreate5 = F.create();
        int[] iArr2 = pointAccum.v;
        F.apm(pointAccum.y, pointAccum.f314x, iArrCreate2, iArrCreate);
        F.mul(iArrCreate, pointPrecomp.ymx_h, iArrCreate);
        F.mul(iArrCreate2, pointPrecomp.ypx_h, iArrCreate2);
        F.mul(pointAccum.u, pointAccum.v, iArrCreate3);
        F.mul(iArrCreate3, pointPrecomp.xyd, iArrCreate3);
        F.apm(iArrCreate2, iArrCreate, iArr2, iArr);
        F.apm(pointAccum.z, iArrCreate3, iArrCreate5, iArrCreate4);
        F.carry(iArrCreate5);
        F.mul(iArr, iArrCreate4, pointAccum.f314x);
        F.mul(iArrCreate5, iArr2, pointAccum.y);
        F.mul(iArrCreate4, iArrCreate5, pointAccum.z);
    }

    private static void pointAdd(PointExt pointExt, PointExt pointExt2) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArrCreate4 = F.create();
        int[] iArrCreate5 = F.create();
        int[] iArrCreate6 = F.create();
        int[] iArrCreate7 = F.create();
        int[] iArrCreate8 = F.create();
        F.apm(pointExt.y, pointExt.f316x, iArrCreate2, iArrCreate);
        F.apm(pointExt2.y, pointExt2.f316x, iArrCreate4, iArrCreate3);
        F.mul(iArrCreate, iArrCreate3, iArrCreate);
        F.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        F.mul(pointExt.t, pointExt2.t, iArrCreate3);
        F.mul(iArrCreate3, C_d2, iArrCreate3);
        F.mul(pointExt.z, pointExt2.z, iArrCreate4);
        F.add(iArrCreate4, iArrCreate4, iArrCreate4);
        F.apm(iArrCreate2, iArrCreate, iArrCreate8, iArrCreate5);
        F.apm(iArrCreate4, iArrCreate3, iArrCreate7, iArrCreate6);
        F.carry(iArrCreate7);
        F.mul(iArrCreate5, iArrCreate6, pointExt2.f316x);
        F.mul(iArrCreate7, iArrCreate8, pointExt2.y);
        F.mul(iArrCreate6, iArrCreate7, pointExt2.z);
        F.mul(iArrCreate5, iArrCreate8, pointExt2.t);
    }

    private static void pointAdd(PointExt pointExt, PointAccum pointAccum) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArrCreate4 = F.create();
        int[] iArr = pointAccum.u;
        int[] iArrCreate5 = F.create();
        int[] iArrCreate6 = F.create();
        int[] iArr2 = pointAccum.v;
        F.apm(pointAccum.y, pointAccum.f314x, iArrCreate2, iArrCreate);
        F.apm(pointExt.y, pointExt.f316x, iArrCreate4, iArrCreate3);
        F.mul(iArrCreate, iArrCreate3, iArrCreate);
        F.mul(iArrCreate2, iArrCreate4, iArrCreate2);
        F.mul(pointAccum.u, pointAccum.v, iArrCreate3);
        F.mul(iArrCreate3, pointExt.t, iArrCreate3);
        F.mul(iArrCreate3, C_d2, iArrCreate3);
        F.mul(pointAccum.z, pointExt.z, iArrCreate4);
        F.add(iArrCreate4, iArrCreate4, iArrCreate4);
        F.apm(iArrCreate2, iArrCreate, iArr2, iArr);
        F.apm(iArrCreate4, iArrCreate3, iArrCreate6, iArrCreate5);
        F.carry(iArrCreate6);
        F.mul(iArr, iArrCreate5, pointAccum.f314x);
        F.mul(iArrCreate6, iArr2, pointAccum.y);
        F.mul(iArrCreate5, iArrCreate6, pointAccum.z);
    }

    private static boolean isNeutralElementVar(int[] iArr, int[] iArr2, int[] iArr3) {
        return F.isZeroVar(iArr) && F.areEqualVar(iArr2, iArr3);
    }

    private static boolean isNeutralElementVar(int[] iArr, int[] iArr2) {
        return F.isZeroVar(iArr) && F.isOneVar(iArr2);
    }

    private static boolean implVerify(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4) {
        if (!checkContextVar(bArr3, b)) {
            throw new IllegalArgumentException("ctx");
        }
        byte[] bArrCopy = copy(bArr, i, 32);
        byte[] bArrCopy2 = copy(bArr, i + 32, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        int[] iArr = new int[8];
        if (!checkScalarVar(bArrCopy2, iArr)) {
            return false;
        }
        PointAffine pointAffine = new PointAffine();
        if (!decodePointVar(bArr2, i2, true, pointAffine)) {
            return false;
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[digestCreateDigest.getDigestSize()];
        dom2(digestCreateDigest, b, bArr3);
        digestCreateDigest.update(bArrCopy, 0, 32);
        digestCreateDigest.update(bArr2, i2, 32);
        digestCreateDigest.update(bArr4, i3, i4);
        digestCreateDigest.doFinal(bArr5, 0);
        int[] iArr2 = new int[8];
        decodeScalar(reduceScalar(bArr5), 0, iArr2);
        PointAccum pointAccum = new PointAccum();
        scalarMultStrausVar(iArr, iArr2, pointAffine, pointAccum);
        byte[] bArr6 = new byte[32];
        return encodePoint(pointAccum, bArr6, 0) != 0 && Arrays.areEqual(bArr6, bArrCopy);
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, byte b, byte[] bArr4, int i3, int i4, byte[] bArr5, int i5) {
        if (!checkContextVar(bArr3, b)) {
            throw new IllegalArgumentException("ctx");
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr6 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i, 32);
        digestCreateDigest.doFinal(bArr6, 0);
        byte[] bArr7 = new byte[32];
        pruneScalar(bArr6, 0, bArr7);
        implSign(digestCreateDigest, bArr6, bArr7, bArr2, i2, bArr3, b, bArr4, i3, i4, bArr5, i5);
    }

    private static void implSign(byte[] bArr, int i, byte[] bArr2, byte b, byte[] bArr3, int i2, int i3, byte[] bArr4, int i4) {
        if (!checkContextVar(bArr2, b)) {
            throw new IllegalArgumentException("ctx");
        }
        Digest digestCreateDigest = createDigest();
        byte[] bArr5 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i, 32);
        digestCreateDigest.doFinal(bArr5, 0);
        byte[] bArr6 = new byte[32];
        pruneScalar(bArr5, 0, bArr6);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArr6, bArr7, 0);
        implSign(digestCreateDigest, bArr5, bArr6, bArr7, 0, bArr2, b, bArr3, i2, i3, bArr4, i4);
    }

    private static void implSign(Digest digest, byte[] bArr, byte[] bArr2, byte[] bArr3, int i, byte[] bArr4, byte b, byte[] bArr5, int i2, int i3, byte[] bArr6, int i4) {
        dom2(digest, b, bArr4);
        digest.update(bArr, 32, 32);
        digest.update(bArr5, i2, i3);
        digest.doFinal(bArr, 0);
        byte[] bArrReduceScalar = reduceScalar(bArr);
        byte[] bArr7 = new byte[32];
        scalarMultBaseEncoded(bArrReduceScalar, bArr7, 0);
        dom2(digest, b, bArr4);
        digest.update(bArr7, 0, 32);
        digest.update(bArr3, i, 32);
        digest.update(bArr5, i2, i3);
        digest.doFinal(bArr, 0);
        byte[] bArrCalculateS = calculateS(bArrReduceScalar, reduceScalar(bArr), bArr2);
        System.arraycopy(bArr7, 0, bArr6, i4, 32);
        System.arraycopy(bArrCalculateS, 0, bArr6, i4 + 32, 32);
    }

    private static byte[] getWnafVar(int[] iArr, int i) {
        int[] iArr2 = new int[16];
        int i2 = 8;
        int i3 = 0;
        int i4 = 16;
        int i5 = 0;
        while (true) {
            i2--;
            if (i2 < 0) {
                break;
            }
            int i6 = iArr[i2];
            iArr2[i4 - 1] = (i5 << 16) | (i6 >>> 16);
            i4 -= 2;
            iArr2[i4] = i6;
            i5 = i6;
        }
        byte[] bArr = new byte[253];
        int i7 = 32 - i;
        int i8 = 0;
        int i9 = 0;
        while (i3 < 16) {
            int i10 = iArr2[i3];
            while (i8 < 16) {
                int i11 = i10 >>> i8;
                if ((i11 & 1) == i9) {
                    i8++;
                } else {
                    int i12 = (i11 | 1) << i7;
                    bArr[(i3 << 4) + i8] = (byte) (i12 >> i7);
                    i8 += i;
                    i9 = i12 >>> 31;
                }
            }
            i3++;
            i8 -= 16;
        }
        return bArr;
    }

    private static int getWindow4(int[] iArr, int i) {
        return (iArr[i >>> 3] >>> ((i & 7) << 2)) & 15;
    }

    public static void generatePublicKey(byte[] bArr, int i, byte[] bArr2, int i2) {
        Digest digestCreateDigest = createDigest();
        byte[] bArr3 = new byte[digestCreateDigest.getDigestSize()];
        digestCreateDigest.update(bArr, i, 32);
        digestCreateDigest.doFinal(bArr3, 0);
        byte[] bArr4 = new byte[32];
        pruneScalar(bArr3, 0, bArr4);
        scalarMultBaseEncoded(bArr4, bArr2, i2);
    }

    public static void generatePrivateKey(SecureRandom secureRandom, byte[] bArr) {
        secureRandom.nextBytes(bArr);
    }

    private static int encodePoint(PointAccum pointAccum, byte[] bArr, int i) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        F.inv(pointAccum.z, iArrCreate2);
        F.mul(pointAccum.f314x, iArrCreate2, iArrCreate);
        F.mul(pointAccum.y, iArrCreate2, iArrCreate2);
        F.normalize(iArrCreate);
        F.normalize(iArrCreate2);
        int iCheckPoint = checkPoint(iArrCreate, iArrCreate2);
        F.encode(iArrCreate2, bArr, i);
        int i2 = i + 31;
        bArr[i2] = (byte) (((iArrCreate[0] & 1) << 7) | bArr[i2]);
        return iCheckPoint;
    }

    private static void encode56(long j, byte[] bArr, int i) {
        encode32((int) j, bArr, i);
        encode24((int) (j >>> 32), bArr, i + 4);
    }

    private static void encode32(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    private static void encode24(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
    }

    private static void dom2(Digest digest, byte b, byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = DOM2_PREFIX;
            int length = bArr2.length;
            int i = length + 2;
            int length2 = bArr.length + i;
            byte[] bArr3 = new byte[length2];
            System.arraycopy(bArr2, 0, bArr3, 0, length);
            bArr3[length] = b;
            bArr3[length + 1] = (byte) bArr.length;
            System.arraycopy(bArr, 0, bArr3, i, bArr.length);
            digest.update(bArr3, 0, length2);
        }
    }

    private static void decodeScalar(byte[] bArr, int i, int[] iArr) {
        decode32(bArr, i, iArr, 0, 8);
    }

    private static boolean decodePointVar(byte[] bArr, int i, boolean z, PointAffine pointAffine) {
        byte[] bArrCopy = copy(bArr, i, 32);
        if (!checkPointVar(bArrCopy)) {
            return false;
        }
        byte b = bArrCopy[31];
        int i2 = (b & 128) >>> 7;
        bArrCopy[31] = (byte) (b & 127);
        F.decode(bArrCopy, 0, pointAffine.y);
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        F.sqr(pointAffine.y, iArrCreate);
        F.mul(C_d, iArrCreate, iArrCreate2);
        F.subOne(iArrCreate);
        F.addOne(iArrCreate2);
        if (!F.sqrtRatioVar(iArrCreate, iArrCreate2, pointAffine.f315x)) {
            return false;
        }
        F.normalize(pointAffine.f315x);
        if (i2 == 1 && F.isZeroVar(pointAffine.f315x)) {
            return false;
        }
        if (z ^ (i2 != (pointAffine.f315x[0] & 1))) {
            F.negate(pointAffine.f315x, pointAffine.f315x);
        }
        return true;
    }

    private static void decode32(byte[] bArr, int i, int[] iArr, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            iArr[i2 + i4] = decode32(bArr, (i4 * 4) + i);
        }
    }

    private static int decode32(byte[] bArr, int i) {
        return (bArr[i + 3] << Ascii.CAN) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    private static int decode24(byte[] bArr, int i) {
        return ((bArr[i + 2] & 255) << 16) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8);
    }

    public static Digest createPrehash() {
        return createDigest();
    }

    private static Digest createDigest() {
        return new SHA512Digest();
    }

    private static byte[] copy(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    private static boolean checkScalarVar(byte[] bArr, int[] iArr) {
        decodeScalar(bArr, 0, iArr);
        return !Nat256.gte(iArr, L);
    }

    private static boolean checkPointVar(byte[] bArr) {
        int[] iArr = new int[8];
        decode32(bArr, 0, iArr, 0, 8);
        iArr[7] = iArr[7] & Integer.MAX_VALUE;
        return !Nat256.gte(iArr, P);
    }

    private static int checkPoint(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        int[] iArrCreate4 = F.create();
        F.sqr(iArr, iArrCreate2);
        F.sqr(iArr2, iArrCreate3);
        F.sqr(iArr3, iArrCreate4);
        F.mul(iArrCreate2, iArrCreate3, iArrCreate);
        F.sub(iArrCreate3, iArrCreate2, iArrCreate3);
        F.mul(iArrCreate3, iArrCreate4, iArrCreate3);
        F.sqr(iArrCreate4, iArrCreate4);
        F.mul(iArrCreate, C_d, iArrCreate);
        F.add(iArrCreate, iArrCreate4, iArrCreate);
        F.sub(iArrCreate, iArrCreate3, iArrCreate);
        F.normalize(iArrCreate);
        return F.isZero(iArrCreate);
    }

    private static int checkPoint(int[] iArr, int[] iArr2) {
        int[] iArrCreate = F.create();
        int[] iArrCreate2 = F.create();
        int[] iArrCreate3 = F.create();
        F.sqr(iArr, iArrCreate2);
        F.sqr(iArr2, iArrCreate3);
        F.mul(iArrCreate2, iArrCreate3, iArrCreate);
        F.sub(iArrCreate3, iArrCreate2, iArrCreate3);
        F.mul(iArrCreate, C_d, iArrCreate);
        F.addOne(iArrCreate);
        F.sub(iArrCreate, iArrCreate3, iArrCreate);
        F.normalize(iArrCreate);
        return F.isZero(iArrCreate);
    }

    private static boolean checkContextVar(byte[] bArr, byte b) {
        return (bArr == null && b == 0) || (bArr != null && bArr.length < 256);
    }

    private static byte[] calculateS(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        int[] iArr = new int[16];
        decodeScalar(bArr, 0, iArr);
        int[] iArr2 = new int[8];
        decodeScalar(bArr2, 0, iArr2);
        int[] iArr3 = new int[8];
        decodeScalar(bArr3, 0, iArr3);
        Nat256.mulAddTo(iArr2, iArr3, iArr);
        byte[] bArr4 = new byte[64];
        for (int i = 0; i < 16; i++) {
            encode32(iArr[i], bArr4, i * 4);
        }
        return reduceScalar(bArr4);
    }

    static class F extends X25519Field {
        private F() {
        }
    }

    static class PointAccum {
        int[] u;
        int[] v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f314x;
        int[] y;
        int[] z;

        private PointAccum() {
            this.f314x = F.create();
            this.y = F.create();
            this.z = F.create();
            this.u = F.create();
            this.v = F.create();
        }
    }

    static class PointAffine {

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f315x;
        int[] y;

        private PointAffine() {
            this.f315x = F.create();
            this.y = F.create();
        }
    }

    static class PointExt {
        int[] t;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int[] f316x;
        int[] y;
        int[] z;

        private PointExt() {
            this.f316x = F.create();
            this.y = F.create();
            this.z = F.create();
            this.t = F.create();
        }
    }

    static class PointPrecomp {
        int[] xyd;
        int[] ymx_h;
        int[] ypx_h;

        private PointPrecomp() {
            this.ypx_h = F.create();
            this.ymx_h = F.create();
            this.xyd = F.create();
        }
    }
}
