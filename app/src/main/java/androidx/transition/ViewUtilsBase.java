package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtilsBase {
    private static Method ColorUtils;
    private static Field ColorUtilsCompanion;
    private static boolean IsEnabledMessage;
    private static boolean IsEnabledMessageCompanion;
    private float[] FlutterError;

    ViewUtilsBase() {
    }

    public void IsEnabledMessage(View view, float f) {
        Float f2 = (Float) view.getTag(R.id.FlutterError);
        if (f2 != null) {
            view.setAlpha(f2.floatValue() * f);
        } else {
            view.setAlpha(f);
        }
    }

    public float FlutterError(View view) {
        Float f = (Float) view.getTag(R.id.FlutterError);
        if (f != null) {
            return view.getAlpha() / f.floatValue();
        }
        return view.getAlpha();
    }

    public void IsEnabledMessageCompanion(View view) {
        if (view.getTag(R.id.FlutterError) == null) {
            view.setTag(R.id.FlutterError, Float.valueOf(view.getAlpha()));
        }
    }

    public void ColorUtils(View view) {
        if (view.getVisibility() == 0) {
            view.setTag(R.id.FlutterError, null);
        }
    }

    public void FlutterError(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            FlutterError((View) parent, matrix);
            matrix.preTranslate(-r0.getScrollX(), -r0.getScrollY());
        }
        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        matrix.preConcat(matrix2);
    }

    public void ColorUtilsCompanion(View view, Matrix matrix) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            ColorUtilsCompanion((View) parent, matrix);
            matrix.postTranslate(r0.getScrollX(), r0.getScrollY());
        }
        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (matrix2.isIdentity()) {
            return;
        }
        Matrix matrix3 = new Matrix();
        if (matrix2.invert(matrix3)) {
            matrix.postConcat(matrix3);
        }
    }

    public void IsEnabledMessage(View view, Matrix matrix) {
        if (matrix == null || matrix.isIdentity()) {
            view.setPivotX(view.getWidth() / 2);
            view.setPivotY(view.getHeight() / 2);
            view.setTranslationX(0.0f);
            view.setTranslationY(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            view.setRotation(0.0f);
            return;
        }
        float[] fArr = this.FlutterError;
        if (fArr == null) {
            fArr = new float[9];
            this.FlutterError = fArr;
        }
        matrix.getValues(fArr);
        float f = fArr[3];
        float fSqrt = ((float) Math.sqrt(1.0f - (f * f))) * (fArr[0] < 0.0f ? -1 : 1);
        float degrees = (float) Math.toDegrees(Math.atan2(f, fSqrt));
        float f2 = fArr[0] / fSqrt;
        float f3 = fArr[4] / fSqrt;
        float f4 = fArr[2];
        float f5 = fArr[5];
        view.setPivotX(0.0f);
        view.setPivotY(0.0f);
        view.setTranslationX(f4);
        view.setTranslationY(f5);
        view.setRotation(degrees);
        view.setScaleX(f2);
        view.setScaleY(f3);
    }

    public void ColorUtilsCompanion(View view, int i, int i2, int i3, int i4) {
        ColorUtils();
        Method method = ColorUtils;
        if (method != null) {
            try {
                method.invoke(view, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    public void IsEnabledMessageCompanion(View view, int i) {
        if (!IsEnabledMessageCompanion) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                ColorUtilsCompanion = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            IsEnabledMessageCompanion = true;
        }
        Field field = ColorUtilsCompanion;
        if (field != null) {
            try {
                ColorUtilsCompanion.setInt(view, i | (field.getInt(view) & (-13)));
            } catch (IllegalAccessException unused2) {
            }
        }
    }

    private void ColorUtils() {
        if (IsEnabledMessage) {
            return;
        }
        try {
            Method declaredMethod = View.class.getDeclaredMethod("setFrame", Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE);
            ColorUtils = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        IsEnabledMessage = true;
    }
}
