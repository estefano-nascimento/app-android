package androidx.compose.ui.draganddrop;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B0\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R%\u0010\u0013\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0002\b\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/draganddrop/ComposeDragShadowBuilder;", "Landroid/view/View$DragShadowBuilder;", "Landroidx/compose/ui/unit/Density;", "p0", "Landroidx/compose/ui/geometry/Size;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "Lkotlin/ExtensionFunctionType;", "p2", "<init>", "(Landroidx/compose/ui/unit/Density;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/Canvas;", "onDrawShadow", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Point;", "onProvideShadowMetrics", "(Landroid/graphics/Point;Landroid/graphics/Point;)V", "IsEnabledMessageCompanion", "J", "ColorUtils", "FlutterError", "Landroidx/compose/ui/unit/Density;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ComposeDragShadowBuilder extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<DrawScope, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Density ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX WARN: Multi-variable type inference failed */
    private ComposeDragShadowBuilder(Density density, long j, Function1<? super DrawScope, Unit> function1) {
        this.ColorUtilsCompanion = density;
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = function1;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point p0, Point p1) {
        Density density = this.ColorUtilsCompanion;
        p0.set(density.ColorUtils(density.ColorUtilsCompanion(Size.IsEnabledMessage(this.ColorUtils))), density.ColorUtils(density.ColorUtilsCompanion(Size.FlutterError(this.ColorUtils))));
        p1.set(p0.x / 2, p0.y / 2);
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas p0) {
        CanvasDrawScope canvasDrawScope = new CanvasDrawScope();
        Density density = this.ColorUtilsCompanion;
        long j = this.ColorUtils;
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        androidx.compose.ui.graphics.Canvas canvasFlutterError = AndroidCanvas_androidKt.FlutterError(p0);
        Function1<DrawScope, Unit> function1 = this.IsEnabledMessageCompanion;
        CanvasDrawScope.DrawParams drawParamsFlutterError = canvasDrawScope.getIsEnabledMessageCompanion();
        Density density2 = drawParamsFlutterError.IsEnabledMessage;
        LayoutDirection layoutDirection2 = drawParamsFlutterError.IsEnabledMessageCompanion;
        androidx.compose.ui.graphics.Canvas canvas = drawParamsFlutterError.ColorUtils;
        long j2 = drawParamsFlutterError.ColorUtilsCompanion;
        CanvasDrawScope.DrawParams drawParamsFlutterError2 = canvasDrawScope.getIsEnabledMessageCompanion();
        drawParamsFlutterError2.IsEnabledMessage = density;
        drawParamsFlutterError2.IsEnabledMessageCompanion = layoutDirection;
        drawParamsFlutterError2.ColorUtils = canvasFlutterError;
        drawParamsFlutterError2.ColorUtilsCompanion = j;
        canvasFlutterError.IsEnabledMessage();
        function1.invoke(canvasDrawScope);
        canvasFlutterError.ColorUtilsCompanion();
        CanvasDrawScope.DrawParams drawParamsFlutterError3 = canvasDrawScope.getIsEnabledMessageCompanion();
        drawParamsFlutterError3.IsEnabledMessage = density2;
        drawParamsFlutterError3.IsEnabledMessageCompanion = layoutDirection2;
        drawParamsFlutterError3.ColorUtils = canvas;
        drawParamsFlutterError3.ColorUtilsCompanion = j2;
    }

    public /* synthetic */ ComposeDragShadowBuilder(Density density, long j, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(density, j, function1);
    }
}
