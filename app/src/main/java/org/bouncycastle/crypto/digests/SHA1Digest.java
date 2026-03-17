package org.bouncycastle.crypto.digests;

import com.google.common.base.Ascii;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import org.bouncycastle.util.Memoable;
import org.bouncycastle.util.Pack;

/* JADX INFO: loaded from: classes11.dex */
public class SHA1Digest extends GeneralDigest implements EncodableDigest {
    private static final int DIGEST_LENGTH = 20;
    private static final int Y1 = 1518500249;
    private static final int Y2 = 1859775393;
    private static final int Y3 = -1894007588;
    private static final int Y4 = -899497514;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int[] X;
    private int xOff;

    private int f(int i, int i2, int i3) {
        return (i & i2) | (i3 & (~i));
    }

    private int g(int i, int i2, int i3) {
        return (i & i2) | (i & i3) | (i2 & i3);
    }

    private int h(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    @Override // org.bouncycastle.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest, org.bouncycastle.crypto.Digest
    public void reset() {
        super.reset();
        this.H1 = 1732584193;
        this.H2 = -271733879;
        this.H3 = -1732584194;
        this.H4 = 271733878;
        this.H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
        byte b = bArr[i];
        byte b2 = bArr[i + 1];
        byte b3 = bArr[i + 2];
        byte b4 = bArr[i + 3];
        int[] iArr = this.X;
        int i2 = this.xOff;
        iArr[i2] = (b4 & 255) | (b << Ascii.CAN) | ((b2 & 255) << 16) | ((b3 & 255) << 8);
        int i3 = i2 + 1;
        this.xOff = i3;
        if (i3 == 16) {
            processBlock();
        }
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // org.bouncycastle.crypto.digests.GeneralDigest
    protected void processBlock() {
        for (int i = 16; i < 80; i++) {
            int[] iArr = this.X;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 << 1) | (i2 >>> 31);
        }
        int iH = this.H1;
        int iH2 = this.H2;
        int i3 = this.H3;
        int i4 = this.H4;
        int i5 = this.H5;
        int i6 = 0;
        int i7 = 0;
        while (i6 < 4) {
            int iF = i5 + ((iH << 5) | (iH >>> 27)) + f(iH2, i3, i4) + this.X[i7] + Y1;
            int i8 = (iH2 << 30) | (iH2 >>> 2);
            int iF2 = i4 + ((iF << 5) | (iF >>> 27)) + f(iH, i8, i3) + this.X[i7 + 1] + Y1;
            int i9 = (iH << 30) | (iH >>> 2);
            int iF3 = i3 + ((iF2 << 5) | (iF2 >>> 27)) + f(iF, i9, i8) + this.X[i7 + 2] + Y1;
            i5 = (iF << 30) | (iF >>> 2);
            iH2 = i8 + ((iF3 << 5) | (iF3 >>> 27)) + f(iF2, i5, i9) + this.X[i7 + 3] + Y1;
            i4 = (iF2 << 30) | (iF2 >>> 2);
            iH = i9 + ((iH2 << 5) | (iH2 >>> 27)) + f(iF3, i4, i5) + this.X[i7 + 4] + Y1;
            i3 = (iF3 << 30) | (iF3 >>> 2);
            i6++;
            i7 += 5;
        }
        int i10 = 0;
        while (i10 < 4) {
            int iH3 = i5 + ((iH << 5) | (iH >>> 27)) + h(iH2, i3, i4) + this.X[i7] + Y2;
            int i11 = (iH2 << 30) | (iH2 >>> 2);
            int iH4 = i4 + ((iH3 << 5) | (iH3 >>> 27)) + h(iH, i11, i3) + this.X[i7 + 1] + Y2;
            int i12 = (iH << 30) | (iH >>> 2);
            int iH5 = i3 + ((iH4 << 5) | (iH4 >>> 27)) + h(iH3, i12, i11) + this.X[i7 + 2] + Y2;
            i5 = (iH3 << 30) | (iH3 >>> 2);
            iH2 = i11 + ((iH5 << 5) | (iH5 >>> 27)) + h(iH4, i5, i12) + this.X[i7 + 3] + Y2;
            i4 = (iH4 << 30) | (iH4 >>> 2);
            iH = i12 + ((iH2 << 5) | (iH2 >>> 27)) + h(iH5, i4, i5) + this.X[i7 + 4] + Y2;
            i3 = (iH5 << 30) | (iH5 >>> 2);
            i10++;
            i7 += 5;
        }
        int i13 = 0;
        while (i13 < 4) {
            int iG = i5 + (((((iH << 5) | (iH >>> 27)) + g(iH2, i3, i4)) + this.X[i7]) - 1894007588);
            int i14 = (iH2 << 30) | (iH2 >>> 2);
            int iG2 = i4 + (((((iG << 5) | (iG >>> 27)) + g(iH, i14, i3)) + this.X[i7 + 1]) - 1894007588);
            int i15 = (iH << 30) | (iH >>> 2);
            int iG3 = i3 + (((((iG2 << 5) | (iG2 >>> 27)) + g(iG, i15, i14)) + this.X[i7 + 2]) - 1894007588);
            i5 = (iG << 30) | (iG >>> 2);
            iH2 = i14 + (((((iG3 << 5) | (iG3 >>> 27)) + g(iG2, i5, i15)) + this.X[i7 + 3]) - 1894007588);
            i4 = (iG2 << 30) | (iG2 >>> 2);
            iH = i15 + (((((iH2 << 5) | (iH2 >>> 27)) + g(iG3, i4, i5)) + this.X[i7 + 4]) - 1894007588);
            i3 = (iG3 << 30) | (iG3 >>> 2);
            i13++;
            i7 += 5;
        }
        int i16 = 0;
        while (i16 <= 3) {
            int iH6 = i5 + (((((iH << 5) | (iH >>> 27)) + h(iH2, i3, i4)) + this.X[i7]) - 899497514);
            int i17 = (iH2 << 30) | (iH2 >>> 2);
            int iH7 = i4 + (((((iH6 << 5) | (iH6 >>> 27)) + h(iH, i17, i3)) + this.X[i7 + 1]) - 899497514);
            int i18 = (iH << 30) | (iH >>> 2);
            int iH8 = i3 + (((((iH7 << 5) | (iH7 >>> 27)) + h(iH6, i18, i17)) + this.X[i7 + 2]) - 899497514);
            i5 = (iH6 << 30) | (iH6 >>> 2);
            iH2 = i17 + (((((iH8 << 5) | (iH8 >>> 27)) + h(iH7, i5, i18)) + this.X[i7 + 3]) - 899497514);
            i4 = (iH7 << 30) | (iH7 >>> 2);
            iH = i18 + (((((iH2 << 5) | (iH2 >>> 27)) + h(iH8, i4, i5)) + this.X[i7 + 4]) - 899497514);
            i3 = (iH8 << 30) | (iH8 >>> 2);
            i16++;
            i7 += 5;
        }
        this.H1 += iH;
        this.H2 += iH2;
        this.H3 += i3;
        this.H4 += i4;
        this.H5 += i5;
        this.xOff = 0;
        for (int i19 = 0; i19 < 16; i19++) {
            this.X[i19] = 0;
        }
    }

    @Override // org.bouncycastle.crypto.digests.EncodableDigest
    public byte[] getEncodedState() {
        byte[] bArr = new byte[(this.xOff * 4) + 40];
        super.populateState(bArr);
        Pack.intToBigEndian(this.H1, bArr, 16);
        Pack.intToBigEndian(this.H2, bArr, 20);
        Pack.intToBigEndian(this.H3, bArr, 24);
        Pack.intToBigEndian(this.H4, bArr, 28);
        Pack.intToBigEndian(this.H5, bArr, 32);
        Pack.intToBigEndian(this.xOff, bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            Pack.intToBigEndian(this.X[i], bArr, (i * 4) + 40);
        }
        return bArr;
    }

    @Override // org.bouncycastle.crypto.Digest
    public String getAlgorithmName() {
        return McElieceCCA2KeyGenParameterSpec.SHA1;
    }

    @Override // org.bouncycastle.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.H1, bArr, i);
        Pack.intToBigEndian(this.H2, bArr, i + 4);
        Pack.intToBigEndian(this.H3, bArr, i + 8);
        Pack.intToBigEndian(this.H4, bArr, i + 12);
        Pack.intToBigEndian(this.H5, bArr, i + 16);
        reset();
        return 20;
    }

    @Override // org.bouncycastle.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    private void copyIn(SHA1Digest sHA1Digest) {
        this.H1 = sHA1Digest.H1;
        this.H2 = sHA1Digest.H2;
        this.H3 = sHA1Digest.H3;
        this.H4 = sHA1Digest.H4;
        this.H5 = sHA1Digest.H5;
        int[] iArr = sHA1Digest.X;
        System.arraycopy(iArr, 0, this.X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    public SHA1Digest(byte[] bArr) {
        super(bArr);
        this.X = new int[80];
        this.H1 = Pack.bigEndianToInt(bArr, 16);
        this.H2 = Pack.bigEndianToInt(bArr, 20);
        this.H3 = Pack.bigEndianToInt(bArr, 24);
        this.H4 = Pack.bigEndianToInt(bArr, 28);
        this.H5 = Pack.bigEndianToInt(bArr, 32);
        this.xOff = Pack.bigEndianToInt(bArr, 36);
        for (int i = 0; i != this.xOff; i++) {
            this.X[i] = Pack.bigEndianToInt(bArr, (i * 4) + 40);
        }
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.X = new int[80];
        copyIn(sHA1Digest);
    }

    public SHA1Digest() {
        this.X = new int[80];
        reset();
    }
}
