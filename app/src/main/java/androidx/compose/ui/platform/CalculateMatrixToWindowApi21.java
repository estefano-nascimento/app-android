package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0002H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u001e\u0010\r\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\fH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ&\u0010\u0010\u001a\u00020\b*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0017\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0001¢\u0006\u0006\n\u0004\b\t\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/CalculateMatrixToWindowApi21;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "Landroidx/compose/ui/graphics/Matrix;", "p0", "<init>", "([FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/view/View;", "p1", "", "ColorUtilsCompanion", "(Landroid/view/View;[F)V", "FlutterError", "Landroid/graphics/Matrix;", "IsEnabledMessageCompanion", "([FLandroid/graphics/Matrix;)V", "", "ColorUtils", "([FFF)V", "", "[I", "[F"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CalculateMatrixToWindowApi21 implements CalculateMatrixToWindow {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float[] ColorUtils;
    private final int[] FlutterError;

    private CalculateMatrixToWindowApi21(float[] fArr) {
        this.ColorUtils = fArr;
        this.FlutterError = new int[2];
    }

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    public final void ColorUtilsCompanion(View p0, float[] p1) {
        Matrix.FlutterError(p1);
        FlutterError(p0, p1);
    }

    private final void FlutterError(View p0, float[] p1) {
        Object parent = p0.getParent();
        if (parent instanceof View) {
            FlutterError((View) parent, p1);
            ColorUtils(p1, -p0.getScrollX(), -p0.getScrollY());
            ColorUtils(p1, p0.getLeft(), p0.getTop());
        } else {
            p0.getLocationInWindow(this.FlutterError);
            ColorUtils(p1, -p0.getScrollX(), -p0.getScrollY());
            ColorUtils(p1, r0[0], r0[1]);
        }
        android.graphics.Matrix matrix = p0.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        IsEnabledMessageCompanion(p1, matrix);
    }

    private final void IsEnabledMessageCompanion(float[] fArr, android.graphics.Matrix matrix) {
        AndroidMatrixConversions_androidKt.FlutterError(this.ColorUtils, matrix);
        AndroidComposeView_androidKt.ColorUtilsCompanion(fArr, this.ColorUtils);
    }

    private final void ColorUtils(float[] fArr, float f, float f2) {
        AndroidComposeView_androidKt.IsEnabledMessageCompanion(fArr, f, f2, this.ColorUtils);
    }

    public /* synthetic */ CalculateMatrixToWindowApi21(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }
}
