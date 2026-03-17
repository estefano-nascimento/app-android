package br.com.xp.analytics.appsflyer;

import android.app.Application;
import br.com.xpinc.mobile.commons.cache.deeplink.IDeeplinkCache;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.appsflyer.AppsFlyerLib;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppsFlyerConfigurator_Factory implements Factory<AppsFlyerConfigurator> {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Application> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<AppsFlyerLib> FlutterError;
    private final Provider<IDeeplinkCache> IsEnabledMessage;
    private final Provider<IAppsFlyerAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 83;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerConfigurator appsFlyerConfiguratorColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 27 / 0;
        }
        return appsFlyerConfiguratorColorUtilsCompanion;
    }

    private AppsFlyerConfigurator_Factory(Provider<Application> provider, Provider<AppsFlyerLib> provider2, Provider<IAppsFlyerAnalytics> provider3, Provider<IDeeplinkCache> provider4, Provider<CustomerCache> provider5) {
        this.ColorUtils = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private AppsFlyerConfigurator ColorUtilsCompanion() {
        int i = 2 % 2;
        AppsFlyerConfigurator appsFlyerConfigurator = new AppsFlyerConfigurator(this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 67 / 0;
        }
        return appsFlyerConfigurator;
    }

    public static AppsFlyerConfigurator_Factory ColorUtilsCompanion(Provider<Application> provider, Provider<AppsFlyerLib> provider2, Provider<IAppsFlyerAnalytics> provider3, Provider<IDeeplinkCache> provider4, Provider<CustomerCache> provider5) {
        int i = 2 % 2;
        AppsFlyerConfigurator_Factory appsFlyerConfigurator_Factory = new AppsFlyerConfigurator_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessage + 11;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appsFlyerConfigurator_Factory;
    }
}
