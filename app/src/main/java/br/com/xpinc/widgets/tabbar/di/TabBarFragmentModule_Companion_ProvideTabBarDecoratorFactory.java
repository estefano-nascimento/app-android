package br.com.xpinc.widgets.tabbar.di;

import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.data.remote.TabBarService;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.di.TabBarFragmentModule;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapper;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
public final class TabBarFragmentModule_Companion_ProvideTabBarDecoratorFactory implements Factory<TabBarDecorator> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final Provider<TabBarMapper> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final TabBarFragmentModule.Companion IsEnabledMessageCompanion;
    private final Provider<IReporter> Messages_gKt;
    private final Provider<TabBarService> ToggleMessageCompanion;
    private final Provider<TabBarList> WakelockPlusApi;
    private final Provider<RemoteConfig> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecoratorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ToggleMessage + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return tabBarDecoratorColorUtilsCompanion;
    }

    private TabBarDecorator ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecoratorColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get());
        int i4 = ToggleMessage + 53;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return tabBarDecoratorColorUtilsCompanion;
    }

    private static TabBarDecorator ColorUtilsCompanion(TabBarFragmentModule.Companion companion, TabBarService tabBarService, CustomerCache customerCache, TabBarMapper tabBarMapper, TabBarList tabBarList, Scheduler scheduler, Scheduler scheduler2, RemoteConfig remoteConfig, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecorator = (TabBarDecorator) Preconditions.IsEnabledMessage(companion.FlutterError(tabBarService, customerCache, tabBarMapper, tabBarList, scheduler, scheduler2, remoteConfig, iReporter), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 3 / 0;
        }
        int i5 = ToggleMessage + 107;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return tabBarDecorator;
    }
}
