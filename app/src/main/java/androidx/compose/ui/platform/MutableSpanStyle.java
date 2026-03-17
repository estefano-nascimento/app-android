package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0002\u0018\u00002\u00020\u0001B§\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010 \u001a\u00020\u00028\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010#\u001a\u0004\u0018\u00010\u00118\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\"R\u0019\u0010$\u001a\u00020\u00028\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010&R\u0019\u0010(\u001a\u00020\u00048\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u001b\u0010)\u001a\u0004\u0018\u00010\b8\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b)\u0010*R\u001b\u0010'\u001a\u0004\u0018\u00010\n8\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010+\u001a\u0004\u0018\u00010\u00068\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010-R\u0019\u0010.\u001a\u00020\u00048\u0006@\u0007X\u0086\fø\u0001\u0000¢\u0006\u0006\n\u0004\b.\u0010\u001fR\u0018\u0010/\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00103\u001a\u0004\u0018\u00010\u001a8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00188\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00104\u001a\u0004\u0018\u00010\u00138\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b3\u00107\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/MutableSpanStyle;", "", "Landroidx/compose/ui/graphics/Color;", "p0", "Landroidx/compose/ui/unit/TextUnit;", "p1", "Landroidx/compose/ui/text/font/FontWeight;", "p2", "Landroidx/compose/ui/text/font/FontStyle;", "p3", "Landroidx/compose/ui/text/font/FontSynthesis;", "p4", "Landroidx/compose/ui/text/font/FontFamily;", "p5", "", "p6", "p7", "Landroidx/compose/ui/text/style/BaselineShift;", "p8", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "p9", "Landroidx/compose/ui/text/intl/LocaleList;", "p10", "p11", "Landroidx/compose/ui/text/style/TextDecoration;", "p12", "Landroidx/compose/ui/graphics/Shadow;", "p13", "<init>", "(JJLandroidx/compose/ui/text/font/FontWeight;Landroidx/compose/ui/text/font/FontStyle;Landroidx/compose/ui/text/font/FontSynthesis;Landroidx/compose/ui/text/font/FontFamily;Ljava/lang/String;JLandroidx/compose/ui/text/style/BaselineShift;Landroidx/compose/ui/text/style/TextGeometricTransform;Landroidx/compose/ui/text/intl/LocaleList;JLandroidx/compose/ui/text/style/TextDecoration;Landroidx/compose/ui/graphics/Shadow;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "FlutterError", "J", "ColorUtils", "IsEnabledMessage", "Landroidx/compose/ui/text/style/BaselineShift;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontFamily;", "Ljava/lang/String;", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/text/font/FontStyle;", "Messages_gKt", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroidx/compose/ui/text/font/FontWeight;", "WakelockPlusApiCompanion", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/intl/LocaleList;", "ArtificialStackFrames", "Landroidx/compose/ui/graphics/Shadow;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/style/TextDecoration;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/style/TextGeometricTransform;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class MutableSpanStyle {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    Shadow WakelockPlusApiCodec;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    long ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    BaselineShift ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public FontFamily IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    FontSynthesis WakelockPlusApi;
    FontStyle ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    FontWeight Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    long ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    TextGeometricTransform WakelockPlusApiCompanionExternalSyntheticLambda0;
    long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    TextDecoration WakelockPlusApiCompanionExternalSyntheticLambda1;
    public LocaleList WakelockPlusApiCompanioncodec2;

    private MutableSpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow) {
        this.IsEnabledMessageCompanion = j;
        this.ToggleMessageCompanion = j2;
        this.Messages_gKt = fontWeight;
        this.ToggleMessage = fontStyle;
        this.WakelockPlusApi = fontSynthesis;
        this.IsEnabledMessage = fontFamily;
        this.FlutterError = str;
        this.WakelockPlusApiCompanion = j3;
        this.ColorUtilsCompanion = baselineShift;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textGeometricTransform;
        this.WakelockPlusApiCompanioncodec2 = localeList;
        this.ColorUtils = j4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textDecoration;
        this.WakelockPlusApiCodec = shadow;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MutableSpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
        this(jFlutterError, jFlutterError2, fontWeight2, fontStyle2, fontSynthesis2, fontFamily2, str2, jFlutterError3, baselineShift2, textGeometricTransform2, localeList2, jFlutterError4, (i & 4096) != 0 ? null : textDecoration, (i & 8192) != 0 ? null : shadow, null);
    }

    public /* synthetic */ MutableSpanStyle(long j, long j2, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis, FontFamily fontFamily, String str, long j3, BaselineShift baselineShift, TextGeometricTransform textGeometricTransform, LocaleList localeList, long j4, TextDecoration textDecoration, Shadow shadow, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, fontWeight, fontStyle, fontSynthesis, fontFamily, str, j3, baselineShift, textGeometricTransform, localeList, j4, textDecoration, shadow);
    }
}
