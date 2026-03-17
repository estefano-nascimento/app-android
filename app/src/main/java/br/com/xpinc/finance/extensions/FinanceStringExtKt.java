package br.com.xpinc.finance.extensions;

import java.text.Normalizer;
import java.util.Random;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\n\u001a\u00020\u0000*\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u0005\u001a\u0019\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b\f\u0010\u0005\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0013\u0010\n\u001a\u00020\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\n\u0010\u0002"}, d2 = {"", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "p0", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "IsEnabledMessage", "(Ljava/lang/String;)D", "", "FlutterError", "(Ljava/lang/CharSequence;)Ljava/lang/String;", "IsEnabledMessageCompanion"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FinanceStringExtKt {
    public static int ColorUtils = 0;
    public static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[^A-Za-z0-9]").replace(str, "");
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    public static final String ColorUtils(String str, String str2) {
        int i = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        char[] charArray = str2.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "");
        int i2 = 0;
        for (char c : charArray) {
            if (c == 'X' || c == 8226) {
                StringBuilder sb = new StringBuilder();
                sb.append(string);
                sb.append(c);
                string = sb.toString();
            } else {
                int i3 = IsEnabledMessage + 27;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                if (c == '#') {
                    try {
                        char cCharAt = str.charAt(i2);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(string);
                        sb2.append(cCharAt);
                        string = sb2.toString();
                    } catch (Exception unused) {
                    }
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(string);
                    sb3.append(c);
                    string = sb3.toString();
                    int i5 = IsEnabledMessage + 99;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }
            i2++;
        }
        return string;
    }

    public static final double IsEnabledMessage(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        double d = Double.parseDouble(new Regex("[^-?\\d]").replace(str, "")) / Math.pow(10.0d, 2.0d);
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return d;
    }

    public static final String FlutterError(CharSequence charSequence) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(charSequence, "");
        String strNormalize = Normalizer.normalize(charSequence, Normalizer.Form.NFD);
        Regex regex = new Regex("\\p{InCombiningDiacriticalMarks}+");
        Intrinsics.checkNotNull(strNormalize);
        String strReplace = regex.replace(strNormalize, "");
        int i2 = FlutterError + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 32 / 0;
        }
        return strReplace;
    }

    private static String FlutterError(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        String strColorUtils = ColorUtils(ColorUtilsCompanion(str), str2);
        int i4 = FlutterError + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtils;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        String strColorUtils = ColorUtils(ColorUtilsCompanion(str), str2);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if ((r1 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        r0 = 4 % 4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        return IsEnabledMessageCompanion(r3, "••.•##.###/####-••");
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r3.length() == 46) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0025, code lost:
    
        if (r3.length() == 11) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        r3 = FlutterError(r3, "•••.###.###-••");
        r1 = br.com.xpinc.finance.extensions.FinanceStringExtKt.IsEnabledMessage + 95;
        br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError = r1 % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String ColorUtils(java.lang.String r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.finance.extensions.FinanceStringExtKt.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            int r1 = r3.length()
            r2 = 46
            if (r1 != r2) goto L3b
            goto L27
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            int r1 = r3.length()
            r2 = 11
            if (r1 != r2) goto L3b
        L27:
            java.lang.String r1 = "•••.###.###-••"
            java.lang.String r3 = FlutterError(r3, r1)
            int r1 = br.com.xpinc.finance.extensions.FinanceStringExtKt.IsEnabledMessage
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.finance.extensions.FinanceStringExtKt.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L41
            r0 = 4
            int r0 = r0 % r0
            goto L41
        L3b:
            java.lang.String r0 = "••.•##.###/####-••"
            java.lang.String r3 = IsEnabledMessageCompanion(r3, r0)
        L41:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.extensions.FinanceStringExtKt.ColorUtils(java.lang.String):java.lang.String");
    }

    public static int IsEnabledMessage() {
        int i = ColorUtilsCompanion;
        int i2 = i % 6084098;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int iNextInt = new Random().nextInt();
        ColorUtils = iNextInt;
        return iNextInt;
    }

    public static final String FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if (str != null) {
            return str;
        }
        int i5 = i2 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return "appxpinvestimentos";
    }
}
