package io.grpc.okhttp.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes5.dex */
public class OptionalMethod<T> {
    private final Class[] ColorUtilsCompanion;
    private final Class<?> FlutterError;
    private final String IsEnabledMessageCompanion;

    public OptionalMethod(Class<?> cls, String str, Class... clsArr) {
        this.FlutterError = cls;
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = clsArr;
    }

    private Object ColorUtilsCompanion(T t, Object... objArr) throws InvocationTargetException {
        Method methodColorUtils = ColorUtils(t.getClass());
        if (methodColorUtils == null) {
            return null;
        }
        try {
            return methodColorUtils.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public final Object FlutterError(T t, Object... objArr) {
        try {
            return ColorUtilsCompanion(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    private Object ColorUtils(T t, Object... objArr) throws InvocationTargetException {
        Method methodColorUtils = ColorUtils(t.getClass());
        if (methodColorUtils == null) {
            StringBuilder sb = new StringBuilder("Method ");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(" not supported for object ");
            sb.append(t);
            throw new AssertionError(sb.toString());
        }
        try {
            return methodColorUtils.invoke(t, objArr);
        } catch (IllegalAccessException e) {
            StringBuilder sb2 = new StringBuilder("Unexpectedly could not call: ");
            sb2.append(methodColorUtils);
            AssertionError assertionError = new AssertionError(sb2.toString());
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public final Object IsEnabledMessageCompanion(T t, Object... objArr) {
        try {
            return ColorUtils(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    final Method ColorUtils(Class<?> cls) {
        Class<?> cls2;
        String str = this.IsEnabledMessageCompanion;
        if (str == null) {
            return null;
        }
        Method methodIsEnabledMessage = IsEnabledMessage(cls, str, this.ColorUtilsCompanion);
        if (methodIsEnabledMessage == null || (cls2 = this.FlutterError) == null || cls2.isAssignableFrom(methodIsEnabledMessage.getReturnType())) {
            return methodIsEnabledMessage;
        }
        return null;
    }

    private static Method IsEnabledMessage(Class<?> cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return IsEnabledMessage(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
