package br.com.xpinc.stock.trading.termtrading.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeAnalytics;
import br.com.xpinc.stock.trading.termtrading.domain.StockTradingTermTradeInteractor;
import br.com.xpinc.stock.trading.termtrading.presentation.model.StockTradingTermTradeUIModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingTermTradeViewModel_Factory implements Factory<StockTradingTermTradeViewModel> {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<IReporter> ColorUtils;
    private final Provider<StockTradingTermTradeInteractor> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockTradingTermTradeAnalytics> IsEnabledMessageCompanion;
    private final Provider<Resources> Messages_gKt;
    private final Provider<MutableLiveData<TermTradeState>> ToggleMessage;
    private final Provider<StockTradingTermTradeUIModel> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingTermTradeViewModel stockTradingTermTradeViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingTermTradeViewModelIsEnabledMessageCompanion;
    }

    private StockTradingTermTradeViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingTermTradeInteractor> provider3, Provider<StockTradingTermTradeAnalytics> provider4, Provider<Resources> provider5, Provider<IReporter> provider6, Provider<StockTradingTermTradeUIModel> provider7, Provider<MutableLiveData<TermTradeState>> provider8) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.Messages_gKt = provider5;
        this.ColorUtils = provider6;
        this.WakelockPlusApi = provider7;
        this.ToggleMessage = provider8;
    }

    private StockTradingTermTradeViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockTradingTermTradeViewModel stockTradingTermTradeViewModel = new StockTradingTermTradeViewModel(this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.Messages_gKt.get(), this.ColorUtils.get(), this.WakelockPlusApi.get(), this.ToggleMessage.get());
        int i2 = WakelockPlusApiCompanion + 69;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermTradeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockTradingTermTradeViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingTermTradeInteractor> provider3, Provider<StockTradingTermTradeAnalytics> provider4, Provider<Resources> provider5, Provider<IReporter> provider6, Provider<StockTradingTermTradeUIModel> provider7, Provider<MutableLiveData<TermTradeState>> provider8) {
        int i = 2 % 2;
        StockTradingTermTradeViewModel_Factory stockTradingTermTradeViewModel_Factory = new StockTradingTermTradeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeViewModel_Factory;
    }
}
