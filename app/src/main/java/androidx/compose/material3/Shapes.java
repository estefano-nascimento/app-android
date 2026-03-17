package androidx.compose.material3;

import androidx.compose.foundation.shape.CornerBasedShape;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0017\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0019\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001a\u0010\u0015\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001a\u0010\u0013\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016"}, d2 = {"Landroidx/compose/material3/Shapes;", "", "Landroidx/compose/foundation/shape/CornerBasedShape;", "p0", "p1", "p2", "p3", "p4", "<init>", "(Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Landroidx/compose/foundation/shape/CornerBasedShape;", "ColorUtilsCompanion", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "FlutterError", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Shapes {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CornerBasedShape IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CornerBasedShape ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final CornerBasedShape IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CornerBasedShape ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CornerBasedShape FlutterError;

    private Shapes(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5) {
        this.IsEnabledMessage = cornerBasedShape;
        this.IsEnabledMessageCompanion = cornerBasedShape2;
        this.ColorUtils = cornerBasedShape3;
        this.ColorUtilsCompanion = cornerBasedShape4;
        this.FlutterError = cornerBasedShape5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Shapes(CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, CornerBasedShape cornerBasedShape5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            ShapeDefaults shapeDefaults = ShapeDefaults.INSTANCE;
            cornerBasedShape = ShapeDefaults.ColorUtils();
        }
        if ((i & 2) != 0) {
            ShapeDefaults shapeDefaults2 = ShapeDefaults.INSTANCE;
            cornerBasedShape2 = ShapeDefaults.IsEnabledMessage();
        }
        CornerBasedShape cornerBasedShape6 = cornerBasedShape2;
        if ((i & 4) != 0) {
            ShapeDefaults shapeDefaults3 = ShapeDefaults.INSTANCE;
            cornerBasedShape3 = ShapeDefaults.FlutterError();
        }
        CornerBasedShape cornerBasedShape7 = cornerBasedShape3;
        if ((i & 8) != 0) {
            ShapeDefaults shapeDefaults4 = ShapeDefaults.INSTANCE;
            cornerBasedShape4 = ShapeDefaults.IsEnabledMessageCompanion();
        }
        CornerBasedShape cornerBasedShape8 = cornerBasedShape4;
        if ((i & 16) != 0) {
            ShapeDefaults shapeDefaults5 = ShapeDefaults.INSTANCE;
            cornerBasedShape5 = ShapeDefaults.ColorUtilsCompanion();
        }
        this(cornerBasedShape, cornerBasedShape6, cornerBasedShape7, cornerBasedShape8, cornerBasedShape5);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof Shapes)) {
            return false;
        }
        Shapes shapes = (Shapes) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, shapes.IsEnabledMessage) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, shapes.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtils, shapes.ColorUtils) && Intrinsics.areEqual(this.ColorUtilsCompanion, shapes.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, shapes.FlutterError);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessage.hashCode();
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode3 = this.ColorUtils.hashCode();
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.FlutterError.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shapes(extraSmall=");
        sb.append(this.IsEnabledMessage);
        sb.append(", small=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", medium=");
        sb.append(this.ColorUtils);
        sb.append(", large=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(", extraLarge=");
        sb.append(this.FlutterError);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final CornerBasedShape getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final CornerBasedShape getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final CornerBasedShape getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CornerBasedShape getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final CornerBasedShape getFlutterError() {
        return this.FlutterError;
    }

    public Shapes() {
        this(null, null, null, null, null, 31, null);
    }
}
