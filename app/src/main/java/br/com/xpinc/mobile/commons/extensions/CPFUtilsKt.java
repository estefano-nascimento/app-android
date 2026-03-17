package br.com.xpinc.mobile.commons.extensions;

import com.dynatrace.android.agent.Global;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtils", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CPFUtilsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final String ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (str.length() == 11) {
            String strSubstring = str.substring(0, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            String strSubstring2 = str.substring(3, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "");
            String strSubstring3 = str.substring(6, 9);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "");
            String strSubstring4 = str.substring(9, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring4, "");
            StringBuilder sb = new StringBuilder();
            sb.append(strSubstring);
            sb.append(".");
            sb.append(strSubstring2);
            sb.append(".");
            sb.append(strSubstring3);
            sb.append(Global.HYPHEN);
            sb.append(strSubstring4);
            str = sb.toString();
        }
        int i4 = FlutterError + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
        return str;
    }
}
