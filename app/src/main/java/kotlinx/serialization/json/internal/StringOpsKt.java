package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u0004*\u00060\u0000j\u0002`\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001a\u0010\u0005\u001a\u00020\n8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\b\u0010\f\"\"\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\r8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0005\u0010\u0010"}, d2 = {"Ljava/lang/StringBuilder;", "Lkotlin/text/ColorUtils;", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "", "FlutterError", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", "[B", "()[B", "", "ColorUtilsCompanion", "[Ljava/lang/String;", "()[Ljava/lang/String;"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class StringOpsKt {
    private static final String[] ColorUtilsCompanion;
    private static final byte[] IsEnabledMessageCompanion;

    static {
        String[] strArr = new String[93];
        for (int i = 0; i < 32; i++) {
            int i2 = (i >> 12) & 15;
            char c = (char) (i2 < 10 ? i2 + 48 : i2 + 87);
            int i3 = (i >> 8) & 15;
            char c2 = (char) (i3 < 10 ? i3 + 48 : i3 + 87);
            int i4 = (i >> 4) & 15;
            char c3 = (char) (i4 < 10 ? i4 + 48 : i4 + 87);
            int i5 = i & 15;
            char c4 = (char) (i5 < 10 ? i5 + 48 : i5 + 87);
            StringBuilder sb = new StringBuilder("\\u");
            sb.append(c);
            sb.append(c2);
            sb.append(c3);
            sb.append(c4);
            strArr[i] = sb.toString();
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        ColorUtilsCompanion = strArr;
        byte[] bArr = new byte[93];
        for (int i6 = 0; i6 < 32; i6++) {
            bArr[i6] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        IsEnabledMessageCompanion = bArr;
    }

    public static final void IsEnabledMessageCompanion(StringBuilder sb, String str) {
        Intrinsics.checkNotNullParameter(sb, "");
        Intrinsics.checkNotNullParameter(str, "");
        sb.append('\"');
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            String[] strArr = ColorUtilsCompanion;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb.append((CharSequence) str, i, i2);
                sb.append(strArr[cCharAt]);
                i = i2 + 1;
            }
        }
        if (i != 0) {
            sb.append((CharSequence) str, i, str.length());
        } else {
            sb.append(str);
        }
        sb.append('\"');
    }

    public static final Boolean FlutterError(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        if (StringsKt.equals(str, "true", true)) {
            return Boolean.TRUE;
        }
        if (StringsKt.equals(str, "false", true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final String[] IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }

    public static final byte[] FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
