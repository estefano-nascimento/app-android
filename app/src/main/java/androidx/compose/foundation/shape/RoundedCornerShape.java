package androidx.compose.foundation.shape;

import androidx.compose.ui.geometry.CornerRadius;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.LayoutDirection;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJB\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u0011H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001a\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/shape/RoundedCornerShape;", "Landroidx/compose/foundation/shape/CornerBasedShape;", "Landroidx/compose/foundation/shape/CornerSize;", "p0", "p1", "p2", "p3", "<init>", "(Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;Landroidx/compose/foundation/shape/CornerSize;)V", "Landroidx/compose/ui/geometry/Size;", "", "p4", "Landroidx/compose/ui/unit/LayoutDirection;", "p5", "Landroidx/compose/ui/graphics/Outline;", "FlutterError", "(JFFFFLandroidx/compose/ui/unit/LayoutDirection;)Landroidx/compose/ui/graphics/Outline;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RoundedCornerShape extends CornerBasedShape {
    public RoundedCornerShape(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        super(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public final Outline FlutterError(long p0, float p1, float p2, float p3, float p4, LayoutDirection p5) {
        if (p1 + p2 + p3 + p4 == 0.0f) {
            return new Outline.Rectangle(SizeKt.FlutterError(p0));
        }
        Rect rectFlutterError = SizeKt.FlutterError(p0);
        float f = p5 == LayoutDirection.Ltr ? p1 : p2;
        long jColorUtilsCompanion = CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f)) & KeyboardMap.kValueMask));
        float f2 = p5 != LayoutDirection.Ltr ? p1 : p2;
        long jColorUtilsCompanion2 = CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & KeyboardMap.kValueMask));
        float f3 = p5 == LayoutDirection.Ltr ? p3 : p4;
        long jColorUtilsCompanion3 = CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & KeyboardMap.kValueMask));
        float f4 = p5 != LayoutDirection.Ltr ? p3 : p4;
        return new Outline.Rounded(RoundRectKt.ColorUtilsCompanion(rectFlutterError, jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, CornerRadius.ColorUtilsCompanion((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & KeyboardMap.kValueMask))));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RoundedCornerShape(topStart = ");
        sb.append(getColorUtilsCompanion());
        sb.append(", topEnd = ");
        sb.append(getFlutterError());
        sb.append(", bottomEnd = ");
        sb.append(getColorUtils());
        sb.append(", bottomStart = ");
        sb.append(getIsEnabledMessageCompanion());
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof RoundedCornerShape)) {
            return false;
        }
        RoundedCornerShape roundedCornerShape = (RoundedCornerShape) p0;
        return Intrinsics.areEqual(getColorUtilsCompanion(), roundedCornerShape.getColorUtilsCompanion()) && Intrinsics.areEqual(getFlutterError(), roundedCornerShape.getFlutterError()) && Intrinsics.areEqual(getColorUtils(), roundedCornerShape.getColorUtils()) && Intrinsics.areEqual(getIsEnabledMessageCompanion(), roundedCornerShape.getIsEnabledMessageCompanion());
    }

    public final int hashCode() {
        int iHashCode = getColorUtilsCompanion().hashCode();
        return (((((iHashCode * 31) + getFlutterError().hashCode()) * 31) + getColorUtils().hashCode()) * 31) + getIsEnabledMessageCompanion().hashCode();
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public final /* synthetic */ CornerBasedShape FlutterError(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        return new RoundedCornerShape(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }
}
