package androidx.compose.ui.text;

import androidx.compose.ui.text.PlatformParagraphStyle;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextIndentKt;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0005\u0010\b\u001af\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/ParagraphStyle;", "p0", "p1", "", "p2", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/ParagraphStyle;F)Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/text/style/TextAlign;", "Landroidx/compose/ui/text/style/TextDirection;", "Landroidx/compose/ui/unit/TextUnit;", "Landroidx/compose/ui/text/style/TextIndent;", "p3", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "p4", "Landroidx/compose/ui/text/style/LineHeightStyle;", "p5", "Landroidx/compose/ui/text/style/LineBreak;", "p6", "Landroidx/compose/ui/text/style/Hyphens;", "p7", "Landroidx/compose/ui/text/style/TextMotion;", "p8", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/ParagraphStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;)Landroidx/compose/ui/text/ParagraphStyle;", "IsEnabledMessage", "J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ParagraphStyleKt {
    private static final long IsEnabledMessage;

    static {
        TextUnit.Companion companion = TextUnit.INSTANCE;
        IsEnabledMessage = TextUnit.Companion.FlutterError();
    }

    public static final ParagraphStyle ColorUtilsCompanion(ParagraphStyle paragraphStyle, ParagraphStyle paragraphStyle2, float f) {
        PlatformParagraphStyle platformParagraphStyleColorUtils;
        int i = ((TextAlign) SpanStyleKt.ColorUtilsCompanion(TextAlign.IsEnabledMessageCompanion(paragraphStyle.getToggleMessageCompanion()), TextAlign.IsEnabledMessageCompanion(paragraphStyle2.getToggleMessageCompanion()), f)).IsEnabledMessage;
        int i2 = ((TextDirection) SpanStyleKt.ColorUtilsCompanion(TextDirection.ColorUtils(paragraphStyle.getWakelockPlusApiCompanion()), TextDirection.ColorUtils(paragraphStyle2.getWakelockPlusApiCompanion()), f)).FlutterError;
        long jIsEnabledMessage = SpanStyleKt.IsEnabledMessage(paragraphStyle.getColorUtilsCompanion(), paragraphStyle2.getColorUtilsCompanion(), f);
        TextIndent messages_gKt = paragraphStyle.getMessages_gKt();
        if (messages_gKt == null) {
            TextIndent.Companion companion = TextIndent.INSTANCE;
            messages_gKt = TextIndent.Companion.IsEnabledMessageCompanion();
        }
        TextIndent messages_gKt2 = paragraphStyle2.getMessages_gKt();
        if (messages_gKt2 == null) {
            TextIndent.Companion companion2 = TextIndent.INSTANCE;
            messages_gKt2 = TextIndent.Companion.IsEnabledMessageCompanion();
        }
        TextIndent textIndentColorUtils = TextIndentKt.ColorUtils(messages_gKt, messages_gKt2, f);
        PlatformParagraphStyle isEnabledMessageCompanion = paragraphStyle.getIsEnabledMessageCompanion();
        PlatformParagraphStyle isEnabledMessageCompanion2 = paragraphStyle2.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null && isEnabledMessageCompanion2 == null) {
            platformParagraphStyleColorUtils = null;
        } else {
            if (isEnabledMessageCompanion == null) {
                PlatformParagraphStyle.Companion companion3 = PlatformParagraphStyle.INSTANCE;
                isEnabledMessageCompanion = PlatformParagraphStyle.Companion.FlutterError();
            }
            if (isEnabledMessageCompanion2 == null) {
                PlatformParagraphStyle.Companion companion4 = PlatformParagraphStyle.INSTANCE;
                isEnabledMessageCompanion2 = PlatformParagraphStyle.Companion.FlutterError();
            }
            platformParagraphStyleColorUtils = AndroidTextStyle_androidKt.ColorUtils(isEnabledMessageCompanion, isEnabledMessageCompanion2, f);
        }
        return new ParagraphStyle(i, i2, jIsEnabledMessage, textIndentColorUtils, platformParagraphStyleColorUtils, (LineHeightStyle) SpanStyleKt.ColorUtilsCompanion(paragraphStyle.getIsEnabledMessage(), paragraphStyle2.getIsEnabledMessage(), f), ((LineBreak) SpanStyleKt.ColorUtilsCompanion(LineBreak.ColorUtils(paragraphStyle.getFlutterError()), LineBreak.ColorUtils(paragraphStyle2.getFlutterError()), f)).IsEnabledMessageCompanion, ((Hyphens) SpanStyleKt.ColorUtilsCompanion(Hyphens.ColorUtilsCompanion(paragraphStyle.getColorUtils()), Hyphens.ColorUtilsCompanion(paragraphStyle2.getColorUtils()), f)).ColorUtilsCompanion, (TextMotion) SpanStyleKt.ColorUtilsCompanion(paragraphStyle.getWakelockPlusApi(), paragraphStyle2.getWakelockPlusApi(), f), null);
    }

    public static final ParagraphStyle ColorUtilsCompanion(ParagraphStyle paragraphStyle, LayoutDirection layoutDirection) {
        int toggleMessageCompanion;
        int flutterError;
        int colorUtils;
        int toggleMessageCompanion2 = paragraphStyle.getToggleMessageCompanion();
        TextAlign.Companion companion = TextAlign.INSTANCE;
        if (TextAlign.FlutterError(toggleMessageCompanion2, TextAlign.Companion.ToggleMessageCompanion())) {
            TextAlign.Companion companion2 = TextAlign.INSTANCE;
            toggleMessageCompanion = TextAlign.Companion.WakelockPlusApiCompanion();
        } else {
            toggleMessageCompanion = paragraphStyle.getToggleMessageCompanion();
        }
        int i = toggleMessageCompanion;
        int iIsEnabledMessage = TextStyleKt.IsEnabledMessage(layoutDirection, paragraphStyle.getWakelockPlusApiCompanion());
        long colorUtilsCompanion = TextUnitKt.ColorUtils(paragraphStyle.getColorUtilsCompanion()) ? IsEnabledMessage : paragraphStyle.getColorUtilsCompanion();
        TextIndent messages_gKt = paragraphStyle.getMessages_gKt();
        if (messages_gKt == null) {
            TextIndent.Companion companion3 = TextIndent.INSTANCE;
            messages_gKt = TextIndent.Companion.IsEnabledMessageCompanion();
        }
        TextIndent textIndent = messages_gKt;
        PlatformParagraphStyle isEnabledMessageCompanion = paragraphStyle.getIsEnabledMessageCompanion();
        LineHeightStyle isEnabledMessage = paragraphStyle.getIsEnabledMessage();
        int flutterError2 = paragraphStyle.getFlutterError();
        LineBreak.Companion companion4 = LineBreak.INSTANCE;
        if (LineBreak.FlutterError(flutterError2, LineBreak.Companion.IsEnabledMessageCompanion())) {
            LineBreak.Companion companion5 = LineBreak.INSTANCE;
            flutterError = LineBreak.Companion.IsEnabledMessage();
        } else {
            flutterError = paragraphStyle.getFlutterError();
        }
        int i2 = flutterError;
        int colorUtils2 = paragraphStyle.getColorUtils();
        Hyphens.Companion companion6 = Hyphens.INSTANCE;
        if (Hyphens.FlutterError(colorUtils2, Hyphens.Companion.ColorUtils())) {
            Hyphens.Companion companion7 = Hyphens.INSTANCE;
            colorUtils = Hyphens.Companion.IsEnabledMessage();
        } else {
            colorUtils = paragraphStyle.getColorUtils();
        }
        int i3 = colorUtils;
        TextMotion wakelockPlusApi = paragraphStyle.getWakelockPlusApi();
        if (wakelockPlusApi == null) {
            TextMotion.Companion companion8 = TextMotion.INSTANCE;
            wakelockPlusApi = TextMotion.Companion.IsEnabledMessageCompanion();
        }
        return new ParagraphStyle(i, iIsEnabledMessage, colorUtilsCompanion, textIndent, isEnabledMessageCompanion, isEnabledMessage, i2, i3, wakelockPlusApi, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.text.ParagraphStyle IsEnabledMessageCompanion(androidx.compose.ui.text.ParagraphStyle r22, int r23, int r24, long r25, androidx.compose.ui.text.style.TextIndent r27, androidx.compose.ui.text.PlatformParagraphStyle r28, androidx.compose.ui.text.style.LineHeightStyle r29, int r30, int r31, androidx.compose.ui.text.style.TextMotion r32) {
        /*
            Method dump skipped, instruction units count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.ParagraphStyleKt.IsEnabledMessageCompanion(androidx.compose.ui.text.ParagraphStyle, int, int, long, androidx.compose.ui.text.style.TextIndent, androidx.compose.ui.text.PlatformParagraphStyle, androidx.compose.ui.text.style.LineHeightStyle, int, int, androidx.compose.ui.text.style.TextMotion):androidx.compose.ui.text.ParagraphStyle");
    }
}
