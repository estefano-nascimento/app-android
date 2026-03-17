package androidx.compose.material3.carousel;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u000f\u001a\u00020\f8\u0006¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0017\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\r\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000e"}, d2 = {"Landroidx/compose/material3/carousel/Keyline;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Z", "ColorUtils", "()Z", "FlutterError", "Messages_gKt", "()F", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class Keyline {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final float ToggleMessage;
    private final float ToggleMessageCompanion;

    public final String toString() {
        StringBuilder sb = new StringBuilder("Keyline(ToggleMessage=");
        sb.append(this.ToggleMessage);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ToggleMessageCompanion=");
        sb.append(this.ToggleMessageCompanion);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", ColorUtils=");
        sb.append(this.ColorUtils);
        sb.append(", IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    public final int hashCode() {
        return (((((((((((Float.floatToIntBits(this.ToggleMessage) * 31) + Float.floatToIntBits(this.FlutterError)) * 31) + Float.floatToIntBits(this.ToggleMessageCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion);
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getToggleMessage() {
        return this.ToggleMessage;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Keyline)) {
            return false;
        }
        Keyline keyline = (Keyline) p0;
        return Float.compare(this.ToggleMessage, keyline.ToggleMessage) == 0 && Float.compare(this.FlutterError, keyline.FlutterError) == 0 && Float.compare(this.ToggleMessageCompanion, keyline.ToggleMessageCompanion) == 0 && this.ColorUtilsCompanion == keyline.ColorUtilsCompanion && this.ColorUtils == keyline.ColorUtils && this.IsEnabledMessage == keyline.IsEnabledMessage && Float.compare(this.IsEnabledMessageCompanion, keyline.IsEnabledMessageCompanion) == 0;
    }
}
