package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class ViewUtils {
    static final boolean ColorUtilsCompanion;
    private static boolean IsEnabledMessage;
    private static Method IsEnabledMessageCompanion;

    private ViewUtils() {
    }

    public static boolean ColorUtils(View view) {
        return view.getLayoutDirection() == 1;
    }

    public static void ColorUtils(View view, Rect rect, Rect rect2) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.ColorUtils(view, rect, rect2);
            return;
        }
        if (!IsEnabledMessage) {
            IsEnabledMessage = true;
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                IsEnabledMessageCompanion = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    IsEnabledMessageCompanion.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        Method method = IsEnabledMessageCompanion;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused2) {
            }
        }
    }

    public static void IsEnabledMessage(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }

        static void ColorUtils(View view, Rect rect, Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        ColorUtilsCompanion = Build.VERSION.SDK_INT >= 27;
    }
}
