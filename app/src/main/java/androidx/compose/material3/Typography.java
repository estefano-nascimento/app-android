package androidx.compose.material3;

import androidx.compose.material3.tokens.TypographyTokens;
import androidx.compose.ui.text.TextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010!\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u001a\u0010#\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b\"\u0010 R\u001a\u0010\u001d\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b#\u0010 R\u001a\u0010\u001f\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010 R\u001a\u0010%\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 R\u001a\u0010&\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b$\u0010 R\u001a\u0010$\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b(\u0010 R\u001a\u0010'\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\u001e\u001a\u0004\b&\u0010 R\u001a\u0010(\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b'\u0010 R\u001a\u0010)\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010 R\u001a\u0010,\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b+\u0010 R\u001a\u0010+\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b,\u0010 R\u001a\u0010-\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b-\u0010 R\u001a\u0010*\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b)\u0010 "}, d2 = {"Landroidx/compose/material3/Typography;", "", "Landroidx/compose/ui/text/TextStyle;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "p11", "p12", "p13", "p14", "<init>", "(Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;Landroidx/compose/ui/text/TextStyle;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Landroidx/compose/ui/text/TextStyle;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/TextStyle;", "IsEnabledMessage", "IsEnabledMessageCompanion", "FlutterError", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ArtificialStackFrames"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Typography {
    private final TextStyle ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TextStyle IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TextStyle ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextStyle ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TextStyle FlutterError;
    private final TextStyle Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextStyle ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextStyle ToggleMessageCompanion;
    private final TextStyle WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final TextStyle WakelockPlusApiCompanioncodec2;

    private Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15) {
        this.ColorUtils = textStyle;
        this.ColorUtilsCompanion = textStyle2;
        this.WakelockPlusApiCompanion = textStyle3;
        this.Messages_gKt = textStyle4;
        this.ToggleMessage = textStyle5;
        this.ToggleMessageCompanion = textStyle6;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = textStyle7;
        this.ArtificialStackFrames = textStyle8;
        this.WakelockPlusApiCodec = textStyle9;
        this.IsEnabledMessage = textStyle10;
        this.IsEnabledMessageCompanion = textStyle11;
        this.FlutterError = textStyle12;
        this.WakelockPlusApi = textStyle13;
        this.WakelockPlusApiCompanioncodec2 = textStyle14;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = textStyle15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Typography(TextStyle textStyle, TextStyle textStyle2, TextStyle textStyle3, TextStyle textStyle4, TextStyle textStyle5, TextStyle textStyle6, TextStyle textStyle7, TextStyle textStyle8, TextStyle textStyle9, TextStyle textStyle10, TextStyle textStyle11, TextStyle textStyle12, TextStyle textStyle13, TextStyle textStyle14, TextStyle textStyle15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        TextStyle textStyleFlutterError;
        TextStyle textStyleColorUtils;
        TextStyle textStyleWakelockPlusApiCompanion;
        TextStyle textStyleToggleMessageCompanion;
        TextStyle textStyleWakelockPlusApi;
        TextStyle textStyleToggleMessage;
        TextStyle textStyleWakelockPlusApiCompanionExternalSyntheticLambda0;
        TextStyle textStyleWakelockPlusApiCodec;
        TextStyle textStyleArtificialStackFrames;
        TextStyle textStyleIsEnabledMessageCompanion;
        TextStyle textStyleColorUtilsCompanion;
        TextStyle textStyleIsEnabledMessage;
        TextStyle textStyleMessages_gKt;
        TextStyle textStyleWakelockPlusApiCompanioncodec2;
        TextStyle textStyleWakelockPlusApiCompanionExternalSyntheticLambda1;
        if ((i & 1) != 0) {
            TypographyTokens typographyTokens = TypographyTokens.INSTANCE;
            textStyleFlutterError = TypographyTokens.FlutterError();
        } else {
            textStyleFlutterError = textStyle;
        }
        if ((i & 2) != 0) {
            TypographyTokens typographyTokens2 = TypographyTokens.INSTANCE;
            textStyleColorUtils = TypographyTokens.ColorUtils();
        } else {
            textStyleColorUtils = textStyle2;
        }
        if ((i & 4) != 0) {
            TypographyTokens typographyTokens3 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApiCompanion = TypographyTokens.WakelockPlusApiCompanion();
        } else {
            textStyleWakelockPlusApiCompanion = textStyle3;
        }
        if ((i & 8) != 0) {
            TypographyTokens typographyTokens4 = TypographyTokens.INSTANCE;
            textStyleToggleMessageCompanion = TypographyTokens.ToggleMessageCompanion();
        } else {
            textStyleToggleMessageCompanion = textStyle4;
        }
        if ((i & 16) != 0) {
            TypographyTokens typographyTokens5 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApi = TypographyTokens.WakelockPlusApi();
        } else {
            textStyleWakelockPlusApi = textStyle5;
        }
        if ((i & 32) != 0) {
            TypographyTokens typographyTokens6 = TypographyTokens.INSTANCE;
            textStyleToggleMessage = TypographyTokens.ToggleMessage();
        } else {
            textStyleToggleMessage = textStyle6;
        }
        if ((i & 64) != 0) {
            TypographyTokens typographyTokens7 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApiCompanionExternalSyntheticLambda0 = TypographyTokens.WakelockPlusApiCompanionExternalSyntheticLambda0();
        } else {
            textStyleWakelockPlusApiCompanionExternalSyntheticLambda0 = textStyle7;
        }
        if ((i & 128) != 0) {
            TypographyTokens typographyTokens8 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApiCodec = TypographyTokens.WakelockPlusApiCodec();
        } else {
            textStyleWakelockPlusApiCodec = textStyle8;
        }
        if ((i & 256) != 0) {
            TypographyTokens typographyTokens9 = TypographyTokens.INSTANCE;
            textStyleArtificialStackFrames = TypographyTokens.ArtificialStackFrames();
        } else {
            textStyleArtificialStackFrames = textStyle9;
        }
        if ((i & 512) != 0) {
            TypographyTokens typographyTokens10 = TypographyTokens.INSTANCE;
            textStyleIsEnabledMessageCompanion = TypographyTokens.IsEnabledMessageCompanion();
        } else {
            textStyleIsEnabledMessageCompanion = textStyle10;
        }
        if ((i & 1024) != 0) {
            TypographyTokens typographyTokens11 = TypographyTokens.INSTANCE;
            textStyleColorUtilsCompanion = TypographyTokens.ColorUtilsCompanion();
        } else {
            textStyleColorUtilsCompanion = textStyle11;
        }
        if ((i & 2048) != 0) {
            TypographyTokens typographyTokens12 = TypographyTokens.INSTANCE;
            textStyleIsEnabledMessage = TypographyTokens.IsEnabledMessage();
        } else {
            textStyleIsEnabledMessage = textStyle12;
        }
        if ((i & 4096) != 0) {
            TypographyTokens typographyTokens13 = TypographyTokens.INSTANCE;
            textStyleMessages_gKt = TypographyTokens.Messages_gKt();
        } else {
            textStyleMessages_gKt = textStyle13;
        }
        if ((i & 8192) != 0) {
            TypographyTokens typographyTokens14 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApiCompanioncodec2 = TypographyTokens.WakelockPlusApiCompanioncodec2();
        } else {
            textStyleWakelockPlusApiCompanioncodec2 = textStyle14;
        }
        if ((i & 16384) != 0) {
            TypographyTokens typographyTokens15 = TypographyTokens.INSTANCE;
            textStyleWakelockPlusApiCompanionExternalSyntheticLambda1 = TypographyTokens.WakelockPlusApiCompanionExternalSyntheticLambda1();
        } else {
            textStyleWakelockPlusApiCompanionExternalSyntheticLambda1 = textStyle15;
        }
        this(textStyleFlutterError, textStyleColorUtils, textStyleWakelockPlusApiCompanion, textStyleToggleMessageCompanion, textStyleWakelockPlusApi, textStyleToggleMessage, textStyleWakelockPlusApiCompanionExternalSyntheticLambda0, textStyleWakelockPlusApiCodec, textStyleArtificialStackFrames, textStyleIsEnabledMessageCompanion, textStyleColorUtilsCompanion, textStyleIsEnabledMessage, textStyleMessages_gKt, textStyleWakelockPlusApiCompanioncodec2, textStyleWakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Typography)) {
            return false;
        }
        Typography typography = (Typography) p0;
        return Intrinsics.areEqual(this.ColorUtils, typography.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, typography.ColorUtilsCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanion, typography.WakelockPlusApiCompanion) && Intrinsics.areEqual(this.Messages_gKt, typography.Messages_gKt) && Intrinsics.areEqual(this.ToggleMessage, typography.ToggleMessage) && Intrinsics.areEqual(this.ToggleMessageCompanion, typography.ToggleMessageCompanion) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda0, typography.WakelockPlusApiCompanionExternalSyntheticLambda0) && Intrinsics.areEqual(this.ArtificialStackFrames, typography.ArtificialStackFrames) && Intrinsics.areEqual(this.WakelockPlusApiCodec, typography.WakelockPlusApiCodec) && Intrinsics.areEqual(this.IsEnabledMessage, typography.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, typography.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, typography.FlutterError) && Intrinsics.areEqual(this.WakelockPlusApi, typography.WakelockPlusApi) && Intrinsics.areEqual(this.WakelockPlusApiCompanioncodec2, typography.WakelockPlusApiCompanioncodec2) && Intrinsics.areEqual(this.WakelockPlusApiCompanionExternalSyntheticLambda1, typography.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        int iHashCode3 = this.WakelockPlusApiCompanion.hashCode();
        int iHashCode4 = this.Messages_gKt.hashCode();
        int iHashCode5 = this.ToggleMessage.hashCode();
        int iHashCode6 = this.ToggleMessageCompanion.hashCode();
        int iHashCode7 = this.WakelockPlusApiCompanionExternalSyntheticLambda0.hashCode();
        int iHashCode8 = this.ArtificialStackFrames.hashCode();
        int iHashCode9 = this.WakelockPlusApiCodec.hashCode();
        int iHashCode10 = this.IsEnabledMessage.hashCode();
        int iHashCode11 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode12 = this.FlutterError.hashCode();
        int iHashCode13 = this.WakelockPlusApi.hashCode();
        return (((((((((((((((((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + this.WakelockPlusApiCompanioncodec2.hashCode()) * 31) + this.WakelockPlusApiCompanionExternalSyntheticLambda1.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Typography(displayLarge=");
        sb.append(this.ColorUtils);
        sb.append(", displayMedium=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(",displaySmall=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", headlineLarge=");
        sb.append(this.Messages_gKt);
        sb.append(", headlineMedium=");
        sb.append(this.ToggleMessage);
        sb.append(", headlineSmall=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", titleLarge=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        sb.append(", titleMedium=");
        sb.append(this.ArtificialStackFrames);
        sb.append(", titleSmall=");
        sb.append(this.WakelockPlusApiCodec);
        sb.append(", bodyLarge=");
        sb.append(this.IsEnabledMessage);
        sb.append(", bodyMedium=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", bodySmall=");
        sb.append(this.FlutterError);
        sb.append(", labelLarge=");
        sb.append(this.WakelockPlusApi);
        sb.append(", labelMedium=");
        sb.append(this.WakelockPlusApiCompanioncodec2);
        sb.append(", labelSmall=");
        sb.append(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final TextStyle getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final TextStyle getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final TextStyle getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final TextStyle getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final TextStyle getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final TextStyle getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final TextStyle getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final TextStyle getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final TextStyle getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final TextStyle getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextStyle getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextStyle getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final TextStyle getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final TextStyle getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final TextStyle getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public Typography() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }
}
