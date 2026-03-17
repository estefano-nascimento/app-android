package br.com.xpinc.stock.analysis.assetlist.presentation.viewmodel;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetListAnalytics;
import br.com.xpinc.stock.analysis.assetlist.domain.StockAssetsListInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class StockAssetsListViewModel_Factory implements Factory<StockAssetsListViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Locale> ColorUtilsCompanion;
    private final Provider<StockAssetListAnalytics> FlutterError;
    private final Provider<StockAssetsListInteractor> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StockAssetsListViewModel stockAssetsListViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 73;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockAssetsListViewModelIsEnabledMessageCompanion;
    }

    private StockAssetsListViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<CrashReporter> provider3, Provider<StockAssetsListInteractor> provider4, Provider<Locale> provider5, Provider<StockAssetListAnalytics> provider6) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.WakelockPlusApi = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
        this.FlutterError = provider6;
    }

    private StockAssetsListViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockAssetsListViewModel stockAssetsListViewModel = new StockAssetsListViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 47;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockAssetsListViewModel;
    }

    public static StockAssetsListViewModel_Factory ColorUtils(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<CrashReporter> provider3, Provider<StockAssetsListInteractor> provider4, Provider<Locale> provider5, Provider<StockAssetListAnalytics> provider6) {
        int i = 2 % 2;
        StockAssetsListViewModel_Factory stockAssetsListViewModel_Factory = new StockAssetsListViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApiCompanion + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 38 / 0;
        }
        return stockAssetsListViewModel_Factory;
    }
}
