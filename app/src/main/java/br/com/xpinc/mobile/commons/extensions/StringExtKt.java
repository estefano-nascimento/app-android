package br.com.xpinc.mobile.commons.extensions;

import java.text.Normalizer;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0019\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0002"}, d2 = {"", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final String IsEnabledMessage(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        Intrinsics.checkNotNullExpressionValue(strNormalize, "");
        String strReplace = new Regex("[^\\p{ASCII}]").replace(strNormalize, "");
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 95 / 0;
        }
        return strReplace;
    }

    public static final String FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            str.length();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(str.charAt(0));
        Intrinsics.checkNotNull(strValueOf, "");
        String upperCase = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "");
        sb.append((Object) upperCase);
        String strSubstring = str.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        sb.append(strSubstring);
        String string = sb.toString();
        int i3 = ColorUtils + 49;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    private static final CharSequence ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strFlutterError = FlutterError(str);
        int i4 = IsEnabledMessage + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strFlutterError;
        }
        throw null;
    }

    public static final String IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        char[] charArray = str2.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "");
        int i2 = 0;
        for (char c : charArray) {
            int i3 = IsEnabledMessage + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            if (c == 'X') {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(c);
                string = sb.toString();
            } else if (c != '#') {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(c);
                string = sb2.toString();
                int i5 = ColorUtils + 87;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            } else {
                try {
                    char cCharAt = str.charAt(i2);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string);
                    sb3.append(cCharAt);
                    string = sb3.toString();
                } catch (Exception unused) {
                }
            }
            i2++;
        }
        return string;
    }

    public static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[^A-Za-z0-9 ]").replace(str, "");
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    public static /* synthetic */ CharSequence ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(str);
            throw null;
        }
        CharSequence charSequenceColorUtilsCompanion = ColorUtilsCompanion(str);
        int i3 = ColorUtils + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 38 / 0;
        }
        return charSequenceColorUtilsCompanion;
    }
}
