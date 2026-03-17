package androidx.compose.ui.text;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextForegroundStyle;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b/\u0018\u00002\u00020\u0001BÁ\u0001\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!B¿\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\"\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010#J\u001a\u0010%\u001a\u00020$2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b)\u0010(J\u000f\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100R\u001a\u0010'\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b-\u00101\u001a\u0004\b)\u00102R\u001f\u0010)\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b)\u00103\u001a\u0004\b4\u00105R\u001c\u00109\u001a\u0004\u0018\u00010\u001e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b-\u00108R\u001c\u0010-\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b'\u0010;R\u001c\u00104\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b9\u00100R\u001d\u0010>\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b'\u00101\u001a\u0004\b=\u00102R\u001f\u0010=\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001f\u0010A\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\bA\u0010C\u001a\u0004\b>\u0010DR\u001c\u0010?\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b=\u0010E\u001a\u0004\b?\u0010FR\u001d\u0010G\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b>\u00101\u001a\u0004\bG\u00102R\u001c\u0010J\u001a\u0004\u0018\u00010\u00158\u0007X\u0087\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b6\u0010IR\u001c\u0010K\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bK\u0010MR\u001c\u0010N\u001a\u0004\u0018\u00010\u001a8\u0007X\u0087\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001c\u0010P\u001a\u0004\u0018\u00010\u00188\u0007X\u0087\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bN\u0010TR\u001a\u00106\u001a\u00020\"8\u0001X\u0081\u0004¢\u0006\f\n\u0004\bJ\u0010U\u001a\u0004\bJ\u0010VR\u001c\u0010Y\u001a\u0004\u0018\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\bP\u0010W\u001a\u0004\bR\u0010X\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/SpanStyle;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "Landroidx/compose/ui/unit/TextUnit;", "p1", "Landroidx/compose/ui/text/font/FontWeight;", "p2", "Landroidx/compose/ui/text/font/FontStyle;", "p3", "Landroidx/compose/ui/text/font/FontSynthesis;", "p4", "Landroidx/compose/ui/text/font/FontFamily;", "p5", "", "p6", "p7", "Landroidx/compose/ui/text/style/BaselineShift;", "p8", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "p9", "Landroidx/compose/ui/text/intl/LocaleList;", "p10", "p11", "Landroidx/compose/ui/text/style/TextDecoration;", "p12", "Landroidx/compose/ui/graphics/Shadow;", "p13", "Landroidx/compose/ui/text/PlatformSpanStyle;", "p14", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "p15", "<init>", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "(Landroidx/compose/ui/text/style/TextForegroundStyle;JLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Landroidx/compose/ui/text/PlatformSpanStyle;Landroidx/compose/ui/graphics/drawscope/DrawStyle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/SpanStyle;)Z", "ColorUtils", "", "hashCode", "()I", "IsEnabledMessage", "(Landroidx/compose/ui/text/SpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "toString", "()Ljava/lang/String;", "J", "()J", "Landroidx/compose/ui/text/style/BaselineShift;", "FlutterError", "()Landroidx/compose/ui/text/style/BaselineShift;", "WakelockPlusApiCodec", "Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "()Landroidx/compose/ui/graphics/drawscope/DrawStyle;", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontFamily;", "()Landroidx/compose/ui/text/font/FontFamily;", "Ljava/lang/String;", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "Landroidx/compose/ui/text/font/FontStyle;", "ToggleMessage", "()Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "()Landroidx/compose/ui/text/font/FontSynthesis;", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;", "Messages_gKt", "Landroidx/compose/ui/text/intl/LocaleList;", "()Landroidx/compose/ui/text/intl/LocaleList;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "Landroidx/compose/ui/text/PlatformSpanStyle;", "()Landroidx/compose/ui/text/PlatformSpanStyle;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/Shadow;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Landroidx/compose/ui/graphics/Shadow;", "_CREATION", "Landroidx/compose/ui/text/style/TextDecoration;", "()Landroidx/compose/ui/text/style/TextDecoration;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "()Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "()Landroidx/compose/ui/text/style/TextGeometricTransform;", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SpanStyle {
    final PlatformSpanStyle ArtificialStackFrames;
    final BaselineShift ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final FontFamily IsEnabledMessage;
    final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final long WakelockPlusApi;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final LocaleList WakelockPlusApiCompanionExternalSyntheticLambda0;
    final FontSynthesis ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final FontStyle WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final long Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final DrawStyle ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final FontWeight ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    public final TextForegroundStyle WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final TextGeometricTransform _BOUNDARY;
    private final Shadow WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final TextDecoration WakelockPlusApiCompanionExternalSyntheticLambda1;

    private SpanStyle(TextForegroundStyle textForegroundStyle, long j, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j2, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j3, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        this.WakelockPlusApiCodec = textForegroundStyle;
        this.WakelockPlusApi = j;
        this.ToggleMessageCompanion = fontWeight;
        this.WakelockPlusApiCompanion = fontStyle;
        this.ToggleMessage = fontSynthesis;
        this.IsEnabledMessage = fontFamily;
        this.FlutterError = str;
        this.Messages_gKt = j2;
        this.ColorUtils = baselineShift;
        this._BOUNDARY = textGeometricTransform;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = localeList;
        this.IsEnabledMessageCompanion = j3;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textDecoration;
        this.WakelockPlusApiCompanioncodec2 = shadow;
        this.ArtificialStackFrames = platformSpanStyle;
        this.ColorUtilsCompanion = drawStyle;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long jFlutterError;
        long jFlutterError2;
        long jFlutterError3;
        long jFlutterError4;
        if ((i & 1) != 0) {
            Color.Companion companion = Color.INSTANCE;
            jFlutterError = Color.Companion.FlutterError();
        } else {
            jFlutterError = j;
        }
        if ((i & 2) != 0) {
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            jFlutterError2 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError2 = j2;
        }
        FontWeight fontWeight2 = (i & 4) != 0 ? null : fontWeight;
        FontStyle fontStyle2 = (i & 8) != 0 ? null : fontStyle;
        FontSynthesis fontSynthesis2 = (i & 16) != 0 ? null : fontSynthesis;
        FontFamily fontFamily2 = (i & 32) != 0 ? null : fontFamily;
        String str2 = (i & 64) != 0 ? null : str;
        if ((i & 128) != 0) {
            TextUnit.Companion companion3 = TextUnit.INSTANCE;
            jFlutterError3 = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError3 = j3;
        }
        BaselineShift baselineShift2 = (i & 256) != 0 ? null : baselineShift;
        TextGeometricTransform textGeometricTransform2 = (i & 512) != 0 ? null : textGeometricTransform;
        LocaleList localeList2 = (i & 1024) != 0 ? null : localeList;
        if ((i & 2048) != 0) {
            Color.Companion companion4 = Color.INSTANCE;
            jFlutterError4 = Color.Companion.FlutterError();
        } else {
            jFlutterError4 = j4;
        }
        this(jFlutterError, jFlutterError2, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, jFlutterError3, baselineShift2, textGeometricTransform2, localeList2, jFlutterError4, (i & 4096) != 0 ? null : textDecoration, (i & 8192) != 0 ? null : shadow, (i & 16384) != 0 ? null : platformSpanStyle, (i & 32768) != 0 ? null : drawStyle, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle) {
        this(TextForegroundStyle.Companion.IsEnabledMessage(j), j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow, platformSpanStyle, drawStyle, (DefaultConstructorMarker) null);
        TextForegroundStyle.Companion companion = TextForegroundStyle.ColorUtilsCompanion;
    }

    public final SpanStyle IsEnabledMessage(SpanStyle p0) {
        return p0 == null ? this : SpanStyleKt.IsEnabledMessage(this, p0.WakelockPlusApiCodec.getIsEnabledMessageCompanion(), p0.WakelockPlusApiCodec.FlutterError(), p0.WakelockPlusApiCodec.getColorUtilsCompanion(), p0.WakelockPlusApi, p0.ToggleMessageCompanion, p0.WakelockPlusApiCompanion, p0.ToggleMessage, p0.IsEnabledMessage, p0.FlutterError, p0.Messages_gKt, p0.ColorUtils, p0._BOUNDARY, p0.WakelockPlusApiCompanionExternalSyntheticLambda0, p0.IsEnabledMessageCompanion, p0.WakelockPlusApiCompanionExternalSyntheticLambda1, p0.WakelockPlusApiCompanioncodec2, p0.ArtificialStackFrames, p0.ColorUtilsCompanion);
    }

    public static /* synthetic */ SpanStyle FlutterError(SpanStyle spanStyle) {
        TextForegroundStyle textForegroundStyleIsEnabledMessage;
        long isEnabledMessageCompanion = spanStyle.WakelockPlusApiCodec.getIsEnabledMessageCompanion();
        long j = spanStyle.WakelockPlusApi;
        FontWeight fontWeight = spanStyle.ToggleMessageCompanion;
        FontStyle fontStyle = spanStyle.WakelockPlusApiCompanion;
        FontSynthesis fontSynthesis = spanStyle.ToggleMessage;
        String str = spanStyle.FlutterError;
        long j2 = spanStyle.Messages_gKt;
        BaselineShift baselineShift = spanStyle.ColorUtils;
        TextGeometricTransform textGeometricTransform = spanStyle._BOUNDARY;
        LocaleList localeList = spanStyle.WakelockPlusApiCompanionExternalSyntheticLambda0;
        long j3 = spanStyle.IsEnabledMessageCompanion;
        TextDecoration textDecoration = spanStyle.WakelockPlusApiCompanionExternalSyntheticLambda1;
        Shadow shadow = spanStyle.WakelockPlusApiCompanioncodec2;
        PlatformSpanStyle platformSpanStyle = spanStyle.ArtificialStackFrames;
        DrawStyle drawStyle = spanStyle.ColorUtilsCompanion;
        if (Color.ColorUtils(isEnabledMessageCompanion, spanStyle.WakelockPlusApiCodec.getIsEnabledMessageCompanion())) {
            textForegroundStyleIsEnabledMessage = spanStyle.WakelockPlusApiCodec;
        } else {
            TextForegroundStyle.Companion companion = TextForegroundStyle.ColorUtilsCompanion;
            textForegroundStyleIsEnabledMessage = TextForegroundStyle.Companion.IsEnabledMessage(isEnabledMessageCompanion);
        }
        return new SpanStyle(textForegroundStyleIsEnabledMessage, j, fontWeight, fontStyle, fontSynthesis, (FontFamily) null, str, j2, baselineShift, textGeometricTransform, localeList, j3, textDecoration, shadow, platformSpanStyle, drawStyle, (DefaultConstructorMarker) null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SpanStyle)) {
            return false;
        }
        SpanStyle spanStyle = (SpanStyle) p0;
        return IsEnabledMessageCompanion(spanStyle) && ColorUtils(spanStyle);
    }

    public final boolean IsEnabledMessageCompanion(SpanStyle p0) {
        if (this == p0) {
            return true;
        }
        return TextUnit.FlutterError(this.WakelockPlusApi, p0.WakelockPlusApi) && Intrinsics.areEqual(this.ToggleMessageCompanion, p0.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, p0.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.ToggleMessage, p0.ToggleMessage) && Intrinsics.areEqual(this.IsEnabledMessage, p0.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, p0.FlutterError) && TextUnit.FlutterError(this.Messages_gKt, p0.Messages_gKt) && Intrinsics.areEqual(this.ColorUtils, p0.ColorUtils) && Intrinsics.areEqual(this._BOUNDARY, p0._BOUNDARY) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, p0.WakelockPlusApiCompanionExternalSyntheticLambda0) && Color.ColorUtils(this.IsEnabledMessageCompanion, p0.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ArtificialStackFrames, p0.ArtificialStackFrames);
    }

    public final boolean ColorUtils(SpanStyle p0) {
        return Intrinsics.areEqual(this.WakelockPlusApiCodec, p0.WakelockPlusApiCodec) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, p0.WakelockPlusApiCompanionExternalSyntheticLambda1) && Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, p0.WakelockPlusApiCompanioncodec2) && Intrinsics.areEqual(this.ColorUtilsCompanion, p0.ColorUtilsCompanion);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec.getIsEnabledMessageCompanion());
        Brush brushFlutterError = this.WakelockPlusApiCodec.FlutterError();
        int iHashCode2 = brushFlutterError != null ? brushFlutterError.hashCode() : 0;
        int iFloatToIntBits = Float.floatToIntBits(this.WakelockPlusApiCodec.getColorUtilsCompanion());
        int iToggleMessageCompanion = TextUnit.ToggleMessageCompanion(this.WakelockPlusApi);
        FontWeight fontWeight = this.ToggleMessageCompanion;
        int iHashCode3 = fontWeight != null ? fontWeight.hashCode() : 0;
        FontStyle fontStyle = this.WakelockPlusApiCompanion;
        int iFlutterError = fontStyle != null ? FontStyle.FlutterError(fontStyle.ColorUtils) : 0;
        FontSynthesis fontSynthesis = this.ToggleMessage;
        int iFlutterError2 = fontSynthesis != null ? FontSynthesis.FlutterError(fontSynthesis.ColorUtils) : 0;
        FontFamily fontFamily = this.IsEnabledMessage;
        int iHashCode4 = fontFamily != null ? fontFamily.hashCode() : 0;
        String str = this.FlutterError;
        int iHashCode5 = str != null ? str.hashCode() : 0;
        int iToggleMessageCompanion2 = TextUnit.ToggleMessageCompanion(this.Messages_gKt);
        BaselineShift baselineShift = this.ColorUtils;
        int iColorUtilsCompanion = baselineShift != null ? BaselineShift.ColorUtilsCompanion(baselineShift.IsEnabledMessageCompanion) : 0;
        TextGeometricTransform textGeometricTransform = this._BOUNDARY;
        int iHashCode6 = textGeometricTransform != null ? textGeometricTransform.hashCode() : 0;
        LocaleList localeList = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (localeList != null) {
            iHashCode = localeList.hashCode();
            i = iFloatToIntBits;
        } else {
            i = iFloatToIntBits;
            iHashCode = 0;
        }
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        TextDecoration textDecoration = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        int iHashCode7 = textDecoration != null ? textDecoration.hashCode() : 0;
        Shadow shadow = this.WakelockPlusApiCompanioncodec2;
        int iHashCode8 = shadow != null ? shadow.hashCode() : 0;
        PlatformSpanStyle platformSpanStyle = this.ArtificialStackFrames;
        int iHashCode9 = platformSpanStyle != null ? platformSpanStyle.hashCode() : 0;
        DrawStyle drawStyle = this.ColorUtilsCompanion;
        return (((((((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iHashCode2) * 31) + i) * 31) + iToggleMessageCompanion) * 31) + iHashCode3) * 31) + iFlutterError) * 31) + iFlutterError2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iToggleMessageCompanion2) * 31) + iColorUtilsCompanion) * 31) + iHashCode6) * 31) + iHashCode) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + (drawStyle != null ? drawStyle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanStyle(color=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.WakelockPlusApiCodec.getIsEnabledMessageCompanion()));
        sb.append(", brush=");
        sb.append(this.WakelockPlusApiCodec.FlutterError());
        sb.append(", alpha=");
        sb.append(this.WakelockPlusApiCodec.getColorUtilsCompanion());
        sb.append(", fontSize=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.WakelockPlusApi));
        sb.append(", fontWeight=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", fontStyle=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", fontSynthesis=");
        sb.append(this.ToggleMessage);
        sb.append(", fontFamily=");
        sb.append(this.IsEnabledMessage);
        sb.append(", fontFeatureSettings=");
        sb.append(this.FlutterError);
        sb.append(", letterSpacing=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.Messages_gKt));
        sb.append(", baselineShift=");
        sb.append(this.ColorUtils);
        sb.append(", textGeometricTransform=");
        sb.append(this._BOUNDARY);
        sb.append(", localeList=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", background=");
        sb.append((Object) Color.WakelockPlusApiCompanioncodec2(this.IsEnabledMessageCompanion));
        sb.append(", textDecoration=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", shadow=");
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append(", platformStyle=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", drawStyle=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final TextGeometricTransform get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final TextForegroundStyle getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final TextDecoration getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final Shadow getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final PlatformSpanStyle getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final LocaleList getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final long getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final FontWeight getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final FontSynthesis getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final FontStyle getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final long getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final String getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final FontFamily getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final DrawStyle getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final BaselineShift getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final long getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ SpanStyle(TextForegroundStyle textForegroundStyle, long j, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j2, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j3, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(textForegroundStyle, j, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j2, baselineShift, textGeometricTransform, localeList, j3, textDecoration, shadow, platformSpanStyle, drawStyle);
    }

    public /* synthetic */ SpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, PlatformSpanStyle platformSpanStyle, DrawStyle drawStyle, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow, platformSpanStyle, drawStyle);
    }
}
