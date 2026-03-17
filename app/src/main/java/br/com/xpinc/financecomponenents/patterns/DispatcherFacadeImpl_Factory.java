package br.com.xpinc.financecomponenents.patterns;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class DispatcherFacadeImpl_Factory implements Factory<DispatcherFacadeImpl> {
    private static int ColorUtils = 0;
    private static final DispatcherFacadeImpl_Factory ColorUtilsCompanion = new DispatcherFacadeImpl_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DispatcherFacadeImpl dispatcherFacadeImplIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtils + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return dispatcherFacadeImplIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DispatcherFacadeImpl IsEnabledMessage() {
        int i = 2 % 2;
        DispatcherFacadeImpl dispatcherFacadeImpl = new DispatcherFacadeImpl();
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return dispatcherFacadeImpl;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DispatcherFacadeImpl_Factory ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        DispatcherFacadeImpl_Factory dispatcherFacadeImpl_Factory = ColorUtilsCompanion;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return dispatcherFacadeImpl_Factory;
    }
}
