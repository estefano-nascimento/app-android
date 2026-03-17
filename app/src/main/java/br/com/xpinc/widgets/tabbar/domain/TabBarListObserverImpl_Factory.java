package br.com.xpinc.widgets.tabbar.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarListObserverImpl_Factory implements Factory<TabBarListObserverImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static final TabBarListObserverImpl_Factory IsEnabledMessage = new TabBarListObserverImpl_Factory();
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        TabBarListObserverImpl tabBarListObserverImplFlutterError = FlutterError();
        int i3 = ColorUtilsCompanion + 115;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 56 / 0;
        }
        return tabBarListObserverImplFlutterError;
    }

    static {
        int i = ColorUtils + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static TabBarListObserverImpl FlutterError() {
        int i = 2 % 2;
        TabBarListObserverImpl tabBarListObserverImpl = new TabBarListObserverImpl();
        int i2 = ColorUtilsCompanion + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return tabBarListObserverImpl;
    }

    public static TabBarListObserverImpl_Factory ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage;
        }
        throw null;
    }
}
