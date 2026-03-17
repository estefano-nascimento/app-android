package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
class GhostViewPlatform implements GhostView {
    private static boolean ColorUtils;
    private static Method ColorUtilsCompanion;
    private static boolean FlutterError;
    private static Class<?> IsEnabledMessage;
    private static Method IsEnabledMessageCompanion;
    private static boolean ToggleMessageCompanion;
    private final View WakelockPlusApi;

    @Override // androidx.transition.GhostView
    public final void FlutterError(ViewGroup viewGroup, View view) {
    }

    static GhostView FlutterError(View view, ViewGroup viewGroup, Matrix matrix) {
        if (!FlutterError) {
            try {
                if (!ColorUtils) {
                    try {
                        IsEnabledMessage = Class.forName("android.view.GhostView");
                    } catch (ClassNotFoundException unused) {
                    }
                    ColorUtils = true;
                }
                Method declaredMethod = IsEnabledMessage.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                IsEnabledMessageCompanion = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            FlutterError = true;
        }
        Method method = IsEnabledMessageCompanion;
        if (method != null) {
            try {
                return new GhostViewPlatform((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused3) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
        return null;
    }

    static void FlutterError(View view) {
        if (!ToggleMessageCompanion) {
            try {
                if (!ColorUtils) {
                    try {
                        IsEnabledMessage = Class.forName("android.view.GhostView");
                    } catch (ClassNotFoundException unused) {
                    }
                    ColorUtils = true;
                }
                Method declaredMethod = IsEnabledMessage.getDeclaredMethod("removeGhost", View.class);
                ColorUtilsCompanion = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused2) {
            }
            ToggleMessageCompanion = true;
        }
        Method method = ColorUtilsCompanion;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused3) {
            } catch (InvocationTargetException e) {
                throw new RuntimeException(e.getCause());
            }
        }
    }

    private GhostViewPlatform(View view) {
        this.WakelockPlusApi = view;
    }

    @Override // androidx.transition.GhostView
    public void setVisibility(int i) {
        this.WakelockPlusApi.setVisibility(i);
    }
}
