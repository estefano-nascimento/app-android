package br.com.xpinc.stock.management.position.ordertable.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableAnalytics;
import br.com.xpinc.stock.management.position.ordertable.domain.StockPositionOrderTableInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockPositionOrderTableViewModel_Factory implements Factory<StockPositionOrderTableViewModel> {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<CrashReporter> ColorUtilsCompanion;
    private final Provider<StockPositionOrderTableInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockPositionOrderTableAnalytics> IsEnabledMessageCompanion;
    private final Provider<StockPositionOrderTableUiModel> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        StockPositionOrderTableViewModel stockPositionOrderTableViewModelColorUtils = ColorUtils();
        int i3 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 64 / 0;
        }
        return stockPositionOrderTableViewModelColorUtils;
    }

    private StockPositionOrderTableViewModel_Factory(Provider<StockPositionOrderTableInteractor> provider, Provider<StockPositionOrderTableUiModel> provider2, Provider<StockPositionOrderTableAnalytics> provider3, Provider<CrashReporter> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        this.FlutterError = provider;
        this.ToggleMessageCompanion = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessage = provider6;
    }

    private StockPositionOrderTableViewModel ColorUtils() {
        int i = 2 % 2;
        StockPositionOrderTableViewModel stockPositionOrderTableViewModel = new StockPositionOrderTableViewModel(this.FlutterError.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
        }
        return stockPositionOrderTableViewModel;
    }

    public static StockPositionOrderTableViewModel_Factory IsEnabledMessage(Provider<StockPositionOrderTableInteractor> provider, Provider<StockPositionOrderTableUiModel> provider2, Provider<StockPositionOrderTableAnalytics> provider3, Provider<CrashReporter> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6) {
        int i = 2 % 2;
        StockPositionOrderTableViewModel_Factory stockPositionOrderTableViewModel_Factory = new StockPositionOrderTableViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 26 / 0;
        }
        return stockPositionOrderTableViewModel_Factory;
    }
}
