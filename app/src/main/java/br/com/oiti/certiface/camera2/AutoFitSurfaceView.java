package br.com.oiti.certiface.camera2;

import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/oiti/certiface/camera2/AutoFitSurfaceView;", "Landroid/view/SurfaceView;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "p0", "p1", "", "onMeasure", "(II)V", "width", "height", "setAspectRatio", "", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "Companion"}, k = 1, mv = {1, 4, 2})
public final class AutoFitSurfaceView extends SurfaceView {
    private static final String FlutterError = "AutoFitSurfaceView";
    private float ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoFitSurfaceView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public final void setAspectRatio(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Size cannot be negative".toString());
        }
        this.ColorUtilsCompanion = width / height;
        getHolder().setFixedSize(width, height);
        requestLayout();
    }

    @Override // android.view.SurfaceView, android.view.View
    protected final void onMeasure(int p0, int p1) {
        super.onMeasure(p0, p1);
        int size = View.MeasureSpec.getSize(p0);
        int size2 = View.MeasureSpec.getSize(p1);
        float f = this.ColorUtilsCompanion;
        if (f != 0.0f) {
            if (size <= size2) {
                f = 1.0f / f;
            }
            float f2 = size;
            float f3 = size2 * f;
            if (f2 < f3) {
                size = MathKt.roundToInt(f3);
            } else {
                size2 = MathKt.roundToInt(f2 / f);
            }
        }
        setMeasuredDimension(size, size2);
    }
}
