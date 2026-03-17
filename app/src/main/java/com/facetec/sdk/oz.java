package com.facetec.sdk;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
final class oz<T> {
    public static int a;
    public static int b;
    private final Class[] c;
    private final Class<?> d;
    private final String e;

    oz(Class<?> cls, String str, Class... clsArr) {
        this.d = cls;
        this.e = str;
        this.c = clsArr;
    }

    public final boolean d(T t) {
        return c(t.getClass()) != null;
    }

    private Object c(T t, Object... objArr) throws InvocationTargetException {
        Method methodC = c(t.getClass());
        if (methodC == null) {
            return null;
        }
        try {
            return methodC.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    public final Object e(T t, Object... objArr) {
        try {
            return c(t, objArr);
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

    private Object b(T t, Object... objArr) throws InvocationTargetException {
        Method methodC = c(t.getClass());
        if (methodC == null) {
            StringBuilder sb = new StringBuilder("Method ");
            sb.append(this.e);
            sb.append(" not supported for object ");
            sb.append(t);
            throw new AssertionError(sb.toString());
        }
        try {
            return methodC.invoke(t, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(String.valueOf(methodC)));
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    public final Object d(T t, Object... objArr) {
        try {
            return b(t, objArr);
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

    private Method c(Class<?> cls) {
        Method methodC;
        Class<?> cls2;
        String str = this.e;
        if (str == null || !((methodC = c(cls, str, this.c)) == null || (cls2 = this.d) == null || cls2.isAssignableFrom(methodC.getReturnType()))) {
            return null;
        }
        return methodC;
    }

    private static Method c(Class<?> cls, String str, Class[] clsArr) {
        Method method;
        try {
            method = cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
        }
        try {
            if ((method.getModifiers() & 1) == 0) {
                return null;
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return method;
        }
    }

    public static int d() {
        int i = b;
        b = i + 1;
        if (i % 7806472 != 0) {
            return a;
        }
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        a = iFreeMemory;
        return iFreeMemory;
    }
}
