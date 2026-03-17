package androidx.compose.ui.text;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\t8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0016\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u0012R\u0016\u0010\u0019\u001a\u00020\u00048\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001eR\u001a\u0010\u001f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u0018\u0010\u0012R\u0016\u0010 \u001a\u00020\u00048\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\u0018\u0010\u001aR\u0016\u0010\"\u001a\u00020\t8\u0007@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b!\u0010\u0017"}, d2 = {"Landroidx/compose/ui/text/ParagraphInfo;", "", "Landroidx/compose/ui/text/Paragraph;", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "p6", "<init>", "(Landroidx/compose/ui/text/Paragraph;IIIIFF)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion", "FlutterError", "I", "ColorUtils", "ToggleMessageCompanion", "Landroidx/compose/ui/text/Paragraph;", "()Landroidx/compose/ui/text/Paragraph;", "IsEnabledMessageCompanion", "ToggleMessage", "WakelockPlusApi", "WakelockPlusApiCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ParagraphInfo {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    float ColorUtilsCompanion;
    public final int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Paragraph ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    float WakelockPlusApiCompanion;

    public ParagraphInfo(Paragraph paragraph, int i, int i2, int i3, int i4, float f, float f2) {
        this.ColorUtils = paragraph;
        this.IsEnabledMessageCompanion = i;
        this.IsEnabledMessage = i2;
        this.ToggleMessage = i3;
        this.FlutterError = i4;
        this.WakelockPlusApiCompanion = f;
        this.ColorUtilsCompanion = f2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(this.WakelockPlusApiCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion) * 31) + this.IsEnabledMessage) * 31) + this.ToggleMessage) * 31) + this.FlutterError) * 31) + Float.floatToIntBits(this.WakelockPlusApiCompanion)) * 31) + Float.floatToIntBits(this.ColorUtilsCompanion);
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final int getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Paragraph getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final int getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof ParagraphInfo)) {
            return false;
        }
        ParagraphInfo paragraphInfo = (ParagraphInfo) p0;
        return Intrinsics.areEqual(this.ColorUtils, paragraphInfo.ColorUtils) && this.IsEnabledMessageCompanion == paragraphInfo.IsEnabledMessageCompanion && this.IsEnabledMessage == paragraphInfo.IsEnabledMessage && this.ToggleMessage == paragraphInfo.ToggleMessage && this.FlutterError == paragraphInfo.FlutterError && Float.compare(this.WakelockPlusApiCompanion, paragraphInfo.WakelockPlusApiCompanion) == 0 && Float.compare(this.ColorUtilsCompanion, paragraphInfo.ColorUtilsCompanion) == 0;
    }
}
