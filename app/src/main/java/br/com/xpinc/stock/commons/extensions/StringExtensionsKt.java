package br.com.xpinc.stock.commons.extensions;

import com.dynatrace.android.agent.Global;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\u001a\u0011\u0010\u0001\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0003\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\b\u0010\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\t¢\u0006\u0004\b\u0003\u0010\n"}, d2 = {"", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "p0", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "IsEnabledMessage", "Ljava/util/Locale;", "(Ljava/lang/String;Ljava/util/Locale;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StringExtensionsKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final String ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("\\s+").replace(str, " ");
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    public static final String FlutterError(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strReplace = new Regex("[0-9]").replace(str, "");
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strReplace;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String IsEnabledMessageCompanion(java.lang.String r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.StringExtensionsKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            r1 = 7
            int r1 = r1 / 0
            if (r4 == 0) goto L20
            goto L17
        L15:
            if (r4 == 0) goto L20
        L17:
            r1 = r4
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            boolean r1 = kotlin.text.StringsKt.isBlank(r1)
            if (r1 == 0) goto L21
        L20:
            r4 = r2
        L21:
            int r1 = br.com.xpinc.stock.commons.extensions.StringExtensionsKt.ColorUtils
            int r1 = r1 + 111
            int r3 = r1 % 128
            br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L2d
            return r4
        L2d:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion(java.lang.String):java.lang.String");
    }

    public static final String ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (StringsKt.endsWith$default(str, Global.HYPHEN, false, 2, (Object) null)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" ");
            sb.append(str2);
            return sb.toString();
        }
        if (str2.length() <= 0) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" - ");
        sb2.append(str2);
        String string = sb2.toString();
        int i4 = ColorUtils + 121;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r7.length() <= 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0048, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append(r6);
        r1.append(com.dynatrace.android.agent.Global.UNDERSCORE);
        r1.append(r7);
        r6 = r1.toString();
        r7 = br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion + 121;
        br.com.xpinc.stock.commons.extensions.StringExtensionsKt.ColorUtils = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0063, code lost:
    
        if ((r7 % 2) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0065, code lost:
    
        r2 = 4 % 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0067, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r0.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001f, code lost:
    
        if (kotlin.text.StringsKt.endsWith$default(r6, com.dynatrace.android.agent.Global.UNDERSCORE, true, 4, (java.lang.Object) null) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002d, code lost:
    
        if (kotlin.text.StringsKt.endsWith$default(r6, com.dynatrace.android.agent.Global.UNDERSCORE, false, 2, (java.lang.Object) null) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002f, code lost:
    
        r0 = new java.lang.StringBuilder();
        r0.append(r6);
        r0.append(r7);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String IsEnabledMessage(java.lang.String r6, java.lang.String r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion
            int r1 = r1 + 109
            int r2 = r1 % 128
            br.com.xpinc.stock.commons.extensions.StringExtensionsKt.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 4
            r3 = 0
            java.lang.String r4 = "_"
            java.lang.String r5 = ""
            if (r1 == 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            r1 = 1
            boolean r1 = kotlin.text.StringsKt.endsWith$default(r6, r4, r1, r2, r3)
            if (r1 == 0) goto L3f
            goto L2f
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r5)
            r1 = 0
            boolean r1 = kotlin.text.StringsKt.endsWith$default(r6, r4, r1, r0, r3)
            if (r1 == 0) goto L3f
        L2f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r6)
            r0.append(r7)
            java.lang.String r6 = r0.toString()
            goto L67
        L3f:
            r1 = r7
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L67
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            r1.append(r4)
            r1.append(r7)
            java.lang.String r6 = r1.toString()
            int r7 = br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessageCompanion
            int r7 = r7 + 121
            int r1 = r7 % 128
            br.com.xpinc.stock.commons.extensions.StringExtensionsKt.ColorUtils = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L67
            int r2 = r2 % 5
        L67:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.extensions.StringExtensionsKt.IsEnabledMessage(java.lang.String, java.lang.String):java.lang.String");
    }

    public static final String FlutterError(String str, Locale locale) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(locale, "");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "");
        String strJoinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) lowerCase, new String[]{" "}, false, 0, 6, (Object) null), " ", null, null, 0, null, new Function1() { // from class: br.com.xpinc.stock.commons.extensions.StringExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                ColorUtils = i3 % 128;
                String str2 = (String) obj;
                if (i3 % 2 == 0) {
                    StringExtensionsKt.ColorUtils(str2);
                    throw null;
                }
                CharSequence charSequenceColorUtils = StringExtensionsKt.ColorUtils(str2);
                int i4 = ColorUtilsCompanion + 11;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 89 / 0;
                }
                return charSequenceColorUtils;
            }
        }, 30, null);
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return strJoinToString$default;
    }

    private static final CharSequence IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        String strCapitalize = StringsKt.capitalize(str);
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strCapitalize;
        }
        throw null;
    }

    public static /* synthetic */ CharSequence ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CharSequence charSequenceIsEnabledMessage = IsEnabledMessage(str);
        int i4 = ColorUtils + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return charSequenceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
