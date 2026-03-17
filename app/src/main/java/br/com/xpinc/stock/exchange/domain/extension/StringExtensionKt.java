package br.com.xpinc.stock.exchange.domain.extension;

import com.dynatrace.android.agent.Global;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0002\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0001¢\u0006\u0004\b\u0002\u0010\t\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u0005\u001a\u001b\u0010\r\u001a\u00020\u0001*\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"", "", "ColorUtilsCompanion", "(Ljava/lang/Number;)Ljava/lang/String;", "", "(Ljava/lang/Double;)Ljava/lang/String;", "", "FlutterError", "(Ljava/lang/Object;)Ljava/lang/String;", "(Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Ljava/util/Locale;", "p0", "IsEnabledMessage", "(Ljava/lang/Double;Ljava/util/Locale;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final String ColorUtilsCompanion(Number number) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(number, "");
        String[] strArr = {"", "K", "M", "G", "T", "P", "E"};
        long jLongValue = number.longValue();
        if (jLongValue < 0) {
            jLongValue *= -1;
            str = Global.HYPHEN;
        }
        double d = jLongValue;
        int iFloor = (int) Math.floor(Math.log10(d));
        int i4 = iFloor / 3;
        if (iFloor >= 3 && i4 < 7) {
            String str2 = new DecimalFormat("#.##").format(d / Math.pow(10.0d, i4 * 3));
            String str3 = strArr[i4];
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(str2);
            sb.append(str3);
            return sb.toString();
        }
        String str4 = new DecimalFormat("#.##").format(jLongValue);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(str4);
        String string = sb2.toString();
        int i5 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return string;
    }

    public static final String ColorUtilsCompanion(Double d) {
        int i = 2 % 2;
        String str = new DecimalFormat("#.##").format(d);
        if (str != null) {
            return str;
        }
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return "";
    }

    public static final String FlutterError(Object obj) {
        String string;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (obj != null && (string = obj.toString()) != null) {
            return string;
        }
        int i3 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return Global.HYPHEN;
    }

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("([_-]|[ \t])").replace(str, "");
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002e A[PHI: r1
      0x002e: PHI (r1v6 double) = (r1v5 double), (r1v19 double) binds: [B:27:0x002c, B:24:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005a A[PHI: r1
      0x005a: PHI (r1v15 double) = (r1v5 double), (r1v19 double) binds: [B:27:0x002c, B:24:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String ColorUtils(java.lang.Double r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r13 == 0) goto L89
            int r2 = r2 + 51
            int r1 = r2 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion = r1
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L24
            java.lang.Number r13 = (java.lang.Number) r13
            double r1 = r13.doubleValue()
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 >= 0) goto L5a
            goto L2e
        L24:
            java.lang.Number r13 = (java.lang.Number) r13
            double r1 = r13.doubleValue()
            int r13 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r13 >= 0) goto L5a
        L2e:
            double r1 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.IsEnabledMessageCompanion(r1)
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            java.lang.String r1 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.IsEnabledMessage(r13)
            java.lang.String r2 = "-"
            java.lang.String r3 = "– "
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r7 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            java.lang.String r8 = "."
            java.lang.String r9 = ","
            r10 = 0
            r11 = 4
            r12 = 0
            java.lang.String r13 = kotlin.text.StringsKt.replace$default(r7, r8, r9, r10, r11, r12)
            int r1 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtilsCompanion
            int r1 = r1 + 15
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            goto L7f
        L5a:
            double r1 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.IsEnabledMessageCompanion(r1)
            java.lang.Double r13 = java.lang.Double.valueOf(r1)
            java.lang.String r1 = br.com.xpinc.stock.exchange.domain.extension.DoubleExtensionsKt.IsEnabledMessage(r13)
            java.lang.String r2 = "."
            java.lang.String r3 = ","
            r4 = 0
            r5 = 4
            r6 = 0
            java.lang.String r13 = kotlin.text.StringsKt.replace$default(r1, r2, r3, r4, r5, r6)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "+ "
            r1.<init>(r2)
            r1.append(r13)
            java.lang.String r13 = r1.toString()
        L7f:
            int r1 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtilsCompanion
            int r1 = r1 + 45
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            return r13
        L89:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtils(java.lang.Double):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String IsEnabledMessage(java.lang.Double r3, java.util.Locale r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtilsCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 67
            int r1 = r1 / 0
            if (r3 == 0) goto L30
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r3 == 0) goto L30
        L1f:
            r1 = r3
            java.lang.Number r1 = (java.lang.Number) r1
            java.text.NumberFormat r4 = java.text.NumberFormat.getNumberInstance(r4)
            double r1 = r3.doubleValue()
            java.lang.String r3 = r4.format(r1)
            if (r3 != 0) goto L3b
        L30:
            java.lang.String r3 = "-"
            int r4 = br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.ColorUtilsCompanion
            int r4 = r4 + 87
            int r1 = r4 % 128
            br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessageCompanion = r1
            int r4 = r4 % r0
        L3b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.extension.StringExtensionKt.IsEnabledMessage(java.lang.Double, java.util.Locale):java.lang.String");
    }
}
