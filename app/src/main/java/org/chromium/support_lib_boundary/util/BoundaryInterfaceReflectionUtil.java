package org.chromium.support_lib_boundary.util;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class BoundaryInterfaceReflectionUtil {
    public static Method FlutterError(Method method, ClassLoader classLoader) throws NoSuchMethodException, ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    public static <T> T ColorUtils(Class<T> cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(BoundaryInterfaceReflectionUtil.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    public static InvocationHandler ColorUtilsCompanion(Object obj) {
        return new InvocationHandlerWithDelegateGetter(obj);
    }

    static class InvocationHandlerWithDelegateGetter implements InvocationHandler {
        private final Object ColorUtils;

        public InvocationHandlerWithDelegateGetter(Object obj) {
            this.ColorUtils = obj;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return BoundaryInterfaceReflectionUtil.FlutterError(method, this.ColorUtils.getClass().getClassLoader()).invoke(this.ColorUtils, objArr);
            } catch (InvocationTargetException e) {
                throw e.getTargetException();
            } catch (ReflectiveOperationException e2) {
                StringBuilder sb = new StringBuilder("Reflection failed for method ");
                sb.append(method);
                throw new RuntimeException(sb.toString(), e2);
            }
        }
    }

    public static boolean IsEnabledMessageCompanion(Collection<String> collection, String str) {
        if (!collection.contains(str)) {
            if ("eng".equals(Build.TYPE) || "userdebug".equals(Build.TYPE)) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                sb.append(":dev");
                if (!collection.contains(sb.toString())) {
                }
            }
            return false;
        }
        return true;
    }
}
