package androidx.compose.material.ripple;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015R\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015"}, d2 = {"Landroidx/compose/material/ripple/RippleAlpha;", "", "", "p0", "p1", "p2", "p3", "<init>", "(FFFF)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "FlutterError", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RippleAlpha {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    public RippleAlpha(float f, float f2, float f3, float f4) {
        this.FlutterError = f;
        this.ColorUtils = f2;
        this.IsEnabledMessageCompanion = f3;
        this.IsEnabledMessage = f4;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RippleAlpha)) {
            return false;
        }
        RippleAlpha rippleAlpha = (RippleAlpha) p0;
        return this.FlutterError == rippleAlpha.FlutterError && this.ColorUtils == rippleAlpha.ColorUtils && this.IsEnabledMessageCompanion == rippleAlpha.IsEnabledMessageCompanion && this.IsEnabledMessage == rippleAlpha.IsEnabledMessage;
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.FlutterError);
        int iFloatToIntBits2 = Float.floatToIntBits(this.ColorUtils);
        return (((((iFloatToIntBits * 31) + iFloatToIntBits2) * 31) + Float.floatToIntBits(this.IsEnabledMessageCompanion)) * 31) + Float.floatToIntBits(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb.append(this.FlutterError);
        sb.append(", focusedAlpha=");
        sb.append(this.ColorUtils);
        sb.append(", hoveredAlpha=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", pressedAlpha=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final float getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getFlutterError() {
        return this.FlutterError;
    }
}
