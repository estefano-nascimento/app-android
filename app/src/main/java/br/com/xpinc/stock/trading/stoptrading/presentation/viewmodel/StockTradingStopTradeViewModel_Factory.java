package br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commonsui.calendar.dialog.XPCalendarDialog;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeAnalytics;
import br.com.xpinc.stock.trading.stoptrading.domain.StockTradingStopTradeInteractor;
import br.com.xpinc.stock.trading.stoptrading.presentation.model.StockTradingStopTradeUIModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingStopTradeViewModel_Factory implements Factory<StockTradingStopTradeViewModel> {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCodec = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<XPCalendarDialog> ColorUtilsCompanion;
    private final Provider<StockTradingStopTradeInteractor> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockTradingStopTradeAnalytics> IsEnabledMessageCompanion;
    private final Provider<IReporter> Messages_gKt;
    private final Provider<StockTradingStopTradeUIModel> ToggleMessageCompanion;
    private final Provider<MutableLiveData<StopTradeState>> WakelockPlusApi;
    private final Provider<Resources> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            throw null;
        }
        StockTradingStopTradeViewModel stockTradingStopTradeViewModelFlutterError = FlutterError();
        int i3 = WakelockPlusApiCodec + 123;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return stockTradingStopTradeViewModelFlutterError;
        }
        throw null;
    }

    private StockTradingStopTradeViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingStopTradeInteractor> provider3, Provider<StockTradingStopTradeAnalytics> provider4, Provider<Resources> provider5, Provider<IReporter> provider6, Provider<XPCalendarDialog> provider7, Provider<MutableLiveData<StopTradeState>> provider8, Provider<StockTradingStopTradeUIModel> provider9) {
        this.ColorUtils = provider;
        this.IsEnabledMessage = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessageCompanion = provider4;
        this.WakelockPlusApiCompanion = provider5;
        this.Messages_gKt = provider6;
        this.ColorUtilsCompanion = provider7;
        this.WakelockPlusApi = provider8;
        this.ToggleMessageCompanion = provider9;
    }

    private StockTradingStopTradeViewModel FlutterError() {
        int i = 2 % 2;
        StockTradingStopTradeViewModel stockTradingStopTradeViewModel = new StockTradingStopTradeViewModel(this.ColorUtils.get(), this.IsEnabledMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get(), this.ToggleMessageCompanion.get());
        int i2 = WakelockPlusApiCodec + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingStopTradeViewModel;
        }
        throw null;
    }

    public static StockTradingStopTradeViewModel_Factory IsEnabledMessage(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingStopTradeInteractor> provider3, Provider<StockTradingStopTradeAnalytics> provider4, Provider<Resources> provider5, Provider<IReporter> provider6, Provider<XPCalendarDialog> provider7, Provider<MutableLiveData<StopTradeState>> provider8, Provider<StockTradingStopTradeUIModel> provider9) {
        int i = 2 % 2;
        StockTradingStopTradeViewModel_Factory stockTradingStopTradeViewModel_Factory = new StockTradingStopTradeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = WakelockPlusApiCodec + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 23 / 0;
        }
        return stockTradingStopTradeViewModel_Factory;
    }
}
