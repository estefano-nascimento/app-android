package io.grpc.internal;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class ReflectionLongAdderCounter implements LongCounter {
    private static final Object[] ColorUtils;
    private static final Method ColorUtilsCompanion;
    private static final RuntimeException FlutterError;
    private static final Logger IsEnabledMessage = Logger.getLogger(ReflectionLongAdderCounter.class.getName());
    private static final Constructor<?> IsEnabledMessageCompanion;
    private static final Method WakelockPlusApiCompanion;
    private final Object Messages_gKt;

    static {
        Method method;
        Method method2;
        Constructor<?> constructor;
        Class<?> cls;
        try {
            cls = Class.forName("java.util.concurrent.atomic.LongAdder");
            method = cls.getMethod(ProductAction.ACTION_ADD, Long.TYPE);
            try {
                method2 = cls.getMethod("sum", new Class[0]);
            } catch (Throwable th) {
                th = th;
                method2 = null;
            }
        } catch (Throwable th2) {
            th = th2;
            method = null;
            method2 = null;
        }
        try {
            Constructor<?>[] constructors = cls.getConstructors();
            int length = constructors.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    constructor = null;
                    break;
                }
                constructor = constructors[i];
                if (constructor.getParameterTypes().length == 0) {
                    break;
                } else {
                    i++;
                }
            }
            th = null;
        } catch (Throwable th3) {
            th = th3;
            IsEnabledMessage.log(Level.FINE, "LongAdder can not be found via reflection, this is normal for JDK7 and below", th);
            constructor = null;
        }
        if (th != null || constructor == null) {
            IsEnabledMessageCompanion = null;
            ColorUtilsCompanion = null;
            WakelockPlusApiCompanion = null;
            FlutterError = new RuntimeException(th);
        } else {
            IsEnabledMessageCompanion = constructor;
            ColorUtilsCompanion = method;
            WakelockPlusApiCompanion = method2;
            FlutterError = null;
        }
        ColorUtils = new Object[]{1L};
    }

    ReflectionLongAdderCounter() {
        RuntimeException runtimeException = FlutterError;
        if (runtimeException != null) {
            throw runtimeException;
        }
        try {
            this.Messages_gKt = IsEnabledMessageCompanion.newInstance(new Object[0]);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.grpc.internal.LongCounter
    public final void FlutterError() {
        try {
            ColorUtilsCompanion.invoke(this.Messages_gKt, ColorUtils);
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        } catch (InvocationTargetException e2) {
            throw new RuntimeException(e2);
        }
    }

    @Override // io.grpc.internal.LongCounter
    public final long ColorUtilsCompanion() {
        try {
            return ((Long) WakelockPlusApiCompanion.invoke(this.Messages_gKt, new Object[0])).longValue();
        } catch (IllegalAccessException unused) {
            throw new RuntimeException();
        } catch (InvocationTargetException unused2) {
            throw new RuntimeException();
        }
    }

    static boolean ColorUtils() {
        return FlutterError == null;
    }
}
