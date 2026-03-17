package okio;

import com.google.common.base.Ascii;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: renamed from: okio.-Base64, reason: invalid class name */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\b\u0006\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0014\u0010\u0005\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0004\"\u0014\u0010\u0007\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004"}, d2 = {"", "", "ColorUtils", "(Ljava/lang/String;)[B", "[B", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 2, mv = {1, 4, 1})
public final class Base64 {
    private static final byte[] ColorUtils;
    private static final byte[] IsEnabledMessageCompanion;

    static {
        ByteString.Companion companion = ByteString.INSTANCE;
        ColorUtils = ByteString.Companion.ColorUtils("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").data;
        ByteString.Companion companion2 = ByteString.INSTANCE;
        IsEnabledMessageCompanion = ByteString.Companion.ColorUtils("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").data;
    }

    public static final byte[] ColorUtils(String str) {
        int i;
        char cCharAt;
        Intrinsics.checkNotNullParameter(str, "");
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if ('A' <= cCharAt2 && 'Z' >= cCharAt2) {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && 'z' >= cCharAt2) {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && '9' >= cCharAt2) {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else if (cCharAt2 == '/' || cCharAt2 == '_') {
                i = 63;
            } else {
                if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i4 = (i4 << 6) | i;
            i3++;
            if (i3 % 4 == 0) {
                bArr[i5] = (byte) (i4 >> 16);
                bArr[i5 + 1] = (byte) (i4 >> 8);
                bArr[i5 + 2] = (byte) i4;
                i5 += 3;
            }
        }
        int i7 = i3 % 4;
        if (i7 == 1) {
            return null;
        }
        if (i7 == 2) {
            bArr[i5] = (byte) ((i4 << 12) >> 16);
            i5++;
        } else if (i7 == 3) {
            int i8 = i4 << 6;
            bArr[i5] = (byte) (i8 >> 16);
            bArr[i5 + 1] = (byte) (i8 >> 8);
            i5 += 2;
        }
        if (i5 == i2) {
            return bArr;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i5);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "");
        return bArrCopyOf;
    }

    public static /* synthetic */ String ColorUtilsCompanion(byte[] bArr) {
        byte[] bArr2 = ColorUtils;
        Intrinsics.checkNotNullParameter(bArr, "");
        Intrinsics.checkNotNullParameter(bArr2, "");
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            byte b = bArr[i];
            byte b2 = bArr[i + 1];
            int i3 = i + 3;
            byte b3 = bArr[i + 2];
            bArr3[i2] = bArr2[(b & 255) >> 2];
            bArr3[i2 + 1] = bArr2[((b & 3) << 4) | ((b2 & 255) >> 4)];
            bArr3[i2 + 2] = bArr2[((b2 & Ascii.SI) << 2) | ((b3 & 255) >> 6)];
            bArr3[i2 + 3] = bArr2[b3 & 63];
            i2 += 4;
            i = i3;
        }
        int length2 = bArr.length - length;
        if (length2 == 1) {
            byte b4 = bArr[i];
            bArr3[i2] = bArr2[(b4 & 255) >> 2];
            bArr3[i2 + 1] = bArr2[(b4 & 3) << 4];
            bArr3[i2 + 2] = kotlin.io.encoding.Base64.padSymbol;
            bArr3[i2 + 3] = kotlin.io.encoding.Base64.padSymbol;
        } else if (length2 == 2) {
            byte b5 = bArr[i];
            byte b6 = bArr[i + 1];
            bArr3[i2] = bArr2[(b5 & 255) >> 2];
            bArr3[i2 + 1] = bArr2[((b5 & 3) << 4) | ((b6 & 255) >> 4)];
            bArr3[i2 + 2] = bArr2[(b6 & Ascii.SI) << 2];
            bArr3[i2 + 3] = kotlin.io.encoding.Base64.padSymbol;
        }
        return Platform.ColorUtils(bArr3);
    }
}
