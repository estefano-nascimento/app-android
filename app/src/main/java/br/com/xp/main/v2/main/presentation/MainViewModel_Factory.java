package br.com.xp.main.v2.main.presentation;

import br.com.xp.main.v2.main.data.AppInitTracker;
import br.com.xp.main.v2.main.data.MainAnalytics;
import br.com.xp.main.v2.main.domain.GlobalInvestmentsHomeNavigator;
import br.com.xp.main.v2.main.domain.MainInteractor;
import br.com.xpinc.mobile.commons.cache.deeplink.DeeplinkCache;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.monitor.log.logger.dynatrace.DynatraceLoggerImpl;
import br.com.xpinc.mobile.commons.rasp.domain.RaspInteractor;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserver;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainViewModel_Factory implements Factory<MainViewModel> {
    private static int WakelockPlusApiCodec = 0;
    private static int _BOUNDARY = 1;
    private final Provider<IReporter> ArtificialStackFrames;
    private final Provider<DeeplinkCache> ColorUtils;
    private final Provider<AppInitTracker> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<DynatraceLoggerImpl> IsEnabledMessage;
    private final Provider<MainAnalytics> IsEnabledMessageCompanion;
    private final Provider<MainInteractor> Messages_gKt;
    private final Provider<Scheduler> ToggleMessage;
    private final Provider<RaspInteractor> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<GlobalInvestmentsHomeNavigator> WakelockPlusApiCompanion;
    private final Provider<MainUIModel> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<TabBarListObserver> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<SelectedFlavor> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = _BOUNDARY + 85;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        MainViewModel mainViewModelColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCodec + 125;
        _BOUNDARY = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 11 / 0;
        }
        return mainViewModelColorUtils;
    }

    private MainViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<MainInteractor> provider3, Provider<RaspInteractor> provider4, Provider<MainUIModel> provider5, Provider<DeeplinkCache> provider6, Provider<MainAnalytics> provider7, Provider<IReporter> provider8, Provider<CustomerCache> provider9, Provider<TabBarListObserver> provider10, Provider<GlobalInvestmentsHomeNavigator> provider11, Provider<DynatraceLoggerImpl> provider12, Provider<SelectedFlavor> provider13, Provider<AppInitTracker> provider14) {
        this.WakelockPlusApi = provider;
        this.ToggleMessage = provider2;
        this.Messages_gKt = provider3;
        this.ToggleMessageCompanion = provider4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider5;
        this.ColorUtils = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.ArtificialStackFrames = provider8;
        this.FlutterError = provider9;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider10;
        this.WakelockPlusApiCompanion = provider11;
        this.IsEnabledMessage = provider12;
        this.WakelockPlusApiCompanioncodec2 = provider13;
        this.ColorUtilsCompanion = provider14;
    }

    private MainViewModel ColorUtils() {
        int i = 2 % 2;
        MainViewModel mainViewModel = new MainViewModel(this.WakelockPlusApi.get(), this.ToggleMessage.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ArtificialStackFrames.get(), this.FlutterError.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanioncodec2.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCodec + 121;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 85 / 0;
        }
        return mainViewModel;
    }

    public static MainViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<MainInteractor> provider3, Provider<RaspInteractor> provider4, Provider<MainUIModel> provider5, Provider<DeeplinkCache> provider6, Provider<MainAnalytics> provider7, Provider<IReporter> provider8, Provider<CustomerCache> provider9, Provider<TabBarListObserver> provider10, Provider<GlobalInvestmentsHomeNavigator> provider11, Provider<DynatraceLoggerImpl> provider12, Provider<SelectedFlavor> provider13, Provider<AppInitTracker> provider14) {
        int i = 2 % 2;
        MainViewModel_Factory mainViewModel_Factory = new MainViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14);
        int i2 = WakelockPlusApiCodec + 45;
        _BOUNDARY = i2 % 128;
        if (i2 % 2 != 0) {
            return mainViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
