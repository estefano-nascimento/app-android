package br.com.xpinc.mobile.commons.widgets.data;

import android.content.SharedPreferences;
import br.com.xpinc.mobile.commons.cache.ICache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WidgetsCacheImpl_Factory implements Factory<WidgetsCacheImpl> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<ICache> ColorUtils;
    private final Provider<SharedPreferences> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WidgetsCacheImpl widgetsCacheImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return widgetsCacheImplIsEnabledMessageCompanion;
    }

    private WidgetsCacheImpl_Factory(Provider<ICache> provider, Provider<SharedPreferences> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private WidgetsCacheImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WidgetsCacheImpl widgetsCacheImpl = new WidgetsCacheImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 12 / 0;
        }
        return widgetsCacheImpl;
    }

    public static WidgetsCacheImpl_Factory ColorUtilsCompanion(Provider<ICache> provider, Provider<SharedPreferences> provider2) {
        int i = 2 % 2;
        WidgetsCacheImpl_Factory widgetsCacheImpl_Factory = new WidgetsCacheImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return widgetsCacheImpl_Factory;
    }
}
