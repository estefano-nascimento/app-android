package org.bouncycastle.pqc.crypto.gmss.util;

import org.bouncycastle.crypto.Digest;

/* JADX INFO: loaded from: classes11.dex */
public class WinternitzOTSVerify {
    private int mdsize;
    private Digest messDigestOTS;
    private int w;

    public int getLog(int i) {
        int i2 = 1;
        int i3 = 2;
        while (i3 < i) {
            i3 <<= 1;
            i2++;
        }
        return i2;
    }

    public int getSignatureLength() {
        int digestSize = this.messDigestOTS.getDigestSize();
        int i = this.w;
        int i2 = ((digestSize << 3) + (i - 1)) / i;
        int log = getLog((i2 << i) + 1);
        return digestSize * (i2 + (((log + r3) - 1) / this.w));
    }

    public byte[] Verify(byte[] bArr, byte[] bArr2) {
        int i;
        int i2;
        int i3 = this.mdsize;
        byte[] bArr3 = new byte[i3];
        int i4 = 0;
        this.messDigestOTS.update(bArr, 0, bArr.length);
        this.messDigestOTS.doFinal(bArr3, 0);
        int i5 = this.mdsize;
        int i6 = this.w;
        int i7 = ((i5 << 3) + (i6 - 1)) / i6;
        int log = getLog((i7 << i6) + 1);
        int i8 = this.w;
        int i9 = this.mdsize;
        int i10 = i9 * ((((log + i8) - 1) / i8) + i7);
        if (i10 != bArr2.length) {
            return null;
        }
        byte[] bArr4 = new byte[i10];
        int i11 = 8;
        if (8 % i8 == 0) {
            int i12 = 8 / i8;
            int i13 = (1 << i8) - 1;
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            while (i16 < i3) {
                int i17 = i14;
                int i18 = i15;
                int i19 = 0;
                while (i19 < i12) {
                    int i20 = bArr3[i16] & i13;
                    int i21 = i17 * this.mdsize;
                    int i22 = i16;
                    hashSignatureBlock(bArr2, i21, i13 - i20, bArr4, i21);
                    bArr3[i22] = (byte) (bArr3[i22] >>> this.w);
                    i17++;
                    i19++;
                    i18 += i20;
                    i16 = i22;
                    i12 = i12;
                }
                i16++;
                i14 = i17;
                i15 = i18;
            }
            int i23 = i14;
            int i24 = (i7 << this.w) - i15;
            int i25 = 0;
            while (i25 < log) {
                int i26 = i23 * this.mdsize;
                hashSignatureBlock(bArr2, i26, i13 - (i24 & i13), bArr4, i26);
                int i27 = this.w;
                i24 >>>= i27;
                i23++;
                i25 += i27;
            }
        } else {
            long j = 0;
            if (i8 >= 8) {
                if (i8 < 57) {
                    int i28 = (i9 << 3) - i8;
                    int i29 = (1 << i8) - 1;
                    byte[] bArr5 = new byte[i9];
                    int i30 = 0;
                    int i31 = 0;
                    int i32 = 0;
                    while (i30 <= i28) {
                        int i33 = i30 >>> 3;
                        int i34 = this.w + i30;
                        int i35 = i28;
                        int i36 = (i34 + 7) >>> 3;
                        long j2 = 0;
                        int i37 = 0;
                        while (i33 < i36) {
                            j2 ^= (long) ((bArr3[i33] & 255) << (i37 << 3));
                            i37++;
                            i33++;
                            i36 = i36;
                            i10 = i10;
                            i34 = i34;
                        }
                        int i38 = i34;
                        int i39 = i10;
                        long j3 = i29;
                        long j4 = (j2 >>> (i30 % 8)) & j3;
                        int i40 = i7;
                        i31 = (int) (((long) i31) + j4);
                        int i41 = this.mdsize;
                        System.arraycopy(bArr2, i32 * i41, bArr5, 0, i41);
                        for (long j5 = j4; j5 < j3; j5++) {
                            this.messDigestOTS.update(bArr5, 0, i9);
                            this.messDigestOTS.doFinal(bArr5, 0);
                        }
                        int i42 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i32 * i42, i42);
                        i32++;
                        i7 = i40;
                        i28 = i35;
                        i10 = i39;
                        i30 = i38;
                    }
                    int i43 = i7;
                    i = i10;
                    int i44 = i30 >>> 3;
                    if (i44 < this.mdsize) {
                        int i45 = 0;
                        while (true) {
                            i2 = this.mdsize;
                            if (i44 >= i2) {
                                break;
                            }
                            j ^= (long) ((bArr3[i44] & 255) << (i45 << 3));
                            i45++;
                            i44++;
                        }
                        long j6 = i29;
                        long j7 = (j >>> (i30 % 8)) & j6;
                        i31 = (int) (((long) i31) + j7);
                        System.arraycopy(bArr2, i32 * i2, bArr5, 0, i2);
                        while (j7 < j6) {
                            this.messDigestOTS.update(bArr5, 0, i9);
                            this.messDigestOTS.doFinal(bArr5, 0);
                            j7++;
                        }
                        int i46 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i32 * i46, i46);
                        i32++;
                    }
                    int i47 = (i43 << this.w) - i31;
                    int i48 = 0;
                    while (i48 < log) {
                        int i49 = this.mdsize;
                        System.arraycopy(bArr2, i32 * i49, bArr5, 0, i49);
                        for (long j8 = i47 & i29; j8 < i29; j8++) {
                            this.messDigestOTS.update(bArr5, 0, i9);
                            this.messDigestOTS.doFinal(bArr5, 0);
                        }
                        int i50 = this.mdsize;
                        System.arraycopy(bArr5, 0, bArr4, i32 * i50, i50);
                        int i51 = this.w;
                        i47 >>>= i51;
                        i32++;
                        i48 += i51;
                    }
                }
                this.messDigestOTS.update(bArr4, 0, i);
                byte[] bArr6 = new byte[this.mdsize];
                this.messDigestOTS.doFinal(bArr6, 0);
                return bArr6;
            }
            int i52 = i9 / i8;
            int i53 = (1 << i8) - 1;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            int i57 = 0;
            while (i57 < i52) {
                int i58 = i54;
                int i59 = i4;
                long j9 = 0;
                while (i59 < this.w) {
                    j9 ^= (long) ((bArr3[i58] & 255) << (i59 << 3));
                    i58++;
                    i59++;
                    log = log;
                }
                int i60 = log;
                int i61 = i55;
                int i62 = i56;
                int i63 = 0;
                while (i63 < i11) {
                    int i64 = (int) (j9 & ((long) i53));
                    int i65 = i61 * this.mdsize;
                    hashSignatureBlock(bArr2, i65, i53 - i64, bArr4, i65);
                    j9 >>>= this.w;
                    i61++;
                    i63++;
                    i62 += i64;
                    i53 = i53;
                    i52 = i52;
                    i57 = i57;
                    i11 = i11;
                }
                i57++;
                i55 = i61;
                i56 = i62;
                i54 = i58;
                log = i60;
                i52 = i52;
                i4 = 0;
            }
            int i66 = i53;
            int i67 = log;
            int i68 = this.mdsize % this.w;
            for (int i69 = 0; i69 < i68; i69++) {
                j ^= (long) ((bArr3[i54] & 255) << (i69 << 3));
                i54++;
            }
            int i70 = i55;
            int i71 = i56;
            int i72 = 0;
            while (i72 < (i68 << 3)) {
                int i73 = (int) (j & ((long) i66));
                int i74 = i70 * this.mdsize;
                hashSignatureBlock(bArr2, i74, i66 - i73, bArr4, i74);
                int i75 = this.w;
                j >>>= i75;
                i70++;
                i72 += i75;
                i71 += i73;
            }
            int i76 = (i7 << this.w) - i71;
            int i77 = i70;
            int i78 = 0;
            int i79 = i76;
            while (i78 < i67) {
                int i80 = i77 * this.mdsize;
                hashSignatureBlock(bArr2, i80, i66 - (i79 & i66), bArr4, i80);
                int i81 = this.w;
                i79 >>>= i81;
                i77++;
                i78 += i81;
            }
        }
        i = i10;
        this.messDigestOTS.update(bArr4, 0, i);
        byte[] bArr62 = new byte[this.mdsize];
        this.messDigestOTS.doFinal(bArr62, 0);
        return bArr62;
    }

    private void hashSignatureBlock(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        if (i2 <= 0) {
            System.arraycopy(bArr, i, bArr2, i3, this.mdsize);
            return;
        }
        this.messDigestOTS.update(bArr, i, this.mdsize);
        while (true) {
            this.messDigestOTS.doFinal(bArr2, i3);
            i2--;
            if (i2 <= 0) {
                return;
            } else {
                this.messDigestOTS.update(bArr2, i3, this.mdsize);
            }
        }
    }

    public WinternitzOTSVerify(Digest digest, int i) {
        this.w = i;
        this.messDigestOTS = digest;
        this.mdsize = digest.getDigestSize();
    }
}
