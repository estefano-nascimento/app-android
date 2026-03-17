package androidx.compose.ui.unit;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\f8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/unit/DpRect;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Dp;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage", "FlutterError", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class DpRect {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;

    public final String toString() {
        StringBuilder sb = new StringBuilder("DpRect(IsEnabledMessageCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.IsEnabledMessageCompanion));
        sb.append(", ColorUtilsCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(", FlutterError=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.FlutterError));
        sb.append(", ColorUtils=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtils));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((Dp.IsEnabledMessage(this.IsEnabledMessageCompanion) * 31) + Dp.IsEnabledMessage(this.ColorUtilsCompanion)) * 31) + Dp.IsEnabledMessage(this.FlutterError)) * 31) + Dp.IsEnabledMessage(this.ColorUtils);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof DpRect)) {
            return false;
        }
        DpRect dpRect = (DpRect) p0;
        return Dp.ColorUtils(this.IsEnabledMessageCompanion, dpRect.IsEnabledMessageCompanion) && Dp.ColorUtils(this.ColorUtilsCompanion, dpRect.ColorUtilsCompanion) && Dp.ColorUtils(this.FlutterError, dpRect.FlutterError) && Dp.ColorUtils(this.ColorUtils, dpRect.ColorUtils);
    }
}
