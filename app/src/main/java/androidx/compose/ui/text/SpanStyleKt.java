package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.ShadowKt;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.FontWeightKt;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.BaselineShiftKt;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDrawStyleKt;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextGeometricTransformKt;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\u0001\u001a\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\r\u001aÀ\u0001\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u000e2\b\u0010\u0002\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\"\u001a\u00020\u000e2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'2\b\u0010*\u001a\u0004\u0018\u00010)H\u0000ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010+\"\u0014\u0010\u0005\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010,\"\u0014\u0010\u000b\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,\"\u0014\u0010-\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010,\"\u0014\u0010.\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/SpanStyle;", "p0", "p1", "", "p2", "ColorUtils", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;F)Landroidx/compose/ui/text/SpanStyle;", "T", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;", "Landroidx/compose/ui/unit/TextUnit;", "IsEnabledMessage", "(JJF)J", "(Landroidx/compose/ui/text/SpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/ui/graphics/Brush;", "p3", "Landroidx/compose/ui/text/font/FontWeight;", "p4", "Landroidx/compose/ui/text/font/FontStyle;", "p5", "Landroidx/compose/ui/text/font/FontSynthesis;", "p6", "Landroidx/compose/ui/text/font/FontFamily;", "p7", "", "p8", "p9", "Landroidx/compose/ui/text/style/BaselineShift;", "p10", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "p11", "Landroidx/compose/ui/text/intl/LocaleList;", "p12", "p13", "Landroidx/compose/ui/text/style/TextDecoration;", "p14", "Landroidx/compose/ui/graphics/Shadow;", "p15", "Landroidx/compose/ui/text/PlatformSpanStyle;", "p16", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p17", "(Landroidx/compose/ui/text/SpanStyle;JLandroidx/compose/ui/graphics/Brush;FJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;)Landroidx/compose/ui/text/SpanStyle;", "J", "IsEnabledMessageCompanion", "FlutterError"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SpanStyleKt {
    private static final long ColorUtils;
    private static final long ColorUtilsCompanion;
    private static final long IsEnabledMessage = TextUnitKt.ColorUtilsCompanion(14);
    private static final long FlutterError = TextUnitKt.ColorUtilsCompanion(0);

    public static final <T> T ColorUtilsCompanion(T t, T t2, float f) {
        return ((double) f) >= 0.5d ? t2 : t;
    }

    static {
        Color.Companion companion = Color.INSTANCE;
        ColorUtilsCompanion = Color.Companion.IsEnabledMessage();
        Color.Companion companion2 = Color.INSTANCE;
        ColorUtils = Color.Companion.IsEnabledMessageCompanion();
    }

    public static final long IsEnabledMessage(long j, long j2, float f) {
        if (TextUnitKt.ColorUtils(j) || TextUnitKt.ColorUtils(j2)) {
            TextUnit textUnitIsEnabledMessageCompanion = TextUnit.IsEnabledMessageCompanion(j);
            TextUnit textUnitIsEnabledMessageCompanion2 = TextUnit.IsEnabledMessageCompanion(j2);
            if (f >= 0.5d) {
                textUnitIsEnabledMessageCompanion = textUnitIsEnabledMessageCompanion2;
            }
            return textUnitIsEnabledMessageCompanion.FlutterError;
        }
        return TextUnitKt.ColorUtilsCompanion(j, j2, f);
    }

    public static final SpanStyle ColorUtils(SpanStyle spanStyle, SpanStyle spanStyle2, float f) {
        float fFlutterError;
        float fFlutterError2;
        PlatformSpanStyle platformSpanStyleIsEnabledMessageCompanion;
        TextForegroundStyle textForegroundStyleIsEnabledMessage = TextDrawStyleKt.IsEnabledMessage(spanStyle.getWakelockPlusApiCodec(), spanStyle2.getWakelockPlusApiCodec(), f);
        double d = f;
        FontFamily isEnabledMessage = d >= 0.5d ? spanStyle2.getIsEnabledMessage() : spanStyle.getIsEnabledMessage();
        long jIsEnabledMessage = IsEnabledMessage(spanStyle.getWakelockPlusApi(), spanStyle2.getWakelockPlusApi(), f);
        FontWeight toggleMessageCompanion = spanStyle.getToggleMessageCompanion();
        if (toggleMessageCompanion == null) {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            toggleMessageCompanion = FontWeight.Companion.IsEnabledMessageCompanion();
        }
        FontWeight toggleMessageCompanion2 = spanStyle2.getToggleMessageCompanion();
        if (toggleMessageCompanion2 == null) {
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            toggleMessageCompanion2 = FontWeight.Companion.IsEnabledMessageCompanion();
        }
        FontWeight fontWeightFlutterError = FontWeightKt.FlutterError(toggleMessageCompanion, toggleMessageCompanion2, f);
        FontStyle wakelockPlusApiCompanion = d >= 0.5d ? spanStyle2.getWakelockPlusApiCompanion() : spanStyle.getWakelockPlusApiCompanion();
        FontSynthesis toggleMessage = d >= 0.5d ? spanStyle2.getToggleMessage() : spanStyle.getToggleMessage();
        String flutterError = d >= 0.5d ? spanStyle2.getFlutterError() : spanStyle.getFlutterError();
        long jIsEnabledMessage2 = IsEnabledMessage(spanStyle.getMessages_gKt(), spanStyle2.getMessages_gKt(), f);
        BaselineShift colorUtils = spanStyle.getColorUtils();
        if (colorUtils == null) {
            fFlutterError = BaselineShift.FlutterError(0.0f);
        } else {
            fFlutterError = colorUtils.IsEnabledMessageCompanion;
        }
        BaselineShift colorUtils2 = spanStyle2.getColorUtils();
        if (colorUtils2 == null) {
            fFlutterError2 = BaselineShift.FlutterError(0.0f);
        } else {
            fFlutterError2 = colorUtils2.IsEnabledMessageCompanion;
        }
        float fColorUtils = BaselineShiftKt.ColorUtils(fFlutterError, fFlutterError2, f);
        TextGeometricTransform _boundary = spanStyle.get_BOUNDARY();
        if (_boundary == null) {
            TextGeometricTransform.Companion companion3 = TextGeometricTransform.INSTANCE;
            _boundary = TextGeometricTransform.Companion.ColorUtilsCompanion();
        }
        TextGeometricTransform _boundary2 = spanStyle2.get_BOUNDARY();
        if (_boundary2 == null) {
            TextGeometricTransform.Companion companion4 = TextGeometricTransform.INSTANCE;
            _boundary2 = TextGeometricTransform.Companion.ColorUtilsCompanion();
        }
        TextGeometricTransform textGeometricTransformFlutterError = TextGeometricTransformKt.FlutterError(_boundary, _boundary2, f);
        LocaleList wakelockPlusApiCompanionExternalSyntheticLambda0 = d >= 0.5d ? spanStyle2.getWakelockPlusApiCompanionExternalSyntheticLambda0() : spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        long jColorUtils = ColorKt.ColorUtils(spanStyle.getIsEnabledMessageCompanion(), spanStyle2.getIsEnabledMessageCompanion(), f);
        TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = d >= 0.5d ? spanStyle2.getWakelockPlusApiCompanionExternalSyntheticLambda1() : spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        Shadow wakelockPlusApiCompanioncodec2 = spanStyle.getWakelockPlusApiCompanioncodec2();
        if (wakelockPlusApiCompanioncodec2 == null) {
            wakelockPlusApiCompanioncodec2 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow wakelockPlusApiCompanioncodec22 = spanStyle2.getWakelockPlusApiCompanioncodec2();
        if (wakelockPlusApiCompanioncodec22 == null) {
            wakelockPlusApiCompanioncodec22 = new Shadow(0L, 0L, 0.0f, 7, null);
        }
        Shadow shadowColorUtilsCompanion = ShadowKt.ColorUtilsCompanion(wakelockPlusApiCompanioncodec2, wakelockPlusApiCompanioncodec22, f);
        PlatformSpanStyle artificialStackFrames = spanStyle.getArtificialStackFrames();
        PlatformSpanStyle artificialStackFrames2 = spanStyle2.getArtificialStackFrames();
        if (artificialStackFrames == null && artificialStackFrames2 == null) {
            platformSpanStyleIsEnabledMessageCompanion = null;
        } else {
            if (artificialStackFrames == null) {
                PlatformSpanStyle.Companion companion5 = PlatformSpanStyle.INSTANCE;
                artificialStackFrames = PlatformSpanStyle.Companion.ColorUtilsCompanion();
            }
            if (artificialStackFrames2 == null) {
                PlatformSpanStyle.Companion companion6 = PlatformSpanStyle.INSTANCE;
                PlatformSpanStyle.Companion.ColorUtilsCompanion();
            }
            platformSpanStyleIsEnabledMessageCompanion = AndroidTextStyle_androidKt.IsEnabledMessageCompanion(artificialStackFrames);
        }
        return new SpanStyle(textForegroundStyleIsEnabledMessage, jIsEnabledMessage, fontWeightFlutterError, wakelockPlusApiCompanion, toggleMessage, isEnabledMessage, flutterError, jIsEnabledMessage2, BaselineShift.IsEnabledMessageCompanion(fColorUtils), textGeometricTransformFlutterError, wakelockPlusApiCompanionExternalSyntheticLambda0, jColorUtils, wakelockPlusApiCompanionExternalSyntheticLambda1, shadowColorUtilsCompanion, platformSpanStyleIsEnabledMessageCompanion, d >= 0.5d ? spanStyle2.getColorUtilsCompanion() : spanStyle.getColorUtilsCompanion(), (DefaultConstructorMarker) null);
    }

    public static final SpanStyle ColorUtils(SpanStyle spanStyle) {
        int iColorUtilsCompanion;
        int iFlutterError;
        float fIsEnabledMessage;
        TextForegroundStyle textForegroundStyleColorUtilsCompanion = spanStyle.getWakelockPlusApiCodec().ColorUtilsCompanion(new Function0<TextForegroundStyle>() { // from class: androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final TextForegroundStyle invoke() {
                TextForegroundStyle.Companion companion = TextForegroundStyle.ColorUtilsCompanion;
                return TextForegroundStyle.Companion.IsEnabledMessage(SpanStyleKt.ColorUtils);
            }
        });
        long wakelockPlusApi = TextUnitKt.ColorUtils(spanStyle.getWakelockPlusApi()) ? IsEnabledMessage : spanStyle.getWakelockPlusApi();
        FontWeight toggleMessageCompanion = spanStyle.getToggleMessageCompanion();
        if (toggleMessageCompanion == null) {
            FontWeight.Companion companion = FontWeight.INSTANCE;
            toggleMessageCompanion = FontWeight.Companion.IsEnabledMessageCompanion();
        }
        FontWeight fontWeight = toggleMessageCompanion;
        FontStyle wakelockPlusApiCompanion = spanStyle.getWakelockPlusApiCompanion();
        if (wakelockPlusApiCompanion == null) {
            FontStyle.Companion companion2 = FontStyle.INSTANCE;
            iColorUtilsCompanion = FontStyle.Companion.ColorUtilsCompanion();
        } else {
            iColorUtilsCompanion = wakelockPlusApiCompanion.ColorUtils;
        }
        FontStyle fontStyleColorUtils = FontStyle.ColorUtils(iColorUtilsCompanion);
        FontSynthesis toggleMessage = spanStyle.getToggleMessage();
        if (toggleMessage == null) {
            FontSynthesis.Companion companion3 = FontSynthesis.INSTANCE;
            iFlutterError = FontSynthesis.Companion.FlutterError();
        } else {
            iFlutterError = toggleMessage.ColorUtils;
        }
        FontSynthesis fontSynthesisColorUtils = FontSynthesis.ColorUtils(iFlutterError);
        SystemFontFamily isEnabledMessage = spanStyle.getIsEnabledMessage();
        if (isEnabledMessage == null) {
            FontFamily.Companion companion4 = FontFamily.INSTANCE;
            isEnabledMessage = FontFamily.Companion.FlutterError();
        }
        FontFamily fontFamily = isEnabledMessage;
        String flutterError = spanStyle.getFlutterError();
        if (flutterError == null) {
            flutterError = "";
        }
        String str = flutterError;
        long messages_gKt = TextUnitKt.ColorUtils(spanStyle.getMessages_gKt()) ? FlutterError : spanStyle.getMessages_gKt();
        BaselineShift colorUtils = spanStyle.getColorUtils();
        if (colorUtils == null) {
            BaselineShift.Companion companion5 = BaselineShift.INSTANCE;
            fIsEnabledMessage = BaselineShift.Companion.IsEnabledMessage();
        } else {
            fIsEnabledMessage = colorUtils.IsEnabledMessageCompanion;
        }
        BaselineShift baselineShiftIsEnabledMessageCompanion = BaselineShift.IsEnabledMessageCompanion(fIsEnabledMessage);
        TextGeometricTransform _boundary = spanStyle.get_BOUNDARY();
        if (_boundary == null) {
            TextGeometricTransform.Companion companion6 = TextGeometricTransform.INSTANCE;
            _boundary = TextGeometricTransform.Companion.ColorUtilsCompanion();
        }
        TextGeometricTransform textGeometricTransform = _boundary;
        LocaleList wakelockPlusApiCompanionExternalSyntheticLambda0 = spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        if (wakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
            LocaleList.Companion companion7 = LocaleList.INSTANCE;
            wakelockPlusApiCompanionExternalSyntheticLambda0 = LocaleList.Companion.ColorUtilsCompanion();
        }
        LocaleList localeList = wakelockPlusApiCompanionExternalSyntheticLambda0;
        long isEnabledMessageCompanion = spanStyle.getIsEnabledMessageCompanion();
        Color.Companion companion8 = Color.INSTANCE;
        if (isEnabledMessageCompanion == Color.Companion.FlutterError()) {
            isEnabledMessageCompanion = ColorUtilsCompanion;
        }
        long j = isEnabledMessageCompanion;
        TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        if (wakelockPlusApiCompanionExternalSyntheticLambda1 == null) {
            TextDecoration.Companion companion9 = TextDecoration.INSTANCE;
            wakelockPlusApiCompanionExternalSyntheticLambda1 = TextDecoration.Companion.ColorUtils();
        }
        TextDecoration textDecoration = wakelockPlusApiCompanionExternalSyntheticLambda1;
        Shadow wakelockPlusApiCompanioncodec2 = spanStyle.getWakelockPlusApiCompanioncodec2();
        if (wakelockPlusApiCompanioncodec2 == null) {
            Shadow.Companion companion10 = Shadow.INSTANCE;
            wakelockPlusApiCompanioncodec2 = Shadow.Companion.IsEnabledMessage();
        }
        Shadow shadow = wakelockPlusApiCompanioncodec2;
        PlatformSpanStyle artificialStackFrames = spanStyle.getArtificialStackFrames();
        Fill colorUtilsCompanion = spanStyle.getColorUtilsCompanion();
        if (colorUtilsCompanion == null) {
            colorUtilsCompanion = Fill.INSTANCE;
        }
        return new SpanStyle(textForegroundStyleColorUtilsCompanion, wakelockPlusApi, fontWeight, fontStyleColorUtils, fontSynthesisColorUtils, fontFamily, str, messages_gKt, baselineShiftIsEnabledMessageCompanion, textGeometricTransform, localeList, j, textDecoration, shadow, artificialStackFrames, colorUtilsCompanion, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.text.SpanStyle IsEnabledMessage(androidx.compose.ui.text.SpanStyle r22, long r23, androidx.compose.ui.graphics.Brush r25, float r26, long r27, androidx.compose.ui.text.font.FontWeight r29, androidx.compose.ui.text.font.FontStyle r30, androidx.compose.ui.text.font.FontSynthesis r31, androidx.compose.ui.text.font.FontFamily r32, java.lang.String r33, long r34, androidx.compose.ui.text.style.BaselineShift r36, androidx.compose.ui.text.style.TextGeometricTransform r37, androidx.compose.ui.text.intl.LocaleList r38, long r39, androidx.compose.ui.text.style.TextDecoration r41, androidx.compose.ui.graphics.Shadow r42, androidx.compose.ui.text.PlatformSpanStyle r43, androidx.compose.ui.graphics.drawscope.DrawStyle r44) {
        /*
            Method dump skipped, instruction units count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.SpanStyleKt.IsEnabledMessage(androidx.compose.ui.text.SpanStyle, long, androidx.compose.ui.graphics.Brush, float, long, androidx.compose.ui.text.font.FontWeight, androidx.compose.ui.text.font.FontStyle, androidx.compose.ui.text.font.FontSynthesis, androidx.compose.ui.text.font.FontFamily, java.lang.String, long, androidx.compose.ui.text.style.BaselineShift, androidx.compose.ui.text.style.TextGeometricTransform, androidx.compose.ui.text.intl.LocaleList, long, androidx.compose.ui.text.style.TextDecoration, androidx.compose.ui.graphics.Shadow, androidx.compose.ui.text.PlatformSpanStyle, androidx.compose.ui.graphics.drawscope.DrawStyle):androidx.compose.ui.text.SpanStyle");
    }
}
