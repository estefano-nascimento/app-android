package br.com.xpinc.widgets.tabbar.data;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarAnalyticsImpl_Factory implements Factory<TabBarAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<CustomerCache> ColorUtils;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarAnalyticsImpl tabBarAnalyticsImplColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return tabBarAnalyticsImplColorUtils;
    }

    private TabBarAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<CustomerCache> provider2) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
    }

    private TabBarAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        TabBarAnalyticsImpl tabBarAnalyticsImpl = new TabBarAnalyticsImpl(this.FlutterError.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarAnalyticsImpl;
    }

    public static TabBarAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        TabBarAnalyticsImpl_Factory tabBarAnalyticsImpl_Factory = new TabBarAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarAnalyticsImpl_Factory;
    }
}
