package br.com.xpinc.stock.trading.warranty.presentation.viewmodel;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingWarrantyViewModel_Factory implements Factory<StockTradingWarrantyViewModel> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<MutableLiveData<Double>> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<StockTradingWarrantyInteractor> IsEnabledMessage;
    private final Provider<BehaviorSubject<Quote>> IsEnabledMessageCompanion;
    private final Provider<IReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingWarrantyViewModel stockTradingWarrantyViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 23;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingWarrantyViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockTradingWarrantyViewModel_Factory(Provider<StockTradingWarrantyInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4, Provider<MutableLiveData<Double>> provider5, Provider<BehaviorSubject<Quote>> provider6) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
        this.ColorUtilsCompanion = provider3;
        this.WakelockPlusApi = provider4;
        this.ColorUtils = provider5;
        this.IsEnabledMessageCompanion = provider6;
    }

    private StockTradingWarrantyViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockTradingWarrantyViewModel stockTradingWarrantyViewModel = new StockTradingWarrantyViewModel(this.IsEnabledMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApiCompanion + 95;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingWarrantyViewModel;
        }
        throw null;
    }

    public static StockTradingWarrantyViewModel_Factory ColorUtilsCompanion(Provider<StockTradingWarrantyInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<IReporter> provider4, Provider<MutableLiveData<Double>> provider5, Provider<BehaviorSubject<Quote>> provider6) {
        int i = 2 % 2;
        StockTradingWarrantyViewModel_Factory stockTradingWarrantyViewModel_Factory = new StockTradingWarrantyViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6);
        int i2 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingWarrantyViewModel_Factory;
    }
}
