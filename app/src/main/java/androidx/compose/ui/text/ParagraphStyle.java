package androidx.compose.ui.text;

import androidx.compose.ui.text.style.Hyphens;
import androidx.compose.ui.text.style.LineBreak;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.TextUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0016\u0018\u00002\u00020\u0001Bi\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\u00020\u00108\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u001bR\u001d\u0010!\u001a\u00020\u000e8\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b!\u0010\u001bR\u001d\u0010$\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\b\u001c\u0010&R\u001c\u0010(\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b$\u0010+R\u001d\u0010.\u001a\u00020\u00028\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010\u001bR\u001d\u00100\u001a\u00020\u00048\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b/\u0010\u001bR\u001c\u0010-\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u00102R\u001c\u0010,\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b,\u00104\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/ParagraphStyle;", "", "Landroidx/compose/ui/text/style/TextAlign;", "p0", "Landroidx/compose/ui/text/style/TextDirection;", "p1", "Landroidx/compose/ui/unit/TextUnit;", "p2", "Landroidx/compose/ui/text/style/TextIndent;", "p3", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "p4", "Landroidx/compose/ui/text/style/LineHeightStyle;", "p5", "Landroidx/compose/ui/text/style/LineBreak;", "p6", "Landroidx/compose/ui/text/style/Hyphens;", "p7", "Landroidx/compose/ui/text/style/TextMotion;", "p8", "<init>", "(IIJLandroidx/compose/ui/text/style/TextIndent;Landroidx/compose/ui/text/PlatformParagraphStyle;Landroidx/compose/ui/text/style/LineHeightStyle;IILandroidx/compose/ui/text/style/TextMotion;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/text/ParagraphStyle;)Landroidx/compose/ui/text/ParagraphStyle;", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "ColorUtils", "ColorUtilsCompanion", "J", "()J", "Landroidx/compose/ui/text/style/LineHeightStyle;", "IsEnabledMessage", "()Landroidx/compose/ui/text/style/LineHeightStyle;", "Landroidx/compose/ui/text/PlatformParagraphStyle;", "()Landroidx/compose/ui/text/PlatformParagraphStyle;", "WakelockPlusApi", "Messages_gKt", "ToggleMessageCompanion", "ToggleMessage", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/style/TextIndent;", "()Landroidx/compose/ui/text/style/TextIndent;", "Landroidx/compose/ui/text/style/TextMotion;", "()Landroidx/compose/ui/text/style/TextMotion;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ParagraphStyle {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final LineHeightStyle IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PlatformParagraphStyle IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextMotion WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final int ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextIndent Messages_gKt;

    private ParagraphStyle(int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion) {
        this.ToggleMessageCompanion = i;
        this.WakelockPlusApiCompanion = i2;
        this.ColorUtilsCompanion = j;
        this.Messages_gKt = textIndent;
        this.IsEnabledMessageCompanion = platformParagraphStyle;
        this.IsEnabledMessage = lineHeightStyle;
        this.FlutterError = i3;
        this.ColorUtils = i4;
        this.WakelockPlusApi = textMotion;
        TextUnit.Companion companion = TextUnit.INSTANCE;
        if (TextUnit.FlutterError(j, TextUnit.Companion.FlutterError()) || TextUnit.IsEnabledMessage(j) >= 0.0f) {
            return;
        }
        StringBuilder sb = new StringBuilder("lineHeight can't be negative (");
        sb.append(TextUnit.IsEnabledMessage(j));
        sb.append(')');
        throw new IllegalStateException(sb.toString().toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ParagraphStyle(int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int iToggleMessageCompanion;
        int iToggleMessageCompanion2;
        long jFlutterError;
        int iIsEnabledMessageCompanion;
        int iColorUtils;
        if ((i5 & 1) != 0) {
            TextAlign.Companion companion = TextAlign.INSTANCE;
            iToggleMessageCompanion = TextAlign.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion = i;
        }
        if ((i5 & 2) != 0) {
            TextDirection.Companion companion2 = TextDirection.INSTANCE;
            iToggleMessageCompanion2 = TextDirection.Companion.ToggleMessageCompanion();
        } else {
            iToggleMessageCompanion2 = i2;
        }
        if ((i5 & 4) != 0) {
            TextUnit.Companion companion3 = TextUnit.INSTANCE;
            jFlutterError = TextUnit.Companion.FlutterError();
        } else {
            jFlutterError = j;
        }
        TextIndent textIndent2 = (i5 & 8) != 0 ? null : textIndent;
        PlatformParagraphStyle platformParagraphStyle2 = (i5 & 16) != 0 ? null : platformParagraphStyle;
        LineHeightStyle lineHeightStyle2 = (i5 & 32) != 0 ? null : lineHeightStyle;
        if ((i5 & 64) != 0) {
            LineBreak.Companion companion4 = LineBreak.INSTANCE;
            iIsEnabledMessageCompanion = LineBreak.Companion.IsEnabledMessageCompanion();
        } else {
            iIsEnabledMessageCompanion = i3;
        }
        if ((i5 & 128) != 0) {
            Hyphens.Companion companion5 = Hyphens.INSTANCE;
            iColorUtils = Hyphens.Companion.ColorUtils();
        } else {
            iColorUtils = i4;
        }
        this(iToggleMessageCompanion, iToggleMessageCompanion2, jFlutterError, textIndent2, platformParagraphStyle2, lineHeightStyle2, iIsEnabledMessageCompanion, iColorUtils, (i5 & 256) == 0 ? textMotion : null, null);
    }

    public final ParagraphStyle IsEnabledMessageCompanion(ParagraphStyle p0) {
        return p0 == null ? this : ParagraphStyleKt.IsEnabledMessageCompanion(this, p0.ToggleMessageCompanion, p0.WakelockPlusApiCompanion, p0.ColorUtilsCompanion, p0.Messages_gKt, p0.IsEnabledMessageCompanion, p0.IsEnabledMessage, p0.FlutterError, p0.ColorUtils, p0.WakelockPlusApi);
    }

    public static /* synthetic */ ParagraphStyle ColorUtils(ParagraphStyle paragraphStyle, int i) {
        return new ParagraphStyle(paragraphStyle.ToggleMessageCompanion, i, paragraphStyle.ColorUtilsCompanion, paragraphStyle.Messages_gKt, paragraphStyle.IsEnabledMessageCompanion, paragraphStyle.IsEnabledMessage, paragraphStyle.FlutterError, paragraphStyle.ColorUtils, paragraphStyle.WakelockPlusApi, null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ParagraphStyle)) {
            return false;
        }
        ParagraphStyle paragraphStyle = (ParagraphStyle) p0;
        return TextAlign.FlutterError(this.ToggleMessageCompanion, paragraphStyle.ToggleMessageCompanion) && TextDirection.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, paragraphStyle.WakelockPlusApiCompanion) && TextUnit.FlutterError(this.ColorUtilsCompanion, paragraphStyle.ColorUtilsCompanion) && Intrinsics.areEqual(this.Messages_gKt, paragraphStyle.Messages_gKt) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, paragraphStyle.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.IsEnabledMessage, paragraphStyle.IsEnabledMessage) && LineBreak.FlutterError(this.FlutterError, paragraphStyle.FlutterError) && Hyphens.FlutterError(this.ColorUtils, paragraphStyle.ColorUtils) && Intrinsics.areEqual(this.WakelockPlusApi, paragraphStyle.WakelockPlusApi);
    }

    public final int hashCode() {
        int iColorUtils = TextAlign.ColorUtils(this.ToggleMessageCompanion);
        int iColorUtilsCompanion = TextDirection.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
        int iToggleMessageCompanion = TextUnit.ToggleMessageCompanion(this.ColorUtilsCompanion);
        TextIndent textIndent = this.Messages_gKt;
        int iHashCode = textIndent != null ? textIndent.hashCode() : 0;
        PlatformParagraphStyle platformParagraphStyle = this.IsEnabledMessageCompanion;
        int iHashCode2 = platformParagraphStyle != null ? platformParagraphStyle.hashCode() : 0;
        LineHeightStyle lineHeightStyle = this.IsEnabledMessage;
        int iHashCode3 = lineHeightStyle != null ? lineHeightStyle.hashCode() : 0;
        int iFlutterError = LineBreak.FlutterError(this.FlutterError);
        int iIsEnabledMessage = Hyphens.IsEnabledMessage(this.ColorUtils);
        TextMotion textMotion = this.WakelockPlusApi;
        return (((((((((((((((iColorUtils * 31) + iColorUtilsCompanion) * 31) + iToggleMessageCompanion) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iFlutterError) * 31) + iIsEnabledMessage) * 31) + (textMotion != null ? textMotion.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphStyle(textAlign=");
        sb.append((Object) TextAlign.IsEnabledMessage(this.ToggleMessageCompanion));
        sb.append(", textDirection=");
        sb.append((Object) TextDirection.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion));
        sb.append(", lineHeight=");
        sb.append((Object) TextUnit.WakelockPlusApiCompanion(this.ColorUtilsCompanion));
        sb.append(", textIndent=");
        sb.append(this.Messages_gKt);
        sb.append(", platformStyle=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", lineHeightStyle=");
        sb.append(this.IsEnabledMessage);
        sb.append(", lineBreak=");
        sb.append((Object) LineBreak.ToggleMessageCompanion(this.FlutterError));
        sb.append(", hyphens=");
        sb.append((Object) Hyphens.ColorUtils(this.ColorUtils));
        sb.append(", textMotion=");
        sb.append(this.WakelockPlusApi);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final TextMotion getWakelockPlusApi() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final TextIndent getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final int getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final PlatformParagraphStyle getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final LineHeightStyle getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final long getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ ParagraphStyle(int i, int i2, long j, TextIndent textIndent, PlatformParagraphStyle platformParagraphStyle, LineHeightStyle lineHeightStyle, int i3, int i4, TextMotion textMotion, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, j, textIndent, platformParagraphStyle, lineHeightStyle, i3, i4, textMotion);
    }
}
