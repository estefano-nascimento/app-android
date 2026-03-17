package androidx.camera.core.internal;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.UseCase;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.core.util.Preconditions;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ViewPorts {
    private ViewPorts() {
    }

    public static Map<UseCase, Rect> ColorUtils(Rect rect, boolean z, Rational rational, int i, int i2, int i3, Map<UseCase, Size> map) {
        boolean z2 = false;
        Preconditions.FlutterError(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry<UseCase, Size> entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(0.0f, 0.0f, entry.getValue().getWidth(), entry.getValue().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put(entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        Rational rationalColorUtilsCompanion = ImageUtil.ColorUtilsCompanion(i, rational);
        if (i2 != 3) {
            Matrix matrix2 = new Matrix();
            RectF rectF5 = new RectF(0.0f, 0.0f, rationalColorUtilsCompanion.getNumerator(), rationalColorUtilsCompanion.getDenominator());
            if (i2 == 0) {
                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.START);
            } else if (i2 == 1) {
                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.CENTER);
            } else if (i2 == 2) {
                matrix2.setRectToRect(rectF5, rectF2, Matrix.ScaleToFit.END);
            } else {
                StringBuilder sb = new StringBuilder("Unexpected scale type: ");
                sb.append(i2);
                throw new IllegalStateException(sb.toString());
            }
            RectF rectF6 = new RectF();
            matrix2.mapRect(rectF6, rectF5);
            boolean z3 = (i3 == 1) ^ z;
            boolean z4 = i == 0 && !z3;
            boolean z5 = i == 90 && z3;
            if (z4 || z5) {
                rectF2 = rectF6;
            } else {
                boolean z6 = i == 0 && z3;
                boolean z7 = i == 270 && !z3;
                if (z6 || z7) {
                    rectF2 = FlutterError(rectF6, rectF2.centerX());
                } else {
                    boolean z8 = i == 90 && !z3;
                    boolean z9 = i == 180 && z3;
                    if (z8 || z9) {
                        rectF2 = ColorUtilsCompanion(rectF6, rectF2.centerY());
                    } else {
                        boolean z10 = i == 180 && !z3;
                        if (i == 270 && z3) {
                            z2 = true;
                        }
                        if (z10 || z2) {
                            rectF2 = FlutterError(ColorUtilsCompanion(rectF6, rectF2.centerY()), rectF2.centerX());
                        } else {
                            StringBuilder sb2 = new StringBuilder("Invalid argument: mirrored ");
                            sb2.append(z3);
                            sb2.append(" rotation ");
                            sb2.append(i);
                            throw new IllegalArgumentException(sb2.toString());
                        }
                    }
                }
            }
        }
        HashMap map3 = new HashMap();
        RectF rectF7 = new RectF();
        Matrix matrix3 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix3);
            matrix3.mapRect(rectF7, rectF2);
            Rect rect2 = new Rect();
            rectF7.round(rect2);
            map3.put((UseCase) entry2.getKey(), rect2);
        }
        return map3;
    }

    private static RectF FlutterError(RectF rectF, float f) {
        float f2 = f + f;
        return new RectF(f2 - rectF.right, rectF.top, f2 - rectF.left, rectF.bottom);
    }

    private static RectF ColorUtilsCompanion(RectF rectF, float f) {
        float f2 = f + f;
        return new RectF(rectF.left, f2 - rectF.bottom, rectF.right, f2 - rectF.top);
    }
}
