package br.com.xpinc.mobile.soma.base;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u001a%\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\"\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u0007\u001a\u0004\u0018\u00010\u0000*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "", "Lbr/com/xpinc/mobile/soma/base/Style;", "p0", "Landroid/text/SpannableStringBuilder;", "IsEnabledMessage", "(Ljava/lang/String;[Lbr/com/xpinc/mobile/soma/base/Style;)Landroid/text/SpannableStringBuilder;", "ColorUtils", "(Ljava/lang/String;Lbr/com/xpinc/mobile/soma/base/Style;)Ljava/lang/String;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Ljava/lang/String;", "p1", "FlutterError", "(Lbr/com/xpinc/mobile/soma/base/Style;Landroid/text/SpannableStringBuilder;)Landroid/text/SpannableStringBuilder;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StyleTextExtensionKt {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public static final SpannableStringBuilder IsEnabledMessage(String str, Style... styleArr) {
        Style[] styleArrValues;
        Object styleSpan;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(styleArr, "");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int i2 = 0;
        if (!(styleArr.length == 0)) {
            styleArrValues = styleArr;
        } else {
            int i3 = ColorUtilsCompanion + 85;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            styleArrValues = Style.values();
        }
        int length = styleArrValues.length;
        int i5 = ColorUtilsCompanion + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        int i7 = 0;
        while (i7 < length) {
            Style style = styleArrValues[i7];
            ArrayList arrayList = new ArrayList();
            int length2 = style.IsEnabledMessage().length();
            Regex regex = new Regex(style.ColorUtilsCompanion());
            String string = spannableStringBuilder.toString();
            Intrinsics.checkNotNullExpressionValue(string, "");
            Object obj = null;
            int i8 = ColorUtilsCompanion + 113;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 3;
            }
            for (MatchResult matchResult : Regex.findAll$default(regex, string, i2, 2, null)) {
                String strColorUtils = ColorUtils(matchResult.getValue(), style);
                if (strColorUtils != null) {
                    String strIsEnabledMessage = style.IsEnabledMessage();
                    Object[] objArr = new Object[1];
                    objArr[i2] = strColorUtils;
                    String str2 = String.format(strIsEnabledMessage, Arrays.copyOf(objArr, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "");
                    length2 = str2.length();
                    styleSpan = new ForegroundColorSpan(Color.parseColor(strColorUtils));
                } else {
                    styleSpan = new StyleSpan(style.IsEnabledMessageCompanion());
                }
                spannableStringBuilder.setSpan(styleSpan, matchResult.getRange().getFirst(), matchResult.getRange().getLast() + 1, 18);
                arrayList.add(styleSpan);
                i2 = 0;
            }
            for (Object obj2 : arrayList) {
                spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(obj2), spannableStringBuilder.getSpanStart(obj2) + length2, (CharSequence) "");
                spannableStringBuilder.replace(spannableStringBuilder.getSpanEnd(obj2) - length2, spannableStringBuilder.getSpanEnd(obj2), (CharSequence) "");
            }
            if (arrayList.isEmpty()) {
                int i10 = ColorUtilsCompanion + 121;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                FlutterError(style, spannableStringBuilder);
                if (i11 != 0) {
                    obj.hashCode();
                    throw null;
                }
            }
            i7++;
            i2 = 0;
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.lang.String ColorUtils(java.lang.String r3, br.com.xpinc.mobile.soma.base.Style r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtilsCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xpinc.mobile.soma.base.Style r1 = br.com.xpinc.mobile.soma.base.Style.IsEnabledMessage
            r2 = 39
            int r2 = r2 / 0
            if (r4 != r1) goto L29
            goto L1b
        L17:
            br.com.xpinc.mobile.soma.base.Style r1 = br.com.xpinc.mobile.soma.base.Style.IsEnabledMessage
            if (r4 != r1) goto L29
        L1b:
            int r4 = br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtilsCompanion
            int r4 = r4 + 37
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtils = r1
            int r4 = r4 % r0
            java.lang.String r3 = IsEnabledMessageCompanion(r3)
            goto L2a
        L29:
            r3 = 0
        L2a:
            int r4 = br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtilsCompanion
            int r4 = r4 + 37
            int r1 = r4 % 128
            br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtils = r1
            int r4 = r4 % r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.soma.base.StyleTextExtensionKt.ColorUtils(java.lang.String, br.com.xpinc.mobile.soma.base.Style):java.lang.String");
    }

    private static final String IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        MatchResult matchResultFind$default = Regex.find$default(new Regex("#([\\w]{6})"), str, 0, 2, null);
        if (matchResultFind$default == null) {
            return null;
        }
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String value = matchResultFind$default.getValue();
        if (value == null || !(!StringsKt.isBlank(value))) {
            return null;
        }
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 27;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
        int i6 = i4 + 117;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return value;
    }

    private static final SpannableStringBuilder FlutterError(Style style, SpannableStringBuilder spannableStringBuilder) {
        int i = 2 % 2;
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(StringsKt.replace$default(string, style.IsEnabledMessage(), "", false, 4, (Object) null));
        int i2 = ColorUtilsCompanion + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return spannableStringBuilder2;
    }
}
