package br.com.xpinc.stock.trading.simpletrading.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalytics;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingSimpleTradeViewModel_Factory implements Factory<StockTradingSimpleTradeViewModel> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final Provider<Double> ColorUtils;
    private final Provider<Double> ColorUtilsCompanion;
    private final Provider<Double> FlutterError;
    private final Provider<XPCalendarDialog> IsEnabledMessage;
    private final Provider<StockTradingSimpleTradeAnalytics> IsEnabledMessageCompanion;
    private final Provider<MutableLiveData<Side>> Messages_gKt;
    private final Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> ToggleMessage;
    private final Provider<String> ToggleMessageCompanion;
    private final Provider<String> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 75;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockTradingSimpleTradeViewModel stockTradingSimpleTradeViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingSimpleTradeViewModelIsEnabledMessage;
    }

    private StockTradingSimpleTradeViewModel_Factory(Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> provider, Provider<MutableLiveData<Side>> provider2, Provider<StockTradingSimpleTradeAnalytics> provider3, Provider<String> provider4, Provider<XPCalendarDialog> provider5, Provider<String> provider6, Provider<Double> provider7, Provider<Double> provider8, Provider<Double> provider9) {
        this.ToggleMessage = provider;
        this.Messages_gKt = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ToggleMessageCompanion = provider4;
        this.IsEnabledMessage = provider5;
        this.WakelockPlusApiCompanion = provider6;
        this.ColorUtils = provider7;
        this.FlutterError = provider8;
        this.ColorUtilsCompanion = provider9;
    }

    private StockTradingSimpleTradeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingSimpleTradeViewModel stockTradingSimpleTradeViewModel = new StockTradingSimpleTradeViewModel(this.ToggleMessage.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get().doubleValue(), this.FlutterError.get().doubleValue(), this.ColorUtilsCompanion.get().doubleValue());
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 35;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingSimpleTradeViewModel;
        }
        throw null;
    }

    public static StockTradingSimpleTradeViewModel_Factory IsEnabledMessage(Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> provider, Provider<MutableLiveData<Side>> provider2, Provider<StockTradingSimpleTradeAnalytics> provider3, Provider<String> provider4, Provider<XPCalendarDialog> provider5, Provider<String> provider6, Provider<Double> provider7, Provider<Double> provider8, Provider<Double> provider9) {
        int i = 2 % 2;
        StockTradingSimpleTradeViewModel_Factory stockTradingSimpleTradeViewModel_Factory = new StockTradingSimpleTradeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = WakelockPlusApi + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 39 / 0;
        }
        return stockTradingSimpleTradeViewModel_Factory;
    }
}
