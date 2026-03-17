package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/platform/CalculateMatrixToWindowApi29;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "<init>", "()V", "Landroid/view/View;", "p0", "Landroidx/compose/ui/graphics/Matrix;", "p1", "", "ColorUtilsCompanion", "(Landroid/view/View;[F)V", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "ColorUtils", "", "IsEnabledMessage", "[I", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class CalculateMatrixToWindowApi29 implements CalculateMatrixToWindow {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Matrix ColorUtils = new Matrix();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final int[] FlutterError = new int[2];

    @Override // androidx.compose.ui.platform.CalculateMatrixToWindow
    public final void ColorUtilsCompanion(View p0, float[] p1) {
        this.ColorUtils.reset();
        p0.transformMatrixToGlobal(this.ColorUtils);
        ViewParent parent = p0.getParent();
        while (parent instanceof View) {
            p0 = parent;
            parent = p0.getParent();
        }
        p0.getLocationOnScreen(this.FlutterError);
        int[] iArr = this.FlutterError;
        int i = iArr[0];
        int i2 = iArr[1];
        p0.getLocationInWindow(iArr);
        int[] iArr2 = this.FlutterError;
        this.ColorUtils.postTranslate(iArr2[0] - i, iArr2[1] - i2);
        AndroidMatrixConversions_androidKt.FlutterError(p1, this.ColorUtils);
    }
}
