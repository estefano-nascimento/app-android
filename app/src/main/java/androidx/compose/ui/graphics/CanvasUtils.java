package androidx.compose.ui.graphics;

import android.os.Build;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0018\u0010\t\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\f"}, d2 = {"Landroidx/compose/ui/graphics/CanvasUtils;", "", "<init>", "()V", "Landroid/graphics/Canvas;", "p0", "", "p1", "", "IsEnabledMessage", "(Landroid/graphics/Canvas;Z)V", "Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Method;", "FlutterError", "Z", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CanvasUtils {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static Method FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static boolean ColorUtils;
    public static final CanvasUtils INSTANCE = new CanvasUtils();
    private static Method IsEnabledMessage;

    private CanvasUtils() {
    }

    public static void IsEnabledMessage(android.graphics.Canvas p0, boolean p1) {
        Method method;
        if (Build.VERSION.SDK_INT >= 29) {
            CanvasZHelper canvasZHelper = CanvasZHelper.INSTANCE;
            CanvasZHelper.ColorUtilsCompanion(p0, p1);
            return;
        }
        if (!ColorUtils) {
            try {
                if (Build.VERSION.SDK_INT == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    FlutterError = (Method) declaredMethod.invoke(android.graphics.Canvas.class, "insertReorderBarrier", new Class[0]);
                    IsEnabledMessage = (Method) declaredMethod.invoke(android.graphics.Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    FlutterError = android.graphics.Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);
                    IsEnabledMessage = android.graphics.Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);
                }
                Method method2 = FlutterError;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = IsEnabledMessage;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            ColorUtils = true;
        }
        if (p1) {
            try {
                Method method4 = FlutterError;
                if (method4 != null) {
                    Intrinsics.checkNotNull(method4);
                    method4.invoke(p0, new Object[0]);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (p1 || (method = IsEnabledMessage) == null) {
            return;
        }
        Intrinsics.checkNotNull(method);
        method.invoke(p0, new Object[0]);
    }
}
