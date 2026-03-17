package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;

/* JADX INFO: loaded from: classes6.dex */
public class TransformUtils {
    public static final RectF ColorUtilsCompanion = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    private TransformUtils() {
    }

    public static int IsEnabledMessage(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        StringBuilder sb = new StringBuilder("Unexpected rotation value ");
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    public static boolean IsEnabledMessageCompanion(int i) {
        if (i == 90 || i == 270) {
            return true;
        }
        if (i == 0 || i == 180) {
            return false;
        }
        StringBuilder sb = new StringBuilder("Invalid rotation degrees: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }

    public static boolean IsEnabledMessageCompanion(Size size, Size size2) {
        float width = size.getWidth() / size.getHeight();
        return width >= (((float) size2.getWidth()) - 1.0f) / (((float) size2.getHeight()) + 1.0f) && (((float) size2.getWidth()) + 1.0f) / (((float) size2.getHeight()) - 1.0f) >= width;
    }

    public static Matrix ColorUtils(RectF rectF, RectF rectF2, int i) {
        Matrix matrix = new Matrix();
        RectF rectF3 = ColorUtilsCompanion;
        matrix.setRectToRect(rectF, rectF3, Matrix.ScaleToFit.FILL);
        matrix.postRotate(i);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(rectF3, rectF2, Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }
}
