package br.com.xpinc.widgets.tabbar.presentation;

import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.widgets.tabbar.data.TabBarAnalytics;
import br.com.xpinc.widgets.tabbar.domain.TabBarInteractor;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserver;
import br.com.xpinc.widgets.tabbar.domain.model.TabBarNavigation;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class TabBarViewModel_Factory implements Factory<TabBarViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<TabBarInteractor> ColorUtils;
    private final Provider<TabBarAnalytics> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<List<TabBarNavigation>> IsEnabledMessageCompanion;
    private final Provider<SelectedFlavor> ToggleMessageCompanion;
    private final Provider<TabBarListObserver> WakelockPlusApi;
    private final Provider<IReporter> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarViewModel tabBarViewModelColorUtils = ColorUtils();
        int i4 = ToggleMessage + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return tabBarViewModelColorUtils;
    }

    private TabBarViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<List<TabBarNavigation>> provider3, Provider<TabBarListObserver> provider4, Provider<TabBarInteractor> provider5, Provider<IReporter> provider6, Provider<TabBarAnalytics> provider7, Provider<SelectedFlavor> provider8) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtils = provider5;
        this.WakelockPlusApiCompanion = provider6;
        this.ColorUtilsCompanion = provider7;
        this.ToggleMessageCompanion = provider8;
    }

    private TabBarViewModel ColorUtils() {
        int i = 2 % 2;
        TabBarViewModel tabBarViewModel = new TabBarViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtilsCompanion.get(), this.ToggleMessageCompanion.get());
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return tabBarViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TabBarViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<List<TabBarNavigation>> provider3, Provider<TabBarListObserver> provider4, Provider<TabBarInteractor> provider5, Provider<IReporter> provider6, Provider<TabBarAnalytics> provider7, Provider<SelectedFlavor> provider8) {
        int i = 2 % 2;
        TabBarViewModel_Factory tabBarViewModel_Factory = new TabBarViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = Messages_gKt + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return tabBarViewModel_Factory;
    }
}
