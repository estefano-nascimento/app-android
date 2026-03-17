package androidx.transition;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
class ViewUtils {
    static final Property<View, Rect> ColorUtilsCompanion;
    private static final ViewUtilsBase IsEnabledMessage;
    static final Property<View, Float> IsEnabledMessageCompanion;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            IsEnabledMessage = new ViewUtilsApi29();
        } else {
            IsEnabledMessage = new ViewUtilsApi23();
        }
        IsEnabledMessageCompanion = new Property<View, Float>(Float.class, "translationAlpha") { // from class: androidx.transition.ViewUtils.1
            @Override // android.util.Property
            public /* synthetic */ Float get(View view) {
                return Float.valueOf(ViewUtils.ColorUtilsCompanion(view));
            }

            @Override // android.util.Property
            public /* synthetic */ void set(View view, Float f) {
                ViewUtils.ColorUtilsCompanion(view, f.floatValue());
            }
        };
        ColorUtilsCompanion = new Property<View, Rect>(Rect.class, "clipBounds") { // from class: androidx.transition.ViewUtils.2
            @Override // android.util.Property
            public /* synthetic */ Rect get(View view) {
                return ViewCompat.WakelockPlusApiCompanion(view);
            }

            @Override // android.util.Property
            public /* synthetic */ void set(View view, Rect rect) {
                ViewCompat.IsEnabledMessage(view, rect);
            }
        };
    }

    static ViewOverlayImpl IsEnabledMessage(View view) {
        return new ViewOverlayApi18(view);
    }

    static WindowIdImpl ColorUtils(View view) {
        return new WindowIdApi18(view);
    }

    static void ColorUtilsCompanion(View view, float f) {
        IsEnabledMessage.IsEnabledMessage(view, f);
    }

    static float ColorUtilsCompanion(View view) {
        return IsEnabledMessage.FlutterError(view);
    }

    static void FlutterError(View view) {
        IsEnabledMessage.IsEnabledMessageCompanion(view);
    }

    static void IsEnabledMessageCompanion(View view) {
        IsEnabledMessage.ColorUtils(view);
    }

    static void FlutterError(View view, int i) {
        IsEnabledMessage.IsEnabledMessageCompanion(view, i);
    }

    static void ColorUtils(View view, Matrix matrix) {
        IsEnabledMessage.FlutterError(view, matrix);
    }

    static void ColorUtilsCompanion(View view, Matrix matrix) {
        IsEnabledMessage.ColorUtilsCompanion(view, matrix);
    }

    static void IsEnabledMessageCompanion(View view, Matrix matrix) {
        IsEnabledMessage.IsEnabledMessage(view, matrix);
    }

    static void IsEnabledMessageCompanion(View view, int i, int i2, int i3, int i4) {
        IsEnabledMessage.ColorUtilsCompanion(view, i, i2, i3, i4);
    }

    private ViewUtils() {
    }
}
