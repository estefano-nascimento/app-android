package androidx.compose.material;

import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathOperation;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J*\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00018\u0006¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/BottomAppBarCutoutShape;", "Landroidx/compose/ui/graphics/Shape;", "p0", "Landroidx/compose/material/FabPlacement;", "p1", "<init>", "(Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material/FabPlacement;)V", "Landroidx/compose/ui/geometry/Size;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/Density;", "p2", "Landroidx/compose/ui/graphics/Outline;", "IsEnabledMessageCompanion", "(JLandroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/unit/Density;)Landroidx/compose/ui/graphics/Outline;", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Shape;", "FlutterError", "ColorUtils", "Landroidx/compose/material/FabPlacement;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final /* data */ class BottomAppBarCutoutShape implements Shape {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FabPlacement IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Shape FlutterError;

    public BottomAppBarCutoutShape(Shape shape, FabPlacement fabPlacement) {
        this.FlutterError = shape;
        this.IsEnabledMessageCompanion = fabPlacement;
    }

    @Override // androidx.compose.ui.graphics.Shape
    public final Outline IsEnabledMessageCompanion(long p0, LayoutDirection p1, Density p2) {
        Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
        pathColorUtilsCompanion.ColorUtils(new Rect(0.0f, 0.0f, Size.IsEnabledMessage(p0), Size.FlutterError(p0)));
        Path pathColorUtilsCompanion2 = AndroidPath_androidKt.ColorUtilsCompanion();
        float fIsEnabledMessageCompanion = p2.IsEnabledMessageCompanion(AppBarKt.ColorUtilsCompanion);
        float f = fIsEnabledMessageCompanion * 2.0f;
        long jColorUtils = SizeKt.ColorUtils(this.IsEnabledMessageCompanion.getColorUtils() + f, this.IsEnabledMessageCompanion.getIsEnabledMessage() + f);
        float isEnabledMessageCompanion = this.IsEnabledMessageCompanion.getIsEnabledMessageCompanion() - fIsEnabledMessageCompanion;
        float fIsEnabledMessage = Size.IsEnabledMessage(jColorUtils);
        float fFlutterError = Size.FlutterError(jColorUtils) / 2.0f;
        OutlineKt.FlutterError(pathColorUtilsCompanion2, this.FlutterError.IsEnabledMessageCompanion(jColorUtils, p1, p2));
        pathColorUtilsCompanion2.IsEnabledMessageCompanion(OffsetKt.ColorUtils(isEnabledMessageCompanion, -fFlutterError));
        if (Intrinsics.areEqual(this.FlutterError, RoundedCornerShapeKt.ColorUtils())) {
            float fIsEnabledMessageCompanion2 = p2.IsEnabledMessageCompanion(AppBarKt.ColorUtils);
            float f2 = fIsEnabledMessage + isEnabledMessageCompanion;
            float f3 = -((float) Math.sqrt((fFlutterError * fFlutterError) - 0.0f));
            float f4 = fFlutterError + f3;
            float f5 = isEnabledMessageCompanion + f4;
            float f6 = f2 - f4;
            Pair<Float, Float> pairColorUtilsCompanion = AppBarKt.ColorUtilsCompanion(f3 - 1.0f, 0.0f, fFlutterError);
            float fFloatValue = pairColorUtilsCompanion.component1().floatValue() + fFlutterError;
            float fFloatValue2 = pairColorUtilsCompanion.component2().floatValue() - 0.0f;
            pathColorUtilsCompanion2.IsEnabledMessage(f5 - fIsEnabledMessageCompanion2, 0.0f);
            pathColorUtilsCompanion2.ColorUtils(f5 - 1.0f, 0.0f, isEnabledMessageCompanion + fFloatValue, fFloatValue2);
            pathColorUtilsCompanion2.ColorUtilsCompanion(f2 - fFloatValue, fFloatValue2);
            pathColorUtilsCompanion2.ColorUtils(1.0f + f6, 0.0f, fIsEnabledMessageCompanion2 + f6, 0.0f);
            pathColorUtilsCompanion2.ColorUtilsCompanion();
        }
        PathOperation.Companion companion = PathOperation.INSTANCE;
        pathColorUtilsCompanion2.ColorUtils(pathColorUtilsCompanion, pathColorUtilsCompanion2, PathOperation.Companion.FlutterError());
        return new Outline.Generic(pathColorUtilsCompanion2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BottomAppBarCutoutShape(FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (this.FlutterError.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof BottomAppBarCutoutShape)) {
            return false;
        }
        BottomAppBarCutoutShape bottomAppBarCutoutShape = (BottomAppBarCutoutShape) p0;
        return Intrinsics.areEqual(this.FlutterError, bottomAppBarCutoutShape.FlutterError) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, bottomAppBarCutoutShape.IsEnabledMessageCompanion);
    }
}
