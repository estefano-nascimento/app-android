package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.Utf8;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public final class Utf8Safe extends Utf8 {

    /* JADX INFO: loaded from: classes6.dex */
    static class UnpairedSurrogateException extends IllegalArgumentException {
    }

    public static String ColorUtilsCompanion(byte[] bArr, int i, int i2) {
        if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = bArr[i];
            if (!Utf8.DecodeUtil.IsEnabledMessageCompanion(b)) {
                break;
            }
            i++;
            Utf8.DecodeUtil.ColorUtilsCompanion(b, cArr, i4);
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte b2 = bArr[i];
            if (Utf8.DecodeUtil.IsEnabledMessageCompanion(b2)) {
                Utf8.DecodeUtil.ColorUtilsCompanion(b2, cArr, i5);
                i5++;
                i = i6;
                while (i < i3) {
                    byte b3 = bArr[i];
                    if (Utf8.DecodeUtil.IsEnabledMessageCompanion(b3)) {
                        i++;
                        Utf8.DecodeUtil.ColorUtilsCompanion(b3, cArr, i5);
                        i5++;
                    }
                }
            } else if (Utf8.DecodeUtil.FlutterError(b2)) {
                if (i6 >= i3) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i += 2;
                Utf8.DecodeUtil.IsEnabledMessageCompanion(b2, bArr[i6], cArr, i5);
                i5++;
            } else if (Utf8.DecodeUtil.ColorUtils(b2)) {
                if (i6 >= i3 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                Utf8.DecodeUtil.IsEnabledMessage(b2, bArr[i6], bArr[i + 2], cArr, i5);
                i5++;
                i += 3;
            } else {
                if (i6 >= i3 - 2) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                Utf8.DecodeUtil.FlutterError(b2, bArr[i6], bArr[i + 2], bArr[i + 3], cArr, i5);
                i5 += 2;
                i += 4;
            }
        }
        return new String(cArr, 0, i5);
    }

    public static String FlutterError(ByteBuffer byteBuffer, int i, int i2) {
        if ((i | i2 | ((byteBuffer.limit() - i) - i2)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i), Integer.valueOf(i2)));
        }
        int i3 = i + i2;
        char[] cArr = new char[i2];
        int i4 = 0;
        while (i < i3) {
            byte b = byteBuffer.get(i);
            if (!Utf8.DecodeUtil.IsEnabledMessageCompanion(b)) {
                break;
            }
            i++;
            Utf8.DecodeUtil.ColorUtilsCompanion(b, cArr, i4);
            i4++;
        }
        int i5 = i4;
        while (i < i3) {
            int i6 = i + 1;
            byte b2 = byteBuffer.get(i);
            if (Utf8.DecodeUtil.IsEnabledMessageCompanion(b2)) {
                Utf8.DecodeUtil.ColorUtilsCompanion(b2, cArr, i5);
                i5++;
                i = i6;
                while (i < i3) {
                    byte b3 = byteBuffer.get(i);
                    if (Utf8.DecodeUtil.IsEnabledMessageCompanion(b3)) {
                        i++;
                        Utf8.DecodeUtil.ColorUtilsCompanion(b3, cArr, i5);
                        i5++;
                    }
                }
            } else if (Utf8.DecodeUtil.FlutterError(b2)) {
                if (i6 >= i3) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                i += 2;
                Utf8.DecodeUtil.IsEnabledMessageCompanion(b2, byteBuffer.get(i6), cArr, i5);
                i5++;
            } else if (Utf8.DecodeUtil.ColorUtils(b2)) {
                if (i6 >= i3 - 1) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                Utf8.DecodeUtil.IsEnabledMessage(b2, byteBuffer.get(i6), byteBuffer.get(i + 2), cArr, i5);
                i5++;
                i += 3;
            } else {
                if (i6 >= i3 - 2) {
                    throw new IllegalArgumentException("Invalid UTF-8");
                }
                Utf8.DecodeUtil.FlutterError(b2, byteBuffer.get(i6), byteBuffer.get(i + 2), byteBuffer.get(i + 3), cArr, i5);
                i5 += 2;
                i += 4;
            }
        }
        return new String(cArr, 0, i5);
    }
}
