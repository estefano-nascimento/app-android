package br.com.topaz.o0;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private byte a;
    private byte b;
    private final byte c;
    private short d;
    private byte e;
    private byte f;
    private double g;
    private double h;
    private final byte[] i;
    private double j;
    public double k;
    public double l;
    public double m;

    public static short a(byte b) {
        return (b & 128) == 128 ? (short) ((b & 127) + 128) : b;
    }

    public byte[] b() {
        byte[] bArr = new byte[48];
        bArr[0] = (byte) ((this.a << 6) | (this.b << 3) | this.c);
        bArr[1] = (byte) this.d;
        bArr[2] = this.e;
        bArr[3] = this.f;
        int i = (int) (this.g * 65536.0d);
        bArr[4] = (byte) ((i >> 24) & 255);
        bArr[5] = (byte) ((i >> 16) & 255);
        bArr[6] = (byte) ((i >> 8) & 255);
        bArr[7] = (byte) (i & 255);
        long j = (long) (this.h * 65536.0d);
        bArr[8] = (byte) ((j >> 24) & 255);
        bArr[9] = (byte) ((j >> 16) & 255);
        bArr[10] = (byte) ((j >> 8) & 255);
        bArr[11] = (byte) (j & 255);
        byte[] bArr2 = this.i;
        bArr[12] = bArr2[0];
        bArr[13] = bArr2[1];
        bArr[14] = bArr2[2];
        bArr[15] = bArr2[3];
        a(bArr, 16, this.j);
        a(bArr, 24, this.k);
        a(bArr, 32, this.l);
        a(bArr, 40, this.m);
        return bArr;
    }

    public static void a(byte[] bArr, int i, double d) {
        for (int i2 = 0; i2 < 8; i2++) {
            double dPow = Math.pow(2.0d, ((double) (3 - i2)) * 8.0d);
            byte b = (byte) (d / dPow);
            bArr[i + i2] = b;
            d -= ((double) a(b)) * dPow;
        }
        bArr[7] = (byte) (Math.random() * 255.0d);
    }

    public static double a(byte[] bArr, int i) {
        double dA = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (int i2 = 0; i2 < 8; i2++) {
            dA += ((double) a(bArr[i + i2])) * Math.pow(2.0d, ((double) (3 - i2)) * 8.0d);
        }
        return dA;
    }

    public static double a() {
        return (System.currentTimeMillis() / 1000.0d) + 2.2089888E9d;
    }

    public h(byte[] bArr) {
        this.d = (short) 0;
        this.e = (byte) 0;
        this.f = (byte) 0;
        this.g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.h = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        byte[] bArr2 = {0, 0, 0, 0};
        this.i = bArr2;
        this.j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.k = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.l = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        byte b = bArr[0];
        this.a = (byte) ((b >> 6) & 3);
        this.b = (byte) ((b >> 3) & 7);
        this.c = (byte) (b & 7);
        this.d = a(bArr[1]);
        this.e = bArr[2];
        this.f = bArr[3];
        this.g = (((double) bArr[4]) * 256.0d) + ((double) a(bArr[5])) + (((double) a(bArr[6])) / 256.0d) + (((double) a(bArr[7])) / 65536.0d);
        this.h = (((double) a(bArr[8])) * 256.0d) + ((double) a(bArr[9])) + (((double) a(bArr[10])) / 256.0d) + (((double) a(bArr[11])) / 65536.0d);
        bArr2[0] = bArr[12];
        bArr2[1] = bArr[13];
        bArr2[2] = bArr[14];
        bArr2[3] = bArr[15];
        this.j = a(bArr, 16);
        this.k = a(bArr, 24);
        this.l = a(bArr, 32);
        this.m = a(bArr, 40);
    }

    public h() {
        this.a = (byte) 0;
        this.b = (byte) 3;
        this.d = (short) 0;
        this.e = (byte) 0;
        this.f = (byte) 0;
        this.g = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.h = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.i = new byte[]{0, 0, 0, 0};
        this.j = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.k = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.l = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        this.c = (byte) 3;
        this.m = a();
    }
}
