package io.grpc.internal;

import java.lang.reflect.Method;
import java.security.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class ConscryptLoader {
    private static final Method ColorUtilsCompanion;
    private static final Method FlutterError;

    static {
        Method method;
        Method method2;
        try {
            Class<?> cls = Class.forName("org.conscrypt.Conscrypt");
            method = cls.getMethod("newProvider", new Class[0]);
            method2 = cls.getMethod("isConscrypt", Provider.class);
        } catch (ClassNotFoundException unused) {
            method = null;
            method2 = null;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
        FlutterError = method;
        ColorUtilsCompanion = method2;
    }
}
