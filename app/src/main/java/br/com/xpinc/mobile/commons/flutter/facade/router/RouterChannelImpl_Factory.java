package br.com.xpinc.mobile.commons.flutter.facade.router;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes.dex */
public final class RouterChannelImpl_Factory implements Factory<RouterChannelImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final RouterChannelImpl_Factory INSTANCE = new RouterChannelImpl_Factory();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RouterChannelImpl routerChannelImpl = get();
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return routerChannelImpl;
    }

    static {
        int i = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // javax.inject.Provider
    public final RouterChannelImpl get() {
        int i = 2 % 2;
        RouterChannelImpl routerChannelImpl = new RouterChannelImpl();
        int i2 = FlutterError + 35;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return routerChannelImpl;
        }
        throw null;
    }

    public static RouterChannelImpl newInstance() {
        int i = 2 % 2;
        RouterChannelImpl routerChannelImpl = new RouterChannelImpl();
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return routerChannelImpl;
    }

    public static RouterChannelImpl_Factory create() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        RouterChannelImpl_Factory routerChannelImpl_Factory = INSTANCE;
        int i4 = i3 + 13;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return routerChannelImpl_Factory;
    }
}
