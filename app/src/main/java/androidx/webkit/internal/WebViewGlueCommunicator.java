package androidx.webkit.internal;

import android.os.Build;
import android.webkit.WebView;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewGlueCommunicator {
    public static WebViewProviderFactory ColorUtilsCompanion() {
        return LAZY_FACTORY_HOLDER.ColorUtilsCompanion;
    }

    public static WebkitToCompatConverter IsEnabledMessageCompanion() {
        return LAZY_COMPAT_CONVERTER_HOLDER.FlutterError;
    }

    static class LAZY_FACTORY_HOLDER {
        static final WebViewProviderFactory ColorUtilsCompanion = WebViewGlueCommunicator.IsEnabledMessage();

        private LAZY_FACTORY_HOLDER() {
        }
    }

    static class LAZY_COMPAT_CONVERTER_HOLDER {
        static final WebkitToCompatConverter FlutterError = new WebkitToCompatConverter(WebViewGlueCommunicator.ColorUtilsCompanion().Messages_gKt());

        private LAZY_COMPAT_CONVERTER_HOLDER() {
        }
    }

    private static Object ColorUtils() {
        try {
            Method declaredMethod = WebView.class.getDeclaredMethod("getFactory", new Class[0]);
            declaredMethod.setAccessible(true);
            return declaredMethod.invoke(null, new Object[0]);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            throw new RuntimeException(e);
        }
    }

    private WebViewGlueCommunicator() {
    }

    static WebViewProviderFactory IsEnabledMessage() {
        ClassLoader classLoader;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                classLoader = ApiHelperForP.ColorUtils();
            } else {
                classLoader = ColorUtils().getClass().getClassLoader();
            }
            return new WebViewProviderFactoryAdapter((WebViewProviderFactoryBoundaryInterface) BoundaryInterfaceReflectionUtil.ColorUtils(WebViewProviderFactoryBoundaryInterface.class, (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, classLoader).getDeclaredMethod("createWebViewProviderFactory", new Class[0]).invoke(null, new Object[0])));
        } catch (ClassNotFoundException unused) {
            return new IncompatibleApkWebViewProviderFactory();
        } catch (IllegalAccessException e) {
            e = e;
            throw new RuntimeException(e);
        } catch (NoSuchMethodException e2) {
            e = e2;
            throw new RuntimeException(e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw new RuntimeException(e);
        }
    }
}
