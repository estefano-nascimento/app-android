package androidx.compose.ui.graphics.painter;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\u0011\u0010\u001b\u001a\u00020\u00188\u0006¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u001d8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001e\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/graphics/painter/BrushPainter;", "Landroidx/compose/ui/graphics/painter/Painter;", "", "p0", "", "ColorUtils", "(F)Z", "Landroidx/compose/ui/graphics/ColorFilter;", "FlutterError", "(Landroidx/compose/ui/graphics/ColorFilter;)Z", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/ui/graphics/Brush;", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "IsEnabledMessage", "Landroidx/compose/ui/graphics/ColorFilter;", "Landroidx/compose/ui/geometry/Size;", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BrushPainter extends Painter {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ColorFilter FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Brush IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private float IsEnabledMessageCompanion;

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long IsEnabledMessageCompanion() {
        return this.IsEnabledMessage.getIsEnabledMessage();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final void IsEnabledMessageCompanion(DrawScope drawScope) {
        DrawScope.CC.IsEnabledMessageCompanion(drawScope, this.IsEnabledMessage, 0L, 0L, this.IsEnabledMessageCompanion, (DrawStyle) null, this.FlutterError, 0, 86);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        return (p0 instanceof BrushPainter) && Intrinsics.areEqual(this.IsEnabledMessage, ((BrushPainter) p0).IsEnabledMessage);
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushPainter(brush=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final boolean FlutterError(ColorFilter p0) {
        this.FlutterError = p0;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    protected final boolean ColorUtils(float p0) {
        this.IsEnabledMessageCompanion = p0;
        return true;
    }
}
