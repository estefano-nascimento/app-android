package com.facetec.sdk;

import com.google.common.base.Ascii;
import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes9.dex */
public final class hk extends FilterInputStream {
    private static final short a = (short) ((Math.sqrt(5.0d) - 1.0d) * Math.pow(2.0d, 15.0d));
    private int b;
    private byte[] c;
    private byte[] d;
    private byte[] e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private final int k;
    private int l;
    private int m;
    private final int n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f192o;
    private int r;

    private void d() {
        int i = this.r;
        if (i < this.k) {
            this.r = i + 1;
        } else {
            this.r = 1;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    public hk(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3) throws IOException {
        this(inputStream, iArr, i, bArr, i2, i3, (byte) 0);
    }

    private hk(InputStream inputStream, int[] iArr, int i, byte[] bArr, int i2, int i3, byte b) throws IOException {
        int i4;
        super(new BufferedInputStream(inputStream, 4096));
        this.g = Integer.MAX_VALUE;
        this.r = 1;
        this.e = new byte[8];
        this.d = new byte[8];
        this.c = new byte[8];
        this.b = 8;
        this.f = 8;
        this.j = Math.min(Math.max(i2, 5), 16);
        this.h = i3;
        if (i3 == 3) {
            System.arraycopy(bArr, 0, this.d, 0, 8);
        }
        long j = (((long) iArr[1]) & KeyboardMap.kValueMask) | ((((long) iArr[0]) & KeyboardMap.kValueMask) << 32);
        if (i == 0) {
            this.i = (int) j;
            long j2 = j >> 3;
            long j3 = a;
            this.l = (int) ((j3 * j2) >> 32);
            this.f192o = (int) (j >> 32);
            i4 = (int) (j2 + j3);
        } else {
            int i5 = (int) j;
            this.i = i5;
            this.l = i5 * i;
            this.f192o = i ^ i5;
            i4 = (int) (j >> 32);
        }
        this.m = i4;
        this.n = 100;
        this.k = 100;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        b();
        int i = this.b;
        if (i >= this.f) {
            return -1;
        }
        byte[] bArr = this.e;
        this.b = i + 1;
        return bArr[i] & 255;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            b();
            int i5 = this.b;
            if (i5 >= this.f) {
                if (i4 == i) {
                    return -1;
                }
                return i2 - (i3 - i4);
            }
            byte[] bArr2 = this.e;
            this.b = i5 + 1;
            bArr[i4] = bArr2[i5];
        }
        return i2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j) throws IOException {
        long j2 = 0;
        while (j2 < j && read() != -1) {
            j2++;
        }
        return j2;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        b();
        return this.f - this.b;
    }

    private void e() {
        if (this.h == 3) {
            byte[] bArr = this.e;
            System.arraycopy(bArr, 0, this.c, 0, bArr.length);
        }
        byte[] bArr2 = this.e;
        int i = ((bArr2[0] << Ascii.CAN) & (-16777216)) + ((bArr2[1] << 16) & 16711680) + ((bArr2[2] << 8) & 65280) + (bArr2[3] & 255);
        int i2 = ((-16777216) & (bArr2[4] << Ascii.CAN)) + (16711680 & (bArr2[5] << 16)) + (65280 & (bArr2[6] << 8)) + (bArr2[7] & 255);
        int i3 = 0;
        while (true) {
            int i4 = this.j;
            if (i3 >= i4) {
                break;
            }
            int i5 = (i4 - i3) * a;
            i2 -= ((i5 + i) ^ ((i << 4) + this.f192o)) ^ ((i >>> 5) + this.m);
            i -= (((i2 << 4) + this.i) ^ (i5 + i2)) ^ ((i2 >>> 5) + this.l);
            i3++;
        }
        byte[] bArr3 = this.e;
        bArr3[0] = (byte) (i >> 24);
        bArr3[1] = (byte) (i >> 16);
        bArr3[2] = (byte) (i >> 8);
        bArr3[3] = (byte) i;
        bArr3[4] = (byte) (i2 >> 24);
        bArr3[5] = (byte) (i2 >> 16);
        bArr3[6] = (byte) (i2 >> 8);
        bArr3[7] = (byte) i2;
        if (this.h == 3) {
            for (int i6 = 0; i6 < 8; i6++) {
                byte[] bArr4 = this.e;
                bArr4[i6] = (byte) (bArr4[i6] ^ this.d[i6]);
            }
            byte[] bArr5 = this.c;
            System.arraycopy(bArr5, 0, this.d, 0, bArr5.length);
        }
    }

    private int b() throws IOException {
        if (this.g == Integer.MAX_VALUE) {
            this.g = ((FilterInputStream) this).in.read();
        }
        if (this.b == 8) {
            byte[] bArr = this.e;
            int i = this.g;
            bArr[0] = (byte) i;
            if (i < 0) {
                throw new IllegalStateException("unexpected block size");
            }
            int i2 = 1;
            do {
                int i3 = ((FilterInputStream) this).in.read(this.e, i2, 8 - i2);
                if (i3 <= 0) {
                    break;
                }
                i2 += i3;
            } while (i2 < 8);
            if (i2 < 8) {
                throw new IllegalStateException("unexpected block size");
            }
            int i4 = this.n;
            if (i4 == this.k) {
                e();
            } else {
                if (this.r <= i4) {
                    e();
                }
                d();
            }
            int i5 = ((FilterInputStream) this).in.read();
            this.g = i5;
            this.b = 0;
            this.f = i5 < 0 ? 8 - (this.e[7] & 255) : 8;
        }
        return this.f;
    }
}
