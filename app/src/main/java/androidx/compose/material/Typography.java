package androidx.compose.material;

import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.SystemFontFamily;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u0095\u0001\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013Bq\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u001e\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010#\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!R\u001a\u0010\"\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b\u001e\u0010!R\u001a\u0010 \u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b$\u0010!R\u0014\u0010$\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010&\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001fR\u0014\u0010'\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001fR\u0014\u0010)\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001fR\u0014\u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u001a\u0010(\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b\"\u0010!R\u001a\u0010*\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001f\u001a\u0004\b)\u0010!R\u001a\u0010,\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001f\u001a\u0004\b&\u0010!R\u0014\u0010-\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001f"}, d2 = {"Landroidx/compose/material/Typography;", "", "Landroidx/compose/ui/text/font/FontFamily;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "<init>", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/TextStyle;", "ColorUtils", "()Landroidx/compose/ui/text/TextStyle;", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApi", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Typography {
    private final TextStyle ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextStyle FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextStyle IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextStyle ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextStyle ColorUtilsCompanion;
    private final TextStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextStyle ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextStyle Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextStyle ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCodec;

    private Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this.FlutterError = textStyle;
        this.ToggleMessage = textStyle2;
        this.WakelockPlusApiCompanion = textStyle3;
        this.WakelockPlusApi = textStyle4;
        this.ToggleMessageCompanion = textStyle5;
        this.Messages_gKt = textStyle6;
        this.WakelockPlusApiCodec = textStyle7;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textStyle8;
        this.IsEnabledMessageCompanion = textStyle9;
        this.IsEnabledMessage = textStyle10;
        this.ColorUtilsCompanion = textStyle11;
        this.ColorUtils = textStyle12;
        this.ArtificialStackFrames = textStyle13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(FontFamily fontFamily, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        SystemFontFamily systemFontFamilyFlutterError;
        TextStyle textStyleColorUtilsCompanion;
        TextStyle textStyleColorUtilsCompanion2;
        TextStyle textStyleColorUtilsCompanion3;
        TextStyle textStyleColorUtilsCompanion4;
        TextStyle textStyleColorUtilsCompanion5;
        TextStyle textStyleColorUtilsCompanion6;
        TextStyle textStyleColorUtilsCompanion7;
        TextStyle textStyleColorUtilsCompanion8;
        TextStyle textStyleColorUtilsCompanion9;
        TextStyle textStyleColorUtilsCompanion10;
        TextStyle textStyleColorUtilsCompanion11;
        TextStyle textStyleColorUtilsCompanion12;
        TextStyle textStyleColorUtilsCompanion13;
        if ((i & 1) != 0) {
            FontFamily.Companion companion = FontFamily.INSTANCE;
            systemFontFamilyFlutterError = FontFamily.Companion.FlutterError();
        } else {
            systemFontFamilyFlutterError = fontFamily;
        }
        if ((i & 2) != 0) {
            TextStyle textStyleColorUtilsCompanion14 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion2 = FontWeight.INSTANCE;
            FontWeight fontWeightFlutterError = FontWeight.Companion.FlutterError();
            textStyleColorUtilsCompanion = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion14, 0L, TextUnitKt.ColorUtilsCompanion(96), fontWeightFlutterError, null, null, null, null, TextUnitKt.ColorUtils(-1.5d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(112), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion = textStyle;
        }
        if ((i & 4) != 0) {
            TextStyle textStyleColorUtilsCompanion15 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight fontWeightFlutterError2 = FontWeight.Companion.FlutterError();
            textStyleColorUtilsCompanion2 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion15, 0L, TextUnitKt.ColorUtilsCompanion(60), fontWeightFlutterError2, null, null, null, null, TextUnitKt.ColorUtils(-0.5d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(72), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion2 = textStyle2;
        }
        if ((i & 8) != 0) {
            TextStyle textStyleColorUtilsCompanion16 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion4 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion3 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion16, 0L, TextUnitKt.ColorUtilsCompanion(48), fontWeightIsEnabledMessageCompanion, null, null, null, null, TextUnitKt.ColorUtilsCompanion(0), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(56), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion3 = textStyle3;
        }
        if ((i & 16) != 0) {
            TextStyle textStyleColorUtilsCompanion17 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion5 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion2 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion4 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion17, 0L, TextUnitKt.ColorUtilsCompanion(34), fontWeightIsEnabledMessageCompanion2, null, null, null, null, TextUnitKt.ColorUtils(0.25d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(36), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion4 = textStyle4;
        }
        if ((i & 32) != 0) {
            TextStyle textStyleColorUtilsCompanion18 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion6 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion3 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion5 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion18, 0L, TextUnitKt.ColorUtilsCompanion(24), fontWeightIsEnabledMessageCompanion3, null, null, null, null, TextUnitKt.ColorUtilsCompanion(0), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(24), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion5 = textStyle5;
        }
        if ((i & 64) != 0) {
            TextStyle textStyleColorUtilsCompanion19 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion7 = FontWeight.INSTANCE;
            FontWeight fontWeightColorUtils = FontWeight.Companion.ColorUtils();
            textStyleColorUtilsCompanion6 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion19, 0L, TextUnitKt.ColorUtilsCompanion(20), fontWeightColorUtils, null, null, null, null, TextUnitKt.ColorUtils(0.15d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(24), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion6 = textStyle6;
        }
        if ((i & 128) != 0) {
            TextStyle textStyleColorUtilsCompanion20 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion8 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion4 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion7 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion20, 0L, TextUnitKt.ColorUtilsCompanion(16), fontWeightIsEnabledMessageCompanion4, null, null, null, null, TextUnitKt.ColorUtils(0.15d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(24), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion7 = textStyle7;
        }
        if ((i & 256) != 0) {
            TextStyle textStyleColorUtilsCompanion21 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion9 = FontWeight.INSTANCE;
            FontWeight fontWeightColorUtils2 = FontWeight.Companion.ColorUtils();
            textStyleColorUtilsCompanion8 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion21, 0L, TextUnitKt.ColorUtilsCompanion(14), fontWeightColorUtils2, null, null, null, null, TextUnitKt.ColorUtils(0.1d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(24), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion8 = textStyle8;
        }
        if ((i & 512) != 0) {
            TextStyle textStyleColorUtilsCompanion22 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion10 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion5 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion9 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion22, 0L, TextUnitKt.ColorUtilsCompanion(16), fontWeightIsEnabledMessageCompanion5, null, null, null, null, TextUnitKt.ColorUtils(0.5d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(24), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion9 = textStyle9;
        }
        if ((i & 1024) != 0) {
            TextStyle textStyleColorUtilsCompanion23 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion11 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion6 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion10 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion23, 0L, TextUnitKt.ColorUtilsCompanion(14), fontWeightIsEnabledMessageCompanion6, null, null, null, null, TextUnitKt.ColorUtils(0.25d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(20), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion10 = textStyle10;
        }
        if ((i & 2048) != 0) {
            TextStyle textStyleColorUtilsCompanion24 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion12 = FontWeight.INSTANCE;
            FontWeight fontWeightColorUtils3 = FontWeight.Companion.ColorUtils();
            textStyleColorUtilsCompanion11 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion24, 0L, TextUnitKt.ColorUtilsCompanion(14), fontWeightColorUtils3, null, null, null, null, TextUnitKt.ColorUtils(1.25d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(16), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion11 = textStyle11;
        }
        if ((i & 4096) != 0) {
            TextStyle textStyleColorUtilsCompanion25 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion13 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion7 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion12 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion25, 0L, TextUnitKt.ColorUtilsCompanion(12), fontWeightIsEnabledMessageCompanion7, null, null, null, null, TextUnitKt.ColorUtils(0.4d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(16), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion12 = textStyle12;
        }
        if ((i & 8192) != 0) {
            TextStyle textStyleColorUtilsCompanion26 = TypographyKt.ColorUtilsCompanion();
            FontWeight.Companion companion14 = FontWeight.INSTANCE;
            FontWeight fontWeightIsEnabledMessageCompanion8 = FontWeight.Companion.IsEnabledMessageCompanion();
            textStyleColorUtilsCompanion13 = TextStyle.ColorUtilsCompanion(textStyleColorUtilsCompanion26, 0L, TextUnitKt.ColorUtilsCompanion(10), fontWeightIsEnabledMessageCompanion8, null, null, null, null, TextUnitKt.ColorUtils(1.5d), null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.ColorUtilsCompanion(16), null, null, null, 0, 0, null, 16646009);
        } else {
            textStyleColorUtilsCompanion13 = textStyle13;
        }
        this(systemFontFamilyFlutterError, textStyleColorUtilsCompanion, textStyleColorUtilsCompanion2, textStyleColorUtilsCompanion3, textStyleColorUtilsCompanion4, textStyleColorUtilsCompanion5, textStyleColorUtilsCompanion6, textStyleColorUtilsCompanion7, textStyleColorUtilsCompanion8, textStyleColorUtilsCompanion9, textStyleColorUtilsCompanion10, textStyleColorUtilsCompanion11, textStyleColorUtilsCompanion12, textStyleColorUtilsCompanion13);
    }

    private Typography(FontFamily fontFamily, TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13) {
        this(TypographyKt.IsEnabledMessageCompanion(textStyle, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle2, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle3, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle4, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle5, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle6, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle7, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle8, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle9, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle10, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle11, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle12, fontFamily), TypographyKt.IsEnabledMessageCompanion(textStyle13, fontFamily));
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) p0;
        return Intrinsics.areEqual(this.FlutterError, typography.FlutterError) && Intrinsics.areEqual(this.ToggleMessage, typography.ToggleMessage) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, typography.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, typography.WakelockPlusApi) && Intrinsics.areEqual(this.ToggleMessageCompanion, typography.ToggleMessageCompanion) && Intrinsics.areEqual(this.Messages_gKt, typography.Messages_gKt) && Intrinsics.areEqual(this.WakelockPlusApiCodec, typography.WakelockPlusApiCodec) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, typography.WakelockPlusApiCompanionExternalSyntheticLambda1) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, typography.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, typography.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtilsCompanion, typography.ColorUtilsCompanion) && Intrinsics.areEqual(this.ColorUtils, typography.ColorUtils) && Intrinsics.areEqual(this.ArtificialStackFrames, typography.ArtificialStackFrames);
    }

    public final int hashCode() {
        int iHashCode = this.FlutterError.hashCode();
        int iHashCode2 = this.ToggleMessage.hashCode();
        int iHashCode3 = this.WakelockPlusApiCompanion.hashCode();
        int iHashCode4 = this.WakelockPlusApi.hashCode();
        int iHashCode5 = this.ToggleMessageCompanion.hashCode();
        int iHashCode6 = this.Messages_gKt.hashCode();
        int iHashCode7 = this.WakelockPlusApiCodec.hashCode();
        int iHashCode8 = this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode();
        int iHashCode9 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode10 = this.IsEnabledMessage.hashCode();
        int iHashCode11 = this.ColorUtilsCompanion.hashCode();
        return (((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + this.ColorUtils.hashCode()) * 31) + this.ArtificialStackFrames.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Typography(h1=");
        sb.append(this.FlutterError);
        sb.append(", h2=");
        sb.append(this.ToggleMessage);
        sb.append(", h3=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", h4=");
        sb.append(this.WakelockPlusApi);
        sb.append(", h5=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", h6=");
        sb.append(this.Messages_gKt);
        sb.append(", subtitle1=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", subtitle2=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(", body1=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", body2=");
        sb.append(this.IsEnabledMessage);
        sb.append(", button=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", caption=");
        sb.append(this.ColorUtils);
        sb.append(", overline=");
        sb.append(this.ArtificialStackFrames);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final TextStyle getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final TextStyle getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextStyle getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextStyle getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final TextStyle getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextStyle getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final TextStyle getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
