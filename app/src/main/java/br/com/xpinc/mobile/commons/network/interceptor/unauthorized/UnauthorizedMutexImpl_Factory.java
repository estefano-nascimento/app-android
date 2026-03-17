package br.com.xpinc.mobile.commons.network.interceptor.unauthorized;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class UnauthorizedMutexImpl_Factory implements Factory<UnauthorizedMutexImpl> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static final UnauthorizedMutexImpl_Factory FlutterError = new UnauthorizedMutexImpl_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        UnauthorizedMutexImpl unauthorizedMutexImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return unauthorizedMutexImplColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static UnauthorizedMutexImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        UnauthorizedMutexImpl unauthorizedMutexImpl = new UnauthorizedMutexImpl();
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 22 / 0;
        }
        return unauthorizedMutexImpl;
    }

    public static UnauthorizedMutexImpl_Factory IsEnabledMessage() {
        UnauthorizedMutexImpl_Factory unauthorizedMutexImpl_Factory;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            unauthorizedMutexImpl_Factory = FlutterError;
            int i4 = 3 / 0;
        } else {
            unauthorizedMutexImpl_Factory = FlutterError;
        }
        int i5 = i3 + 49;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unauthorizedMutexImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
