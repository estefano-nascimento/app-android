package com.tencent.turingcam;

import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes10.dex */
public final class cPR64 {
    public static int a(int i, int i2, int i3, int i4, int i5, int[] iArr) {
        return ((i ^ i2) + (iArr[(i4 & 3) ^ i5] ^ i3)) ^ (((i3 >>> 5) ^ (i2 << 2)) + ((i2 >>> 3) ^ (i3 << 4)));
    }

    public static final String b(String str) {
        try {
            byte[] bArrA = a(str);
            byte[] bytes = "DFG#$%^#%(&*M<><".getBytes("UTF-8");
            if (bArrA.length != 0) {
                int[] iArrA = a(bArrA, false);
                if (bytes.length != 16) {
                    byte[] bArr = new byte[16];
                    if (bytes.length < 16) {
                        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
                    } else {
                        System.arraycopy(bytes, 0, bArr, 0, 16);
                    }
                    bytes = bArr;
                }
                int[] iArrA2 = a(bytes, false);
                int length = iArrA.length;
                int i = length - 1;
                if (i > 0) {
                    int i2 = 52 / length;
                    int iA = iArrA[0];
                    for (int i3 = (i2 + 6) * (-1640531527); i3 != 0; i3 += 1640531527) {
                        int i4 = (i3 >>> 2) & 3;
                        int iA2 = iA;
                        int i5 = i;
                        while (i5 > 0) {
                            iA2 = iArrA[i5] - a(i3, iA2, iArrA[i5 - 1], i5, i4, iArrA2);
                            iArrA[i5] = iA2;
                            i5--;
                        }
                        iA = iArrA[0] - a(i3, iA2, iArrA[i], i5, i4, iArrA2);
                        iArrA[0] = iA;
                    }
                }
                int length2 = iArrA.length << 2;
                int i6 = iArrA[iArrA.length - 1];
                if (i6 < length2 - 7 || i6 > length2 - 4) {
                    bArrA = null;
                } else {
                    byte[] bArr2 = new byte[i6];
                    for (int i7 = 0; i7 < i6; i7++) {
                        bArr2[i7] = (byte) (iArrA[i7 >>> 2] >>> ((i7 & 3) << 3));
                    }
                    bArrA = bArr2;
                }
            }
            if (bArrA != null) {
                return new String(bArrA);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static int[] a(byte[] bArr, boolean z) {
        int[] iArr;
        int length = (bArr.length & 3) == 0 ? bArr.length >>> 2 : (bArr.length >>> 2) + 1;
        if (z) {
            iArr = new int[length + 1];
            iArr[length] = bArr.length;
        } else {
            iArr = new int[length];
        }
        int length2 = bArr.length;
        for (int i = 0; i < length2; i++) {
            int i2 = i >>> 2;
            iArr[i2] = iArr[i2] | ((bArr[i] & 255) << ((i & 3) << 3));
        }
        return iArr;
    }

    public static final byte[] a(String str) throws IOException {
        int i;
        byte b;
        int i2;
        byte b2;
        int i3;
        byte b3;
        int i4;
        byte b4;
        byte[] bArr = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, 16, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        int i5 = 0;
        while (i5 < length) {
            while (true) {
                i = i5 + 1;
                b = bArr[bytes[i5]];
                if (i >= length || b != -1) {
                    break;
                }
                i5 = i;
            }
            if (b == -1) {
                break;
            }
            while (true) {
                i2 = i + 1;
                b2 = bArr[bytes[i]];
                if (i2 >= length || b2 != -1) {
                    break;
                }
                i = i2;
            }
            if (b2 == -1) {
                break;
            }
            byteArrayOutputStream.write((b << 2) | ((b2 & 48) >>> 4));
            while (true) {
                i3 = i2 + 1;
                byte b5 = bytes[i2];
                if (b5 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b3 = bArr[b5];
                if (i3 >= length || b3 != -1) {
                    break;
                }
                i2 = i3;
            }
            if (b3 == -1) {
                break;
            }
            byteArrayOutputStream.write(((b2 & Ascii.SI) << 4) | ((b3 & 60) >>> 2));
            while (true) {
                i4 = i3 + 1;
                byte b6 = bytes[i3];
                if (b6 == 61) {
                    return byteArrayOutputStream.toByteArray();
                }
                b4 = bArr[b6];
                if (i4 >= length || b4 != -1) {
                    break;
                }
                i3 = i4;
            }
            if (b4 == -1) {
                break;
            }
            byteArrayOutputStream.write(b4 | ((b3 & 3) << 6));
            i5 = i4;
        }
        return byteArrayOutputStream.toByteArray();
    }
}
