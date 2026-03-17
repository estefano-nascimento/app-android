package androidx.compose.material;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.util.MathHelpersKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/material/FractionalThreshold;", "Landroidx/compose/material/ThresholdConfig;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "p1", "ColorUtils", "(Landroidx/compose/ui/unit/Density;FF)F", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FractionalThreshold implements ThresholdConfig {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    @Override // androidx.compose.material.ThresholdConfig
    public final float ColorUtils(Density density, float f, float f2) {
        return MathHelpersKt.FlutterError(f, f2, this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FractionalThreshold(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.IsEnabledMessage);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof FractionalThreshold) && Float.compare(this.IsEnabledMessage, ((FractionalThreshold) p0).IsEnabledMessage) == 0;
    }
}
