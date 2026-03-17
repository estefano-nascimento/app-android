package androidx.transition;

import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
class ViewGroupUtils {
    private static Method ColorUtils = null;
    private static boolean ColorUtilsCompanion = false;
    private static boolean IsEnabledMessageCompanion = true;

    static ViewGroupOverlayImpl ColorUtilsCompanion(ViewGroup viewGroup) {
        return new ViewGroupOverlayApi18(viewGroup);
    }

    static void IsEnabledMessageCompanion(ViewGroup viewGroup, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            if (IsEnabledMessageCompanion) {
                try {
                    viewGroup.suppressLayout(z);
                    return;
                } catch (NoSuchMethodError unused) {
                    IsEnabledMessageCompanion = false;
                    return;
                }
            }
            return;
        }
        viewGroup.suppressLayout(z);
    }

    static int IsEnabledMessage(ViewGroup viewGroup, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            return viewGroup.getChildDrawingOrder(i);
        }
        if (!ColorUtilsCompanion) {
            try {
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", Integer.TYPE, Integer.TYPE);
                ColorUtils = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            ColorUtilsCompanion = true;
        }
        Method method = ColorUtils;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i;
    }

    private ViewGroupUtils() {
    }
}
