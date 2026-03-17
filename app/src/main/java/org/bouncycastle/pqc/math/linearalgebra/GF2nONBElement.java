package org.bouncycastle.pqc.math.linearalgebra;

import android.support.v4.media.session.PlaybackStateCompat;
import com.dynatrace.android.agent.AdkSettings;
import com.google.cloud.datastore.core.number.NumberComparisonHelper;
import com.google.common.primitives.Longs;
import io.flutter.embedding.android.KeyboardMap;
import io.ktor.util.date.GMTDateParser;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.time.DurationKt;
import org.bouncycastle.util.Arrays;

/* JADX INFO: loaded from: classes11.dex */
public class GF2nONBElement extends GF2nElement {
    private static final int MAXLONG = 64;
    private int mBit;
    private int mLength;
    private long[] mPol;
    private static final long[] mBitmask = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, PlaybackStateCompat.ACTION_PLAY_FROM_URI, PlaybackStateCompat.ACTION_PREPARE, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, PlaybackStateCompat.ACTION_PREPARE_FROM_URI, PlaybackStateCompat.ACTION_SET_REPEAT_MODE, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE, PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, 1073741824, 2147483648L, 4294967296L, 8589934592L, 17179869184L, 34359738368L, 68719476736L, 137438953472L, 274877906944L, 549755813888L, 1099511627776L, 2199023255552L, 4398046511104L, 8796093022208L, 17592186044416L, 35184372088832L, 70368744177664L, 140737488355328L, 281474976710656L, 562949953421312L, 1125899906842624L, 2251799813685248L, 4503599627370496L, NumberComparisonHelper.MAX_SAFE_LONG, 18014398509481984L, 36028797018963968L, 72057594037927936L, 144115188075855872L, 288230376151711744L, 576460752303423488L, 1152921504606846976L, 2305843009213693952L, Longs.MAX_POWER_OF_TWO, Long.MIN_VALUE};
    private static final long[] mMaxmask = {1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647L, KeyboardMap.kValueMask, 8589934591L, 17179869183L, 34359738367L, 68719476735L, 137438953471L, 274877906943L, 549755813887L, 1099511627775L, 2199023255551L, 4398046511103L, 8796093022207L, 17592186044415L, 35184372088831L, 70368744177663L, 140737488355327L, 281474976710655L, 562949953421311L, 1125899906842623L, 2251799813685247L, 4503599627370495L, 9007199254740991L, 18014398509481983L, 36028797018963967L, 72057594037927935L, 144115188075855871L, 288230376151711743L, 576460752303423487L, 1152921504606846975L, 2305843009213693951L, DurationKt.MAX_MILLIS, Long.MAX_VALUE, -1};
    private static final int[] mIBY64 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public int trace() {
        int i = this.mLength - 1;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            for (int i4 = 0; i4 < 64; i4++) {
                if ((this.mPol[i3] & mBitmask[i4]) != 0) {
                    i2 ^= 1;
                }
            }
        }
        int i5 = this.mBit;
        for (int i6 = 0; i6 < i5; i6++) {
            if ((this.mPol[i] & mBitmask[i6]) != 0) {
                i2 ^= 1;
            }
        }
        return i2;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString(int i) {
        StringBuilder sb;
        String string;
        long[] element = getElement();
        int i2 = this.mBit;
        String string2 = "";
        if (i == 2) {
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                if ((element[element.length - 1] & (1 << i2)) == 0) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string2);
                    sb2.append(AdkSettings.PLATFORM_TYPE_MOBILE);
                    string = sb2.toString();
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string2);
                    sb3.append("1");
                    string = sb3.toString();
                }
                string2 = string;
            }
            for (int length = element.length - 2; length >= 0; length--) {
                for (int i3 = 63; i3 >= 0; i3--) {
                    if ((element[length] & mBitmask[i3]) == 0) {
                        sb = new StringBuilder();
                        sb.append(string2);
                        sb.append(AdkSettings.PLATFORM_TYPE_MOBILE);
                    } else {
                        sb = new StringBuilder();
                        sb.append(string2);
                        sb.append("1");
                    }
                    string2 = sb.toString();
                }
            }
        } else if (i == 16) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
            for (int length2 = element.length - 1; length2 >= 0; length2--) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(string2);
                sb4.append(cArr[((int) (element[length2] >>> 60)) & 15]);
                String string3 = sb4.toString();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(string3);
                sb5.append(cArr[((int) (element[length2] >>> 56)) & 15]);
                String string4 = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(string4);
                sb6.append(cArr[((int) (element[length2] >>> 52)) & 15]);
                String string5 = sb6.toString();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string5);
                sb7.append(cArr[((int) (element[length2] >>> 48)) & 15]);
                String string6 = sb7.toString();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(string6);
                sb8.append(cArr[((int) (element[length2] >>> 44)) & 15]);
                String string7 = sb8.toString();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(string7);
                sb9.append(cArr[((int) (element[length2] >>> 40)) & 15]);
                String string8 = sb9.toString();
                StringBuilder sb10 = new StringBuilder();
                sb10.append(string8);
                sb10.append(cArr[((int) (element[length2] >>> 36)) & 15]);
                String string9 = sb10.toString();
                StringBuilder sb11 = new StringBuilder();
                sb11.append(string9);
                sb11.append(cArr[((int) (element[length2] >>> 32)) & 15]);
                String string10 = sb11.toString();
                StringBuilder sb12 = new StringBuilder();
                sb12.append(string10);
                sb12.append(cArr[((int) (element[length2] >>> 28)) & 15]);
                String string11 = sb12.toString();
                StringBuilder sb13 = new StringBuilder();
                sb13.append(string11);
                sb13.append(cArr[((int) (element[length2] >>> 24)) & 15]);
                String string12 = sb13.toString();
                StringBuilder sb14 = new StringBuilder();
                sb14.append(string12);
                sb14.append(cArr[((int) (element[length2] >>> 20)) & 15]);
                String string13 = sb14.toString();
                StringBuilder sb15 = new StringBuilder();
                sb15.append(string13);
                sb15.append(cArr[((int) (element[length2] >>> 16)) & 15]);
                String string14 = sb15.toString();
                StringBuilder sb16 = new StringBuilder();
                sb16.append(string14);
                sb16.append(cArr[((int) (element[length2] >>> 12)) & 15]);
                String string15 = sb16.toString();
                StringBuilder sb17 = new StringBuilder();
                sb17.append(string15);
                sb17.append(cArr[((int) (element[length2] >>> 8)) & 15]);
                String string16 = sb17.toString();
                StringBuilder sb18 = new StringBuilder();
                sb18.append(string16);
                sb18.append(cArr[((int) (element[length2] >>> 4)) & 15]);
                String string17 = sb18.toString();
                StringBuilder sb19 = new StringBuilder();
                sb19.append(string17);
                sb19.append(cArr[((int) element[length2]) & 15]);
                String string18 = sb19.toString();
                StringBuilder sb20 = new StringBuilder();
                sb20.append(string18);
                sb20.append(" ");
                string2 = sb20.toString();
            }
        }
        return string2;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public String toString() {
        return toString(16);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public BigInteger toFlexiBigInt() {
        return new BigInteger(1, toByteArray());
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public byte[] toByteArray() {
        int i = ((this.mDegree - 1) >> 3) + 1;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = (i2 & 7) << 3;
            bArr[(i - i2) - 1] = (byte) ((this.mPol[i2 >>> 3] & (255 << i3)) >>> i3);
        }
        return bArr;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public boolean testRightmostBit() {
        return (this.mPol[this.mLength - 1] & mBitmask[this.mBit - 1]) != 0;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    boolean testBit(int i) {
        return i >= 0 && i <= this.mDegree && (this.mPol[i >>> 6] & mBitmask[i & 63]) != 0;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit;
        int i3 = i2 - 1;
        long[] jArr = mBitmask;
        long j = jArr[63];
        boolean z = (element[i] & jArr[i3]) != 0;
        int i4 = 0;
        while (i4 < i) {
            long j2 = element[i4];
            boolean z2 = (j2 & j) != 0;
            long j3 = j2 << 1;
            element[i4] = j3;
            if (z) {
                element[i4] = 1 ^ j3;
            }
            i4++;
            z = z2;
        }
        long j4 = element[i];
        long[] jArr2 = mBitmask;
        boolean z3 = (jArr2[i3] & j4) != 0;
        long j5 = j4 << 1;
        element[i] = j5;
        if (z) {
            element[i] = j5 ^ 1;
        }
        if (z3) {
            element[i] = jArr2[i2] ^ element[i];
        }
        assign(element);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void squareRootThis() {
        long[] element = getElement();
        int i = this.mLength - 1;
        int i2 = this.mBit;
        long j = mBitmask[63];
        boolean z = (element[0] & 1) != 0;
        int i3 = i;
        while (i3 >= 0) {
            long j2 = element[i3];
            boolean z2 = (j2 & 1) != 0;
            long j3 = j2 >>> 1;
            element[i3] = j3;
            if (z) {
                if (i3 == i) {
                    element[i3] = j3 ^ mBitmask[i2 - 1];
                } else {
                    element[i3] = j3 ^ j;
                }
            }
            i3--;
            z = z2;
        }
        assign(element);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement squareRoot() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareRootThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement square() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.squareThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement solveQuadraticEquation() throws RuntimeException {
        if (trace() == 1) {
            throw new RuntimeException();
        }
        long j = mBitmask[63];
        long[] jArr = new long[this.mLength];
        long j2 = 0;
        for (int i = 0; i < this.mLength - 1; i++) {
            for (int i2 = 1; i2 < 64; i2++) {
                long[] jArr2 = mBitmask;
                long j3 = jArr2[i2];
                long j4 = j3 & this.mPol[i];
                if ((j4 == 0 || (j2 & jArr2[i2 - 1]) == 0) && (j4 != 0 || (jArr2[i2 - 1] & j2) != 0)) {
                    j2 ^= j3;
                }
            }
            jArr[i] = j2;
            long j5 = j2 & j;
            j2 = ((j5 == 0 || (this.mPol[i + 1] & 1) != 1) && !(j5 == 0 && (this.mPol[i + 1] & 1) == 0)) ? 1L : 0L;
        }
        int i3 = this.mDegree;
        long j6 = this.mPol[this.mLength - 1];
        for (int i4 = 1; i4 < (i3 & 63); i4++) {
            long[] jArr3 = mBitmask;
            long j7 = jArr3[i4];
            long j8 = j7 & j6;
            if ((j8 == 0 || (jArr3[i4 - 1] & j2) == 0) && (j8 != 0 || (jArr3[i4 - 1] & j2) != 0)) {
                j2 ^= j7;
            }
        }
        jArr[this.mLength - 1] = j2;
        return new GF2nONBElement((GF2nONBField) this.mField, jArr);
    }

    void reverseOrder() {
        this.mPol = getElementReverseOrder();
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void multiplyThisBy(GFElement gFElement) throws RuntimeException {
        int i;
        boolean z;
        char c;
        boolean z2;
        char c2;
        int[][] iArr;
        if (!(gFElement instanceof GF2nONBElement)) {
            throw new RuntimeException("The elements have different representation: not yet implemented");
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement;
        if (!this.mField.equals(gF2nONBElement.mField)) {
            throw new RuntimeException();
        }
        if (equals(gFElement)) {
            squareThis();
            return;
        }
        long[] jArr = this.mPol;
        long[] jArr2 = gF2nONBElement.mPol;
        long[] jArr3 = new long[this.mLength];
        int[][] iArr2 = ((GF2nONBField) this.mField).mMult;
        int i2 = this.mLength;
        int i3 = i2 - 1;
        int i4 = this.mBit;
        long[] jArr4 = mBitmask;
        long j = jArr4[63];
        long j2 = jArr4[i4 - 1];
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.mDegree) {
            int i7 = i5;
            int i8 = i7;
            while (i7 < this.mDegree) {
                int[] iArr3 = mIBY64;
                int i9 = iArr3[i7];
                int[] iArr4 = iArr2[i7];
                int i10 = iArr4[i5];
                int i11 = iArr3[i10];
                long j3 = jArr[i9];
                long[] jArr5 = mBitmask;
                if ((j3 & jArr5[i7 & 63]) != 0) {
                    if ((jArr2[i11] & jArr5[i10 & 63]) != 0) {
                        i8 ^= 1;
                    }
                    int i12 = iArr4[1];
                    iArr = iArr2;
                    if (i12 != -1 && (jArr2[iArr3[i12]] & jArr5[i12 & 63]) != 0) {
                        i8 ^= 1;
                    }
                } else {
                    iArr = iArr2;
                }
                i7++;
                iArr2 = iArr;
                i5 = 0;
            }
            int[][] iArr5 = iArr2;
            int i13 = mIBY64[i6];
            if (i8 != 0) {
                jArr3[i13] = jArr3[i13] ^ mBitmask[i6 & 63];
            }
            if (this.mLength > 1) {
                boolean z3 = (jArr[i3] & 1) == 1;
                int i14 = i2 - 2;
                int i15 = i14;
                while (i15 >= 0) {
                    long j4 = jArr[i15];
                    boolean z4 = (j4 & 1) != 0;
                    long j5 = j4 >>> 1;
                    jArr[i15] = j5;
                    if (z3) {
                        jArr[i15] = j5 ^ j;
                    }
                    i15--;
                    z3 = z4;
                }
                long j6 = jArr[i3] >>> 1;
                jArr[i3] = j6;
                if (z3) {
                    jArr[i3] = j6 ^ j2;
                }
                boolean z5 = (jArr2[i3] & 1) == 1;
                while (i14 >= 0) {
                    long j7 = jArr2[i14];
                    boolean z6 = (j7 & 1) != 0;
                    long j8 = j7 >>> 1;
                    jArr2[i14] = j8;
                    if (z5) {
                        jArr2[i14] = j8 ^ j;
                    }
                    i14--;
                    z5 = z6;
                }
                long j9 = jArr2[i3] >>> 1;
                jArr2[i3] = j9;
                if (z5) {
                    jArr2[i3] = j9 ^ j2;
                }
                i = 0;
            } else {
                i = 0;
                long j10 = jArr[0];
                if ((j10 & 1) == 1) {
                    c = 1;
                    z = true;
                } else {
                    z = false;
                    c = 1;
                }
                long j11 = j10 >>> c;
                jArr[0] = j11;
                if (z) {
                    jArr[0] = j11 ^ j2;
                }
                long j12 = jArr2[0];
                if ((j12 & 1) == 1) {
                    c2 = 1;
                    z2 = true;
                } else {
                    z2 = false;
                    c2 = 1;
                }
                long j13 = j12 >>> c2;
                jArr2[0] = j13;
                if (z2) {
                    jArr2[0] = j13 ^ j2;
                }
            }
            i6++;
            i5 = i;
            iArr2 = iArr5;
        }
        assign(jArr3);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement multiply(GFElement gFElement) throws RuntimeException {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.multiplyThisBy(gFElement);
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean isZero() {
        boolean z = true;
        for (int i = 0; i < this.mLength && z; i++) {
            z = z && this.mPol[i] == 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033  */
    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean isOne() {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            r3 = r0
            r2 = r1
        L4:
            int r4 = r8.mLength
            int r4 = r4 - r0
            if (r2 >= r4) goto L1d
            if (r3 == 0) goto L1d
            if (r3 == 0) goto L19
            long[] r3 = r8.mPol
            r4 = r3[r2]
            r6 = -1
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 != 0) goto L19
            r3 = r0
            goto L1a
        L19:
            r3 = r1
        L1a:
            int r2 = r2 + 1
            goto L4
        L1d:
            if (r3 == 0) goto L35
            if (r3 == 0) goto L33
            long[] r2 = r8.mPol
            r3 = r2[r4]
            long[] r2 = org.bouncycastle.pqc.math.linearalgebra.GF2nONBElement.mMaxmask
            int r5 = r8.mBit
            int r5 = r5 - r0
            r5 = r2[r5]
            long r2 = r3 & r5
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 != 0) goto L33
            goto L34
        L33:
            r0 = r1
        L34:
            r3 = r0
        L35:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.math.linearalgebra.GF2nONBElement.isOne():boolean");
    }

    public void invertThis() throws ArithmeticException {
        if (isZero()) {
            throw new ArithmeticException();
        }
        int i = 31;
        boolean z = false;
        while (!z && i >= 0) {
            if ((((long) (this.mDegree - 1)) & mBitmask[i]) != 0) {
                z = true;
            }
            i--;
        }
        ZERO((GF2nONBField) this.mField);
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        int i2 = 1;
        while (i >= 0) {
            GF2nElement gF2nElement = (GF2nElement) gF2nONBElement.clone();
            for (int i3 = 1; i3 <= i2; i3++) {
                gF2nElement.squareThis();
            }
            gF2nONBElement.multiplyThisBy(gF2nElement);
            i2 <<= 1;
            if ((((long) (this.mDegree - 1)) & mBitmask[i]) != 0) {
                gF2nONBElement.squareThis();
                gF2nONBElement.multiplyThisBy(this);
                i2++;
            }
            i--;
        }
        gF2nONBElement.squareThis();
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement invert() throws ArithmeticException {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.invertThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public void increaseThis() {
        addToThis(ONE((GF2nONBField) this.mField));
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    public GF2nElement increase() {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.increaseThis();
        return gF2nONBElement;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public int hashCode() {
        return Arrays.hashCode(this.mPol);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof GF2nONBElement)) {
            return false;
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) obj;
        for (int i = 0; i < this.mLength; i++) {
            if (this.mPol[i] != gF2nONBElement.mPol[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement, org.bouncycastle.pqc.math.linearalgebra.GFElement
    public Object clone() {
        return new GF2nONBElement(this);
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignZero() {
        this.mPol = new long[this.mLength];
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GF2nElement
    void assignOne() {
        int i = 0;
        while (true) {
            int i2 = this.mLength - 1;
            if (i >= i2) {
                this.mPol[i2] = mMaxmask[this.mBit - 1];
                return;
            } else {
                this.mPol[i] = -1;
                i++;
            }
        }
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public void addToThis(GFElement gFElement) throws RuntimeException {
        if (!(gFElement instanceof GF2nONBElement)) {
            throw new RuntimeException();
        }
        GF2nONBElement gF2nONBElement = (GF2nONBElement) gFElement;
        if (!this.mField.equals(gF2nONBElement.mField)) {
            throw new RuntimeException();
        }
        for (int i = 0; i < this.mLength; i++) {
            long[] jArr = this.mPol;
            jArr[i] = jArr[i] ^ gF2nONBElement.mPol[i];
        }
    }

    @Override // org.bouncycastle.pqc.math.linearalgebra.GFElement
    public GFElement add(GFElement gFElement) throws RuntimeException {
        GF2nONBElement gF2nONBElement = new GF2nONBElement(this);
        gF2nONBElement.addToThis(gFElement);
        return gF2nONBElement;
    }

    private long[] getElementReverseOrder() {
        long[] jArr = new long[this.mPol.length];
        for (int i = 0; i < this.mDegree; i++) {
            if (testBit((this.mDegree - i) - 1)) {
                int i2 = i >>> 6;
                jArr[i2] = jArr[i2] | mBitmask[i & 63];
            }
        }
        return jArr;
    }

    private long[] getElement() {
        long[] jArr = this.mPol;
        long[] jArr2 = new long[jArr.length];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    private void assign(long[] jArr) {
        System.arraycopy(jArr, 0, this.mPol, 0, this.mLength);
    }

    private void assign(byte[] bArr) {
        this.mPol = new long[this.mLength];
        for (int i = 0; i < bArr.length; i++) {
            long[] jArr = this.mPol;
            int i2 = i >>> 3;
            jArr[i2] = jArr[i2] | ((((long) bArr[(bArr.length - 1) - i]) & 255) << ((i & 7) << 3));
        }
    }

    private void assign(BigInteger bigInteger) {
        assign(bigInteger.toByteArray());
    }

    public static GF2nONBElement ZERO(GF2nONBField gF2nONBField) {
        return new GF2nONBElement(gF2nONBField, new long[gF2nONBField.getONBLength()]);
    }

    public static GF2nONBElement ONE(GF2nONBField gF2nONBField) {
        int oNBLength = gF2nONBField.getONBLength();
        long[] jArr = new long[oNBLength];
        int i = 0;
        while (true) {
            int i2 = oNBLength - 1;
            if (i >= i2) {
                jArr[i2] = mMaxmask[gF2nONBField.getONBBit() - 1];
                return new GF2nONBElement(gF2nONBField, jArr);
            }
            jArr[i] = -1;
            i++;
        }
    }

    private GF2nONBElement(GF2nONBField gF2nONBField, long[] jArr) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = jArr;
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, byte[] bArr) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bArr);
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, SecureRandom secureRandom) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        int i = this.mLength;
        long[] jArr = new long[i];
        this.mPol = jArr;
        if (i <= 1) {
            jArr[0] = secureRandom.nextLong();
            long[] jArr2 = this.mPol;
            jArr2[0] = jArr2[0] >>> (64 - this.mBit);
        } else {
            for (int i2 = 0; i2 < this.mLength - 1; i2++) {
                this.mPol[i2] = secureRandom.nextLong();
            }
            this.mPol[this.mLength - 1] = secureRandom.nextLong() >>> (64 - this.mBit);
        }
    }

    public GF2nONBElement(GF2nONBField gF2nONBField, BigInteger bigInteger) {
        this.mField = gF2nONBField;
        this.mDegree = this.mField.getDegree();
        this.mLength = gF2nONBField.getONBLength();
        this.mBit = gF2nONBField.getONBBit();
        this.mPol = new long[this.mLength];
        assign(bigInteger);
    }

    public GF2nONBElement(GF2nONBElement gF2nONBElement) {
        this.mField = gF2nONBElement.mField;
        this.mDegree = this.mField.getDegree();
        this.mLength = ((GF2nONBField) this.mField).getONBLength();
        this.mBit = ((GF2nONBField) this.mField).getONBBit();
        this.mPol = new long[this.mLength];
        assign(gF2nONBElement.getElement());
    }
}
