package androidx.compose.material;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00020\u0011*\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/FixedThreshold;", "Landroidx/compose/material/ThresholdConfig;", "Landroidx/compose/ui/unit/Dp;", "p0", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/unit/Density;", "", "p1", "ColorUtils", "(Landroidx/compose/ui/unit/Density;FF)F", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class FixedThreshold implements ThresholdConfig {

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    private FixedThreshold(float f) {
        this.ColorUtilsCompanion = f;
    }

    @Override // androidx.compose.material.ThresholdConfig
    public final float ColorUtils(Density density, float f, float f2) {
        return f + (density.IsEnabledMessageCompanion(this.ColorUtilsCompanion) * Math.signum(f2 - f));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FixedThreshold(ColorUtilsCompanion=");
        sb.append((Object) Dp.ColorUtilsCompanion(this.ColorUtilsCompanion));
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return Dp.IsEnabledMessage(this.ColorUtilsCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof FixedThreshold) && Dp.ColorUtils(this.ColorUtilsCompanion, ((FixedThreshold) p0).ColorUtilsCompanion);
    }

    public /* synthetic */ FixedThreshold(float f, DefaultConstructorMarker defaultConstructorMarker) {
        this(f);
    }
}
