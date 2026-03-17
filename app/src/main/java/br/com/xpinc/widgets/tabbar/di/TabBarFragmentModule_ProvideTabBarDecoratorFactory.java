package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.data.remote.TabBarService;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarFragmentModule_ProvideTabBarDecoratorFactory implements Factory<TabBarDecorator> {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<TabBarMapper> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<RemoteConfig> IsEnabledMessage;
    private final Provider<CustomerCache> IsEnabledMessageCompanion;
    private final Provider<IReporter> ToggleMessage;
    private final Provider<TabBarService> WakelockPlusApi;
    private final Provider<TabBarList> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecoratorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 83;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 83 / 0;
        }
        return tabBarDecoratorIsEnabledMessageCompanion;
    }

    private TabBarFragmentModule_ProvideTabBarDecoratorFactory(Provider<TabBarService> provider, Provider<CustomerCache> provider2, Provider<TabBarMapper> provider3, Provider<TabBarList> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<RemoteConfig> provider7, Provider<IReporter> provider8) {
        this.WakelockPlusApi = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.ColorUtils = provider5;
        this.FlutterError = provider6;
        this.IsEnabledMessage = provider7;
        this.ToggleMessage = provider8;
    }

    private TabBarDecorator IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecoratorColorUtilsCompanion = ColorUtilsCompanion(this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ToggleMessage.get());
        int i4 = ToggleMessageCompanion + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarDecoratorColorUtilsCompanion;
        }
        throw null;
    }

    public static TabBarFragmentModule_ProvideTabBarDecoratorFactory IsEnabledMessage(Provider<TabBarService> provider, Provider<CustomerCache> provider2, Provider<TabBarMapper> provider3, Provider<TabBarList> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<RemoteConfig> provider7, Provider<IReporter> provider8) {
        int i = 2 % 2;
        TabBarFragmentModule_ProvideTabBarDecoratorFactory tabBarFragmentModule_ProvideTabBarDecoratorFactory = new TabBarFragmentModule_ProvideTabBarDecoratorFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = Messages_gKt + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return tabBarFragmentModule_ProvideTabBarDecoratorFactory;
    }

    private static TabBarDecorator ColorUtilsCompanion(TabBarService tabBarService, CustomerCache customerCache, TabBarMapper tabBarMapper, TabBarList tabBarList, Scheduler scheduler, Scheduler scheduler2, RemoteConfig remoteConfig, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 3;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecorator = (TabBarDecorator) Preconditions.IsEnabledMessage(TabBarFragmentModule.ColorUtils(tabBarService, customerCache, tabBarMapper, tabBarList, scheduler, scheduler2, remoteConfig, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return tabBarDecorator;
    }
}
