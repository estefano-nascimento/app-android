package br.com.xpinc.stock.trading.newturbotrade.presentation;

import android.content.res.Resources;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.trading.custody.domain.StockTradingCustodyInteractor;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTradingTurboAnalytics;
import br.com.xpinc.stock.trading.newturbotrade.domain.StockTurboTradingInteractor;
import br.com.xpinc.stock.trading.newturbotrade.presentation.model.StockTurboTradeUiModel;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockTurboTradingViewModel_Factory implements Factory<StockTurboTradingViewModel> {
    private static int ICustomTabsCallback = 1;
    private static int ICustomTabsCallbackDefault;
    private final Provider<String> ArtificialStackFrames;
    private final Provider<StockTradingTurboAnalytics> ColorUtils;
    private final Provider<BehaviorSubject<Integer>> ColorUtilsCompanion;
    private final Provider<BehaviorSubject<Integer>> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;
    private final Provider<StockTradingCustodyInteractor> IsEnabledMessageCompanion;
    private final Provider<StockTurboTradingInteractor> Messages_gKt;
    private final Provider<BehaviorSubject<Quote>> ToggleMessage;
    private final Provider<BehaviorSubject<Quote>> ToggleMessageCompanion;
    private final Provider<Scheduler> WakelockPlusApi;
    private final Provider<Resources> WakelockPlusApiCodec;
    private final Provider<Scheduler> WakelockPlusApiCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<StockTurboTradeUiModel> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<IReporter> WakelockPlusApiCompanioncodec2;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback + 65;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        StockTurboTradingViewModel stockTurboTradingViewModelColorUtils = ColorUtils();
        int i4 = ICustomTabsCallbackDefault + 123;
        ICustomTabsCallback = i4 % 128;
        int i5 = i4 % 2;
        return stockTurboTradingViewModelColorUtils;
    }

    private StockTurboTradingViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<String> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<BehaviorSubject<Quote>> provider5, Provider<BehaviorSubject<Integer>> provider6, Provider<BehaviorSubject<Integer>> provider7, Provider<StockTradingCustodyInteractor> provider8, Provider<StockTurboTradeUiModel> provider9, Provider<Resources> provider10, Provider<IReporter> provider11, Provider<StockTurboTradingInteractor> provider12, Provider<StockTradingTurboAnalytics> provider13, Provider<XpIncBrandsRepository> provider14, Provider<RemoteConfigRepository> provider15) {
        this.WakelockPlusApi = provider;
        this.WakelockPlusApiCompanion = provider2;
        this.ArtificialStackFrames = provider3;
        this.ToggleMessage = provider4;
        this.ToggleMessageCompanion = provider5;
        this.ColorUtilsCompanion = provider6;
        this.FlutterError = provider7;
        this.IsEnabledMessageCompanion = provider8;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider9;
        this.WakelockPlusApiCodec = provider10;
        this.WakelockPlusApiCompanioncodec2 = provider11;
        this.Messages_gKt = provider12;
        this.ColorUtils = provider13;
        this.IsEnabledMessage = provider14;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider15;
    }

    private StockTurboTradingViewModel ColorUtils() {
        int i = 2 % 2;
        StockTurboTradingViewModel stockTurboTradingViewModel = new StockTurboTradingViewModel(this.WakelockPlusApi.get(), this.WakelockPlusApiCompanion.get(), this.ArtificialStackFrames.get(), this.ToggleMessage.get(), this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.WakelockPlusApiCodec.get(), this.WakelockPlusApiCompanioncodec2.get(), this.Messages_gKt.get(), this.ColorUtils.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        int i2 = ICustomTabsCallback + 9;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingViewModel;
    }

    public static StockTurboTradingViewModel_Factory IsEnabledMessageCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<String> provider3, Provider<BehaviorSubject<Quote>> provider4, Provider<BehaviorSubject<Quote>> provider5, Provider<BehaviorSubject<Integer>> provider6, Provider<BehaviorSubject<Integer>> provider7, Provider<StockTradingCustodyInteractor> provider8, Provider<StockTurboTradeUiModel> provider9, Provider<Resources> provider10, Provider<IReporter> provider11, Provider<StockTurboTradingInteractor> provider12, Provider<StockTradingTurboAnalytics> provider13, Provider<XpIncBrandsRepository> provider14, Provider<RemoteConfigRepository> provider15) {
        int i = 2 % 2;
        StockTurboTradingViewModel_Factory stockTurboTradingViewModel_Factory = new StockTurboTradingViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15);
        int i2 = ICustomTabsCallbackDefault + 35;
        ICustomTabsCallback = i2 % 128;
        int i3 = i2 % 2;
        return stockTurboTradingViewModel_Factory;
    }
}
