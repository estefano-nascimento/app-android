package br.com.xp.shared.legacy.extensions;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("([_-]|[ \t])").replace(str, "");
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return strReplace;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final CharSequence IsEnabledMessage(String str) {
        String strValueOf;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char cCharAt = str.charAt(0);
            if (Character.isLowerCase(cCharAt)) {
                int i4 = ColorUtils + 25;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    Locale locale = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale, "");
                    strValueOf = CharsKt.titlecase(cCharAt, locale);
                    int i5 = 3 / 0;
                } else {
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "");
                    strValueOf = CharsKt.titlecase(cCharAt, locale2);
                }
            } else {
                strValueOf = String.valueOf(cCharAt);
            }
            sb.append((Object) strValueOf);
            String strSubstring = str.substring(1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "");
            sb.append(strSubstring);
            str = sb.toString();
        }
        String str2 = str;
        int i6 = ColorUtils + 87;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return str2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CharSequence $r8$lambda$ewM4ycfBWS0u1k5pDOkFiTTQxnA(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceIsEnabledMessage = IsEnabledMessage(str);
        int i4 = IsEnabledMessage + 63;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 9 / 0;
        }
        return charSequenceIsEnabledMessage;
    }
}
