package androidx.compose.ui.graphics.drawscope;

import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001R$\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R$\u0010\u0006\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\n\"\u0004\b\u000b\u0010\fR$\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r8W@WX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u000b\u0010\u000fR\u001f\u0010\u0013\u001a\u00020\u00108'@'X¦\u000eø\u0001\u0000¢\u0006\f\u001a\u0004\b\b\u0010\u0011\"\u0004\b\u0006\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00148'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015ø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawContext;", "", "Landroidx/compose/ui/graphics/Canvas;", "p0", "IsEnabledMessageCompanion", "()Landroidx/compose/ui/graphics/Canvas;", "FlutterError", "(Landroidx/compose/ui/graphics/Canvas;)V", "ColorUtils", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "ColorUtilsCompanion", "(Landroidx/compose/ui/unit/Density;)V", "Landroidx/compose/ui/unit/LayoutDirection;", "()Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/geometry/Size;", "()J", "(J)V", "IsEnabledMessage", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "()Landroidx/compose/ui/graphics/drawscope/DrawTransform;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface DrawContext {
    long ColorUtils();

    LayoutDirection ColorUtilsCompanion();

    void ColorUtilsCompanion(Density density);

    void ColorUtilsCompanion(LayoutDirection layoutDirection);

    Density FlutterError();

    void FlutterError(long j);

    void FlutterError(Canvas canvas);

    DrawTransform IsEnabledMessage();

    Canvas IsEnabledMessageCompanion();
}
