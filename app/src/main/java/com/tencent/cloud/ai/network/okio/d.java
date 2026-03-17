package com.tencent.cloud.ai.network.okio;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes10.dex */
public final class d {
    public static final byte[] ColorUtils = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] IsEnabledMessage = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};

    public static String IsEnabledMessage(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            bArr3[i2] = bArr2[(bArr[i] & 255) >> 2];
            int i3 = i + 1;
            bArr3[i2 + 1] = bArr2[((bArr[i] & 3) << 4) | ((bArr[i3] & 255) >> 4)];
            byte b = bArr[i3];
            int i4 = i + 2;
            bArr3[i2 + 2] = bArr2[((b & Ascii.SI) << 2) | ((bArr[i4] & 255) >> 6)];
            bArr3[i2 + 3] = bArr2[bArr[i4] & 63];
            i += 3;
            i2 += 4;
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            bArr3[i2] = bArr2[(bArr[length] & 255) >> 2];
            bArr3[i2 + 1] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i2 + 2] = Base64.padSymbol;
            bArr3[i2 + 3] = Base64.padSymbol;
        } else if (length2 == 2) {
            bArr3[i2] = bArr2[(bArr[length] & 255) >> 2];
            byte b2 = bArr[length];
            int i5 = length + 1;
            bArr3[i2 + 1] = bArr2[((b2 & 3) << 4) | ((bArr[i5] & 255) >> 4)];
            bArr3[i2 + 2] = bArr2[(bArr[i5] & Ascii.SI) << 2];
            bArr3[i2 + 3] = Base64.padSymbol;
        }
        try {
            return new String(bArr3, C.ASCII_NAME);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }
}
