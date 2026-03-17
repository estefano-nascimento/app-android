package br.com.xpinc.widgets.cache.updater;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes9.dex */
public final class WidgetCacheUpdaterImpl_Factory implements Factory<WidgetCacheUpdaterImpl> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final WidgetCacheUpdaterImpl_Factory FlutterError = new WidgetCacheUpdaterImpl_Factory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        WidgetCacheUpdaterImpl widgetCacheUpdaterImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 64 / 0;
        }
        return widgetCacheUpdaterImplIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 25;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }

    private static WidgetCacheUpdaterImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WidgetCacheUpdaterImpl widgetCacheUpdaterImpl = new WidgetCacheUpdaterImpl();
        int i2 = IsEnabledMessage + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return widgetCacheUpdaterImpl;
        }
        throw null;
    }
}
