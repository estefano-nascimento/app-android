package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Size;
import androidx.camera.core.MeteringPointFactory;
import androidx.camera.core.impl.utils.Threads;

/* JADX INFO: loaded from: classes2.dex */
class PreviewViewMeteringPointFactory extends MeteringPointFactory {
    static final PointF IsEnabledMessage = new PointF(2.0f, 2.0f);
    private Matrix ColorUtilsCompanion;
    private final PreviewTransformation FlutterError;

    PreviewViewMeteringPointFactory(PreviewTransformation previewTransformation) {
        this.FlutterError = previewTransformation;
    }

    @Override // androidx.camera.core.MeteringPointFactory
    public final PointF IsEnabledMessage(float f, float f2) {
        float[] fArr = {f, f2};
        synchronized (this) {
            Matrix matrix = this.ColorUtilsCompanion;
            if (matrix == null) {
                return IsEnabledMessage;
            }
            matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }

    final void ColorUtilsCompanion(Size size, int i) {
        Threads.FlutterError();
        synchronized (this) {
            if (size.getWidth() != 0 && size.getHeight() != 0) {
                this.ColorUtilsCompanion = this.FlutterError.FlutterError(size, i);
                return;
            }
            this.ColorUtilsCompanion = null;
        }
    }
}
