package androidx.compose.material;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0015\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0016\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014"}, d2 = {"Landroidx/compose/material/Shapes;", "", "Landroidx/compose/foundation/shape/CornerBasedShape;", "p0", "p1", "p2", "<init>", "(Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Landroidx/compose/foundation/shape/CornerBasedShape;", "FlutterError", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Shapes {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CornerBasedShape IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CornerBasedShape IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CornerBasedShape ColorUtils;

    private Shapes(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3) {
        this.IsEnabledMessage = cornerBasedShape;
        this.ColorUtils = cornerBasedShape2;
        this.IsEnabledMessageCompanion = cornerBasedShape3;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Shapes)) {
            return false;
        }
        Shapes shapes = (Shapes) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, shapes.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, shapes.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, shapes.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        return (((iHashCode * 31) + this.ColorUtils.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shapes(small=");
        sb.append(this.IsEnabledMessage);
        sb.append(", medium=");
        sb.append(this.ColorUtils);
        sb.append(", large=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ Shapes(RoundedCornerShape roundedCornerShape, RoundedCornerShape roundedCornerShape2, RoundedCornerShape roundedCornerShape3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(4.0f)) : roundedCornerShape, (i & 2) != 0 ? RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(4.0f)) : roundedCornerShape2, (i & 4) != 0 ? RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(0.0f)) : roundedCornerShape3);
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final CornerBasedShape getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CornerBasedShape getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CornerBasedShape getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public Shapes() {
        this(null, null, null, 7, null);
    }
}
