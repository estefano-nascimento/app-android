package br.com.xpinc.stock.trading.custody.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTradingCustodyViewModel_Factory implements Factory<StockTradingCustodyViewModel> {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<Locale> ColorUtilsCompanion;
    private final Provider<MutableLiveData<Double>> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<StockTradingCustodyInteractor> IsEnabledMessageCompanion;
    private final Provider<Resources> Messages_gKt;
    private final Provider<IReporter> ToggleMessage;
    private final Provider<BehaviorSubject<Quote>> ToggleMessageCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 115;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingCustodyViewModel stockTradingCustodyViewModelFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanion + 121;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return stockTradingCustodyViewModelFlutterError;
        }
        throw null;
    }

    private StockTradingCustodyViewModel_Factory(Provider<StockTradingCustodyInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<MutableLiveData<Double>> provider5, Provider<IReporter> provider6, Provider<Resources> provider7, Provider<RemoteConfigRepository> provider8, Provider<Locale> provider9) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.IsEnabledMessage = provider3;
        this.ToggleMessageCompanion = provider4;
        this.FlutterError = provider5;
        this.ToggleMessage = provider6;
        this.Messages_gKt = provider7;
        this.WakelockPlusApi = provider8;
        this.ColorUtilsCompanion = provider9;
    }

    private StockTradingCustodyViewModel FlutterError() {
        int i = 2 % 2;
        StockTradingCustodyViewModel stockTradingCustodyViewModel = new StockTradingCustodyViewModel(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.ToggleMessage.get(), this.Messages_gKt.get(), this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return stockTradingCustodyViewModel;
    }

    public static StockTradingCustodyViewModel_Factory FlutterError(Provider<StockTradingCustodyInteractor> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<MutableLiveData<Double>> provider5, Provider<IReporter> provider6, Provider<Resources> provider7, Provider<RemoteConfigRepository> provider8, Provider<Locale> provider9) {
        int i = 2 % 2;
        StockTradingCustodyViewModel_Factory stockTradingCustodyViewModel_Factory = new StockTradingCustodyViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = WakelockPlusApiCompanioncodec2 + 83;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingCustodyViewModel_Factory;
    }
}
