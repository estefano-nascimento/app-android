package com.tencent.turingcam;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes10.dex */
public class WevD9 {
    public static byte[] a() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            String strA = IJMwu.a(IJMwu.D0);
            int[] iArr = {-36, -46, -45, -77, -22, -10, 47, -77, -72, -69, -32, 25, 21, -21, -6, -75, -71, 31, -39, -49, -49};
            for (int i = 0; i < strA.length(); i++) {
                stringBuffer.append((char) (strA.charAt(i) + iArr[i]));
            }
            return stringBuffer.toString().getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = a(bArr2);
        if (bArr == null || bArrA == null || bArr.length == 0) {
            return null;
        }
        int length = bArr.length % 4 == 0 ? (bArr.length >>> 2) + 1 : (bArr.length >>> 2) + 2;
        int[] iArr = new int[length];
        a(bArr, iArr);
        int i = length - 1;
        iArr[i] = bArr.length;
        int length2 = bArrA.length % 4 == 0 ? bArrA.length >>> 2 : (bArrA.length >>> 2) + 1;
        int i2 = length2 >= 4 ? length2 : 4;
        int[] iArr2 = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            iArr2[i3] = 0;
        }
        a(bArrA, iArr2);
        int i4 = iArr[i];
        int i5 = iArr[0];
        int i6 = 0;
        for (int i7 = (52 / length) + 6; i7 > 0; i7--) {
            i6 -= 1640531527;
            int i8 = (i6 >>> 2) & 3;
            int i9 = 0;
            while (i9 < i) {
                int i10 = i9 + 1;
                int i11 = iArr[i10];
                i4 = ((((i4 >>> 5) ^ (i11 << 2)) + ((i11 >>> 3) ^ (i4 << 4))) ^ ((i11 ^ i6) + (i4 ^ iArr2[(i9 & 3) ^ i8]))) + iArr[i9];
                iArr[i9] = i4;
                i9 = i10;
            }
            int i12 = iArr[0];
            i4 = ((((i4 >>> 5) ^ (i12 << 2)) + ((i12 >>> 3) ^ (i4 << 4))) ^ ((i12 ^ i6) + (i4 ^ iArr2[i8 ^ (i9 & 3)]))) + iArr[i];
            iArr[i] = i4;
        }
        byte[] bArr3 = new byte[length << 2];
        a(iArr, length, bArr3);
        return bArr3;
    }

    public static void a(byte[] bArr, int[] iArr) {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < (length >> 2)) {
            int i3 = bArr[i2] & 255;
            iArr[i] = i3;
            int i4 = i3 | ((bArr[i2 + 1] & 255) << 8);
            iArr[i] = i4;
            int i5 = i4 | ((bArr[i2 + 2] & 255) << 16);
            iArr[i] = i5;
            iArr[i] = ((bArr[i2 + 3] & 255) << 24) | i5;
            i++;
            i2 += 4;
        }
        if (i2 < bArr.length) {
            int i6 = i2 + 1;
            iArr[i] = bArr[i2] & 255;
            int i7 = 8;
            while (i6 < bArr.length) {
                iArr[i] = iArr[i] | ((bArr[i6] & 255) << i7);
                i6++;
                i7 += 8;
            }
        }
    }

    public static void a(int[] iArr, int i, byte[] bArr) {
        int length = bArr.length >> 2;
        if (length > i) {
            length = i;
        }
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            bArr[i3] = (byte) (i4 & 255);
            bArr[i3 + 1] = (byte) ((i4 >>> 8) & 255);
            bArr[i3 + 2] = (byte) ((i4 >>> 16) & 255);
            bArr[i3 + 3] = (byte) ((i4 >>> 24) & 255);
            i2++;
            i3 += 4;
        }
        if (i <= length || i3 >= bArr.length) {
            return;
        }
        bArr[i3] = (byte) (iArr[i2] & 255);
        int i5 = 8;
        for (int i6 = i3 + 1; i5 <= 24 && i6 < bArr.length; i6++) {
            bArr[i6] = (byte) ((iArr[i2] >>> i5) & 255);
            i5 += 8;
        }
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null || bArr.length <= 16) {
            return bArr;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable unused) {
            return null;
        }
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArrA = a(bArr2);
        if (bArr == null || bArrA == null || bArr.length == 0 || bArr.length % 4 != 0 || bArr.length < 8) {
            return null;
        }
        int length = bArr.length >>> 2;
        int[] iArr = new int[length];
        a(bArr, iArr);
        int length2 = bArrA.length % 4 == 0 ? bArrA.length >>> 2 : (bArrA.length >>> 2) + 1;
        if (length2 < 4) {
            length2 = 4;
        }
        int[] iArr2 = new int[length2];
        for (int i = 0; i < length2; i++) {
            iArr2[i] = 0;
        }
        a(bArrA, iArr2);
        int i2 = length - 1;
        int i3 = iArr[i2];
        int i4 = iArr[0];
        for (int i5 = ((52 / length) + 6) * (-1640531527); i5 != 0; i5 += 1640531527) {
            int i6 = (i5 >>> 2) & 3;
            int i7 = i2;
            while (i7 > 0) {
                int i8 = iArr[i7 - 1];
                i4 = iArr[i7] - (((i4 ^ i5) + (iArr2[(i7 & 3) ^ i6] ^ i8)) ^ (((i8 >>> 5) ^ (i4 << 2)) + ((i4 >>> 3) ^ (i8 << 4))));
                iArr[i7] = i4;
                i7--;
            }
            int i9 = iArr[i2];
            i4 = iArr[0] - (((i4 ^ i5) + (iArr2[i6 ^ (i7 & 3)] ^ i9)) ^ (((i9 >>> 5) ^ (i4 << 2)) + ((i4 >>> 3) ^ (i9 << 4))));
            iArr[0] = i4;
        }
        int i10 = iArr[i2];
        if (i10 < 0 || i10 > (i2 << 2)) {
            return null;
        }
        byte[] bArr3 = new byte[i10];
        a(iArr, i2, bArr3);
        return bArr3;
    }
}
