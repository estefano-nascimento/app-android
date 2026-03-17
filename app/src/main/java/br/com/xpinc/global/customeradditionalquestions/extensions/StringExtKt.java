package br.com.xpinc.global.customeradditionalquestions.extensions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0002"}, d2 = {"", "FlutterError", "(Ljava/lang/String;)Ljava/lang/String;", "", "ColorUtils", "(Ljava/lang/String;)Z", "p0", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public static final String FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Object obj = null;
        switch (str.hashCode()) {
            case -1115143569:
                if (str.equals("heading1")) {
                    return "Soma.Heading1";
                }
                break;
            case -1115143568:
                if (str.equals("heading2")) {
                    return "Soma.Heading2";
                }
                break;
            case -1115143567:
                if (str.equals("heading3")) {
                    int i4 = IsEnabledMessage + 33;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        return "Soma.Heading3";
                    }
                    throw null;
                }
                break;
            case -1115143566:
                if (str.equals("heading4")) {
                    int i5 = ColorUtilsCompanion + 83;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return "Soma.Heading4";
                    }
                    obj.hashCode();
                    throw null;
                }
                break;
        }
        int i6 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return "Soma.Description";
    }

    public static final boolean ColorUtils(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = str;
        boolean z = true;
        if (!new Regex(".*[0-9].*").matches(str2) && !new Regex(".*[a-z].*").matches(str2) && (!new Regex(".*[A-Z].*").matches(str2))) {
            int i2 = ColorUtilsCompanion + 35;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            z = false;
        }
        int i4 = IsEnabledMessage + 111;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public static final String IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" ");
        String strReplace$default = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(str, sb.toString(), "", false, 4, (Object) null), " ", "", false, 4, (Object) null), ".", "", false, 4, (Object) null), ",", ".", false, 4, (Object) null);
        int i2 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strReplace$default;
    }

    public static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            str.length();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        if (str.length() == 0) {
            return str;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast((int) (((double) str.length()) * 0.2d), 1);
        int length = str.length();
        String strTake = StringsKt.take(str, iCoerceAtLeast);
        String strRepeat = StringsKt.repeat("*", RangesKt.coerceAtLeast(length - (iCoerceAtLeast * 2), 0));
        String strTakeLast = StringsKt.takeLast(str, iCoerceAtLeast);
        StringBuilder sb = new StringBuilder();
        sb.append(strTake);
        sb.append(strRepeat);
        sb.append(strTakeLast);
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }
}
