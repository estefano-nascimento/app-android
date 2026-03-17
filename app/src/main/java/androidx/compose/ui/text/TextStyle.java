package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.flexbox.FlexItem;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 J2\u00020\u0001:\u0001JB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0097\u0002\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\b\u0012\b\b\u0002\u0010\u0005\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\t\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010#\u001a\u00020\"\u0012\b\b\u0002\u0010%\u001a\u00020$\u0012\b\b\u0002\u0010&\u001a\u00020\t\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\b\b\u0002\u0010.\u001a\u00020-\u0012\b\b\u0002\u00100\u001a\u00020/\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b\u0006\u00103B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010)¢\u0006\u0004\b\u0006\u00104J\u001a\u00106\u001a\u0002052\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u0002052\u0006\u0010\u0003\u001a\u00020\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020\u0012H\u0016¢\u0006\u0004\b?\u0010@R\u001a\u0010E\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001c\u0010C\u001a\u0004\u0018\u00010)8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b8\u0010F\u001a\u0004\bA\u0010GR\u001a\u0010=\u001a\u00020\u00028\u0001X\u0081\u0004¢\u0006\f\n\u0004\b=\u0010H\u001a\u0004\b=\u0010I"}, d2 = {"Landroidx/compose/ui/text/TextStyle;", "", "Landroidx/compose/ui/text/SpanStyle;", "p0", "Landroidx/compose/ui/text/ParagraphStyle;", "p1", "<init>", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/ParagraphStyle;)V", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/ui/unit/TextUnit;", "Landroidx/compose/ui/text/font/FontWeight;", "p2", "Landroidx/compose/ui/text/font/FontStyle;", "p3", "Landroidx/compose/ui/text/font/FontSynthesis;", "p4", "Landroidx/compose/ui/text/font/FontFamily;", "p5", "", "p6", "p7", "Landroidx/compose/ui/text/style/BaselineShift;", "p8", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "p9", "Landroidx/compose/ui/text/intl/LocaleList;", "p10", "p11", "Landroidx/compose/ui/text/style/TextDecoration;", "p12", "Landroidx/compose/ui/graphics/Shadow;", "p13", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p14", "Landroidx/compose/ui/text/style/TextAlign;", "p15", "Landroidx/compose/ui/text/style/TextDirection;", "p16", "p17", "Landroidx/compose/ui/text/style/TextIndent;", "p18", "Landroidx/compose/ui/text/PlatformTextStyle;", "p19", "Landroidx/compose/ui/text/style/LineHeightStyle;", "p20", "Landroidx/compose/ui/text/style/LineBreak;", "p21", "Landroidx/compose/ui/text/style/Hyphens;", "p22", "Landroidx/compose/ui/text/style/TextMotion;", "p23", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/graphics/drawscope/DrawStyle;IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformTextStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/ParagraphStyle;Landroidx/compose/ui/text/PlatformTextStyle;)V", "", "equals", "(Ljava/lang/Object;)Z", "FlutterError", "(Landroidx/compose/ui/text/TextStyle;)Z", "", "hashCode", "()I", "ColorUtils", "(Landroidx/compose/ui/text/TextStyle;)Landroidx/compose/ui/text/TextStyle;", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/ui/text/ParagraphStyle;", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/text/ParagraphStyle;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/PlatformTextStyle;", "()Landroidx/compose/ui/text/PlatformTextStyle;", "Landroidx/compose/ui/text/SpanStyle;", "()Landroidx/compose/ui/text/SpanStyle;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextStyle {
    public final SpanStyle ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final PlatformTextStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final ParagraphStyle ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final TextStyle ColorUtilsCompanion = new TextStyle(0, 0, null, null, null, null, null, 0, null, null, null, 0, null, null, null, 0, 0, 0, null, null, null, 0, 0, null, FlexItem.MAX_SIZE, null);

    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle, PlatformTextStyle platformTextStyle) {
        this.ColorUtils = spanStyle;
        this.ColorUtilsCompanion = paragraphStyle;
        this.IsEnabledMessageCompanion = platformTextStyle;
    }

    public TextStyle(SpanStyle spanStyle, ParagraphStyle paragraphStyle) {
        this(spanStyle, paragraphStyle, TextStyleKt.ColorUtils(spanStyle.getArtificialStackFrames(), paragraphStyle.getIsEnabledMessageCompanion()));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TextStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DrawStyle drawStyle, int i, int i2, long j5, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        long jFlutterError;
        long jFlutterError2;
        long jFlutterError3;
        long jFlutterError4;
        int iToggleMessageCompanion;
        int iToggleMessageCompanion2;
        long jFlutterError5;
        int iIsEnabledMessageCompanion;
        int iColorUtils;
        if ((i5 & 1) != 0) {
            Color.Companion companion = Color.INSTANCE;
            jFlutterError = Color.Companion.FlutterError();
        } else {
            jFlutterError = j;
        }
        if ((i5 & 2) != 0) {
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            jFlutterError2 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError2 = j2;
        }
        FontWeight fontWeight2 = (i5 & 4) != 0 ? null : fontWeight;
        FontStyle fontStyle2 = (i5 & 8) != 0 ? null : fontStyle;
        FontSynthesis fontSynthesis2 = (i5 & 16) != 0 ? null : fontSynthesis;
        FontFamily fontFamily2 = (i5 & 32) != 0 ? null : fontFamily;
        String str2 = (i5 & 64) != 0 ? null : str;
        if ((i5 & 128) != 0) {
            TextUnit.Companion companion3 = TextUnit.INSTANCE;
            jFlutterError3 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError3 = j3;
        }
        BaselineShift baselineShift2 = (i5 & 256) != 0 ? null : baselineShift;
        TextGeometricTransform textGeometricTransform2 = (i5 & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i5 & 1024) != 0 ? null : localeList;
        if ((i5 & 2048) != 0) {
            Color.Companion companion4 = Color.INSTANCE;
            jFlutterError4 = Color.Companion.FlutterError();
        } else {
            jFlutterError4 = j4;
        }
        TextDecoration textDecoration2 = (i5 & 4096) != 0 ? null : textDecoration;
        Shadow shadow2 = (i5 & 8192) != 0 ? null : shadow;
        DrawStyle drawStyle2 = (i5 & 16384) != 0 ? null : drawStyle;
        if ((i5 & 32768) != 0) {
            TextAlign.Companion companion5 = TextAlign.INSTANCE;
            iToggleMessageCompanion = TextAlign.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion = i;
        }
        if ((i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            TextDirection.Companion companion6 = TextDirection.INSTANCE;
            iToggleMessageCompanion2 = TextDirection.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion2 = i2;
        }
        if ((i5 & 131072) != 0) {
            TextUnit.Companion companion7 = TextUnit.INSTANCE;
            jFlutterError5 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError5 = j5;
        }
        TextIndent textIndent2 = (i5 & 262144) != 0 ? null : textIndent;
        PlatformTextStyle platformTextStyle2 = (i5 & 524288) != 0 ? null : platformTextStyle;
        LineHeightStyle lineHeightStyle2 = (i5 & 1048576) != 0 ? null : lineHeightStyle;
        if ((i5 & 2097152) != 0) {
            LineBreak.Companion companion8 = LineBreak.INSTANCE;
            iIsEnabledMessageCompanion = LineBreak.Companion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessageCompanion = i3;
        }
        if ((i5 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0) {
            Hyphens.Companion companion9 = Hyphens.INSTANCE;
            iColorUtils = Hyphens.Companion.ColorUtils();
        } else {
            iColorUtils = i4;
        }
        this(jFlutterError, jFlutterError2, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, jFlutterError3, baselineShift2, textGeometricTransform2, localeList2, jFlutterError4, textDecoration2, shadow2, drawStyle2, iToggleMessageCompanion, iToggleMessageCompanion2, jFlutterError5, textIndent2, platformTextStyle2, lineHeightStyle2, iIsEnabledMessageCompanion, iColorUtils, (i5 & 8388608) != 0 ? null : textMotion, null);
    }

    private TextStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DrawStyle drawStyle, int i, int i2, long j5, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion) {
        this(new SpanStyle(j, j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow, platformTextStyle != null ? platformTextStyle.getColorUtilsCompanion() : null, drawStyle, (DefaultConstructorMarker) null), new ParagraphStyle(i, i2, j5, textIndent, platformTextStyle != null ? platformTextStyle.getIsEnabledMessage() : null, lineHeightStyle, i3, i4, textMotion, null), platformTextStyle);
    }

    public final TextStyle ColorUtils(TextStyle p0) {
        return (p0 == null || Intrinsics.areEqual(p0, ColorUtilsCompanion)) ? this : new TextStyle(this.ColorUtils.IsEnabledMessage(p0.ColorUtils), this.ColorUtilsCompanion.IsEnabledMessageCompanion(p0.ColorUtilsCompanion));
    }

    public static /* synthetic */ TextStyle IsEnabledMessageCompanion(TextStyle textStyle, long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontFamily fontFamily, long j3, long j4, TextDecoration textDecoration, int i, int i2, long j5, int i3, int i4, int i5) {
        long jFlutterError;
        long jFlutterError2;
        long jFlutterError3;
        long jFlutterError4;
        int iToggleMessageCompanion;
        int iToggleMessageCompanion2;
        long jFlutterError5;
        int iIsEnabledMessageCompanion;
        int iColorUtils;
        if ((i5 & 1) != 0) {
            Color.Companion companion = Color.INSTANCE;
            jFlutterError = Color.Companion.FlutterError();
        } else {
            jFlutterError = j;
        }
        if ((i5 & 2) != 0) {
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            jFlutterError2 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError2 = j2;
        }
        FontWeight fontWeight2 = (i5 & 4) != 0 ? null : fontWeight;
        FontStyle fontStyle2 = (i5 & 8) != 0 ? null : fontStyle;
        FontFamily fontFamily2 = (i5 & 32) != 0 ? null : fontFamily;
        if ((i5 & 128) != 0) {
            TextUnit.Companion companion3 = TextUnit.INSTANCE;
            jFlutterError3 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError3 = j3;
        }
        if ((i5 & 2048) != 0) {
            Color.Companion companion4 = Color.INSTANCE;
            jFlutterError4 = Color.Companion.FlutterError();
        } else {
            jFlutterError4 = j4;
        }
        TextDecoration textDecoration2 = (i5 & 4096) != 0 ? null : textDecoration;
        if ((32768 & i5) != 0) {
            TextAlign.Companion companion5 = TextAlign.INSTANCE;
            iToggleMessageCompanion = TextAlign.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion = i;
        }
        if ((65536 & i5) != 0) {
            TextDirection.Companion companion6 = TextDirection.INSTANCE;
            iToggleMessageCompanion2 = TextDirection.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion2 = i2;
        }
        if ((131072 & i5) != 0) {
            TextUnit.Companion companion7 = TextUnit.INSTANCE;
            jFlutterError5 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError5 = j5;
        }
        if ((1048576 & i5) != 0) {
            LineBreak.Companion companion8 = LineBreak.INSTANCE;
            iIsEnabledMessageCompanion = LineBreak.Companion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessageCompanion = i3;
        }
        if ((i5 & 2097152) != 0) {
            Hyphens.Companion companion9 = Hyphens.INSTANCE;
            iColorUtils = Hyphens.Companion.ColorUtils();
        } else {
            iColorUtils = i4;
        }
        SpanStyle spanStyleIsEnabledMessage = SpanStyleKt.IsEnabledMessage(textStyle.ColorUtils, jFlutterError, null, Float.NaN, jFlutterError2, fontWeight2, fontStyle2, null, fontFamily2, null, jFlutterError3, null, null, null, jFlutterError4, textDecoration2, null, null, null);
        ParagraphStyle paragraphStyleIsEnabledMessageCompanion = ParagraphStyleKt.IsEnabledMessageCompanion(textStyle.ColorUtilsCompanion, iToggleMessageCompanion, iToggleMessageCompanion2, jFlutterError5, null, null, null, iIsEnabledMessageCompanion, iColorUtils, null);
        return (textStyle.ColorUtils == spanStyleIsEnabledMessage && textStyle.ColorUtilsCompanion == paragraphStyleIsEnabledMessageCompanion) ? textStyle : new TextStyle(spanStyleIsEnabledMessage, paragraphStyleIsEnabledMessageCompanion);
    }

    public static /* synthetic */ TextStyle ColorUtilsCompanion(TextStyle textStyle, long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DrawStyle drawStyle, int i, int i2, long j5, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion, int i5) {
        int i6;
        int wakelockPlusApiCompanion;
        TextForegroundStyle textForegroundStyleIsEnabledMessage;
        long isEnabledMessageCompanion = (i5 & 1) != 0 ? textStyle.ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion() : j;
        long wakelockPlusApi = (i5 & 2) != 0 ? textStyle.ColorUtils.getWakelockPlusApi() : j2;
        FontWeight toggleMessageCompanion = (i5 & 4) != 0 ? textStyle.ColorUtils.getToggleMessageCompanion() : fontWeight;
        FontStyle wakelockPlusApiCompanion2 = (i5 & 8) != 0 ? textStyle.ColorUtils.getWakelockPlusApiCompanion() : fontStyle;
        FontSynthesis toggleMessage = (i5 & 16) != 0 ? textStyle.ColorUtils.getToggleMessage() : fontSynthesis;
        FontFamily isEnabledMessage = (i5 & 32) != 0 ? textStyle.ColorUtils.getIsEnabledMessage() : fontFamily;
        String flutterError = (i5 & 64) != 0 ? textStyle.ColorUtils.getFlutterError() : str;
        long messages_gKt = (i5 & 128) != 0 ? textStyle.ColorUtils.getMessages_gKt() : j3;
        BaselineShift colorUtils = (i5 & 256) != 0 ? textStyle.ColorUtils.getColorUtils() : baselineShift;
        TextGeometricTransform _boundary = (i5 & 512) != 0 ? textStyle.ColorUtils.get_BOUNDARY() : textGeometricTransform;
        LocaleList wakelockPlusApiCompanionExternalSyntheticLambda0 = (i5 & 1024) != 0 ? textStyle.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda0() : localeList;
        long isEnabledMessageCompanion2 = (i5 & 2048) != 0 ? textStyle.ColorUtils.getIsEnabledMessageCompanion() : j4;
        TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = (i5 & 4096) != 0 ? textStyle.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda1() : textDecoration;
        Shadow wakelockPlusApiCompanioncodec2 = (i5 & 8192) != 0 ? textStyle.ColorUtils.getWakelockPlusApiCompanioncodec2() : shadow;
        DrawStyle colorUtilsCompanion = (i5 & 16384) != 0 ? textStyle.ColorUtils.getColorUtilsCompanion() : drawStyle;
        int toggleMessageCompanion2 = (i5 & 32768) != 0 ? textStyle.ColorUtilsCompanion.getToggleMessageCompanion() : i;
        if ((i5 & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            i6 = toggleMessageCompanion2;
            wakelockPlusApiCompanion = textStyle.ColorUtilsCompanion.getWakelockPlusApiCompanion();
        } else {
            i6 = toggleMessageCompanion2;
            wakelockPlusApiCompanion = i2;
        }
        int i7 = wakelockPlusApiCompanion;
        long colorUtilsCompanion2 = (i5 & 131072) != 0 ? textStyle.ColorUtilsCompanion.getColorUtilsCompanion() : j5;
        TextIndent messages_gKt2 = (262144 & i5) != 0 ? textStyle.ColorUtilsCompanion.getMessages_gKt() : textIndent;
        PlatformTextStyle platformTextStyle2 = (i5 & 524288) != 0 ? textStyle.IsEnabledMessageCompanion : platformTextStyle;
        TextGeometricTransform textGeometricTransform2 = _boundary;
        LineHeightStyle isEnabledMessage2 = (i5 & 1048576) != 0 ? textStyle.ColorUtilsCompanion.getIsEnabledMessage() : lineHeightStyle;
        int flutterError2 = (i5 & 2097152) != 0 ? textStyle.ColorUtilsCompanion.getFlutterError() : i3;
        int colorUtils2 = (i5 & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? textStyle.ColorUtilsCompanion.getColorUtils() : i4;
        TextMotion wakelockPlusApi2 = (i5 & 8388608) != 0 ? textStyle.ColorUtilsCompanion.getWakelockPlusApi() : textMotion;
        BaselineShift baselineShift2 = colorUtils;
        int i8 = colorUtils2;
        if (Color.ColorUtils(isEnabledMessageCompanion, textStyle.ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion())) {
            textForegroundStyleIsEnabledMessage = textStyle.ColorUtils.getWakelockPlusApiCodec();
        } else {
            TextForegroundStyle.Companion companion = TextForegroundStyle.ColorUtilsCompanion;
            textForegroundStyleIsEnabledMessage = TextForegroundStyle.Companion.IsEnabledMessage(isEnabledMessageCompanion);
        }
        return new TextStyle(new SpanStyle(textForegroundStyleIsEnabledMessage, wakelockPlusApi, toggleMessageCompanion, wakelockPlusApiCompanion2, toggleMessage, isEnabledMessage, flutterError, messages_gKt, baselineShift2, textGeometricTransform2, wakelockPlusApiCompanionExternalSyntheticLambda0, isEnabledMessageCompanion2, wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanioncodec2, platformTextStyle2 != null ? platformTextStyle2.getColorUtilsCompanion() : null, colorUtilsCompanion, (DefaultConstructorMarker) null), new ParagraphStyle(i6, i7, colorUtilsCompanion2, messages_gKt2, platformTextStyle2 != null ? platformTextStyle2.getIsEnabledMessage() : null, isEnabledMessage2, flutterError2, i8, wakelockPlusApi2, null), platformTextStyle2);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextStyle)) {
            return false;
        }
        TextStyle textStyle = (TextStyle) p0;
        return Intrinsics.areEqual(this.ColorUtils, textStyle.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, textStyle.ColorUtilsCompanion) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, textStyle.IsEnabledMessageCompanion);
    }

    public final boolean FlutterError(TextStyle p0) {
        return this == p0 || (Intrinsics.areEqual(this.ColorUtilsCompanion, p0.ColorUtilsCompanion) && this.ColorUtils.IsEnabledMessageCompanion(p0.ColorUtils));
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        PlatformTextStyle platformTextStyle = this.IsEnabledMessageCompanion;
        return (((iHashCode * 31) + iHashCode2) * 31) + (platformTextStyle != null ? platformTextStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextStyle(color=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion()));
        sb.append(", brush=");
        sb.append(this.ColorUtils.WakelockPlusApiCodec.FlutterError());
        sb.append(", alpha=");
        sb.append(this.ColorUtils.WakelockPlusApiCodec.getColorUtilsCompanion());
        sb.append(", fontSize=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.ColorUtils.getWakelockPlusApi()));
        sb.append(", fontWeight=");
        sb.append(this.ColorUtils.getToggleMessageCompanion());
        sb.append(", fontStyle=");
        sb.append(this.ColorUtils.getWakelockPlusApiCompanion());
        sb.append(", fontSynthesis=");
        sb.append(this.ColorUtils.getToggleMessage());
        sb.append(", fontFamily=");
        sb.append(this.ColorUtils.getIsEnabledMessage());
        sb.append(", fontFeatureSettings=");
        sb.append(this.ColorUtils.getFlutterError());
        sb.append(", letterSpacing=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.ColorUtils.getMessages_gKt()));
        sb.append(", baselineShift=");
        sb.append(this.ColorUtils.getColorUtils());
        sb.append(", textGeometricTransform=");
        sb.append(this.ColorUtils.get_BOUNDARY());
        sb.append(", localeList=");
        sb.append(this.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda0());
        sb.append(", background=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.ColorUtils.getIsEnabledMessageCompanion()));
        sb.append(", textDecoration=");
        sb.append(this.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda1());
        sb.append(", shadow=");
        sb.append(this.ColorUtils.getWakelockPlusApiCompanioncodec2());
        sb.append(", drawStyle=");
        sb.append(this.ColorUtils.getColorUtilsCompanion());
        sb.append(", textAlign=");
        sb.append((Object) TextAlign.IsEnabledMessage(this.ColorUtilsCompanion.getToggleMessageCompanion()));
        sb.append(", textDirection=");
        sb.append((Object) TextDirection.IsEnabledMessageCompanion(this.ColorUtilsCompanion.getWakelockPlusApiCompanion()));
        sb.append(", lineHeight=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.ColorUtilsCompanion.getColorUtilsCompanion()));
        sb.append(", textIndent=");
        sb.append(this.ColorUtilsCompanion.getMessages_gKt());
        sb.append(", platformStyle=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", lineHeightStyle=");
        sb.append(this.ColorUtilsCompanion.getIsEnabledMessage());
        sb.append(", lineBreak=");
        sb.append((Object) LineBreak.ToggleMessageCompanion(this.ColorUtilsCompanion.getFlutterError()));
        sb.append(", hyphens=");
        sb.append((Object) Hyphens.ColorUtils(this.ColorUtilsCompanion.getColorUtils()));
        sb.append(", textMotion=");
        sb.append(this.ColorUtilsCompanion.getWakelockPlusApi());
        sb.append(')');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0007\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/ui/text/TextStyle$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/TextStyle;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/TextStyle;", "FlutterError", "()Landroidx/compose/ui/text/TextStyle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TextStyle FlutterError() {
            return TextStyle.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final SpanStyle getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final PlatformTextStyle getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final ParagraphStyle getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    public /* synthetic */ TextStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DrawStyle drawStyle, int i, int i2, long j5, TextIndent textIndent, PlatformTextStyle platformTextStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow, drawStyle, i, i2, j5, textIndent, platformTextStyle, lineHeightStyle, i3, i4, textMotion);
    }
}
