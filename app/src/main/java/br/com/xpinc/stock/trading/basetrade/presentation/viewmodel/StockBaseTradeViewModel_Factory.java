package br.com.xpinc.stock.trading.basetrade.presentation.viewmodel;

import android.content.res.Resources;
import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Side;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeAnalytics;
import br.com.xpinc.stock.trading.basetrade.domain.StockBaseTradeInteractor;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeInteractor;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import br.com.xpinc.stock.trading.stoptrading.presentation.viewmodel.StopTradeState;
import br.com.xpinc.stock.trading.termtrading.presentation.viewmodel.TermTradeState;
import br.com.xpinc.stock.trading.trade.domain.StockTradingInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.BehaviorSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockBaseTradeViewModel_Factory implements Factory<StockBaseTradeViewModel> {
    private static int ICustomTabsCallbackStub = 1;
    private static int ICustomTabsCallback_Parcel;
    private final Provider<String> ArtificialStackFrames;
    private final Provider<BehaviorSubject<Integer>> ColorUtils;
    private final Provider<StockBaseTradeInteractor> ColorUtilsCompanion;
    private final Provider<MutableLiveData<StopTradeState>> CoroutineDebuggingKt;
    private final Provider<BehaviorSubject<Integer>> FlutterError;
    private final Provider<String> ICustomTabsCallback;
    private final Provider<MutableLiveData<TermTradeState>> ICustomTabsCallbackDefault;
    private final Provider<MutableLiveData<Double>> ICustomTabsCallbackStubProxy;
    private final Provider<MutableLiveData<Double>> IsEnabledMessage;
    private final Provider<StockBaseTradeAnalytics> IsEnabledMessageCompanion;
    private final Provider<BehaviorSubject<Quote>> Messages_gKt;
    private final Provider<Scheduler> ToggleMessage;
    private final Provider<Scheduler> ToggleMessageCompanion;
    private final Provider<BehaviorSubject<Quote>> WakelockPlusApi;
    private final Provider<Resources> WakelockPlusApiCodec;
    private final Provider<StockTradingInteractor> WakelockPlusApiCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<IReporter> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<StockTradingSimpleTradeInteractor> WakelockPlusApiCompanioncodec2;
    private final Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> _BOUNDARY;
    private final Provider<MutableLiveData<Side>> _CREATION;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallback_Parcel + 45;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeViewModel stockBaseTradeViewModelIsEnabledMessage = IsEnabledMessage();
        int i4 = ICustomTabsCallback_Parcel + 81;
        ICustomTabsCallbackStub = i4 % 128;
        if (i4 % 2 != 0) {
            return stockBaseTradeViewModelIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private StockBaseTradeViewModel_Factory(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingInteractor> provider3, Provider<StockBaseTradeInteractor> provider4, Provider<StockTradingSimpleTradeInteractor> provider5, Provider<IReporter> provider6, Provider<Resources> provider7, Provider<StockBaseTradeAnalytics> provider8, Provider<String> provider9, Provider<String> provider10, Provider<BehaviorSubject<Quote>> provider11, Provider<BehaviorSubject<Quote>> provider12, Provider<BehaviorSubject<Integer>> provider13, Provider<BehaviorSubject<Integer>> provider14, Provider<MutableLiveData<Double>> provider15, Provider<MutableLiveData<Double>> provider16, Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> provider17, Provider<MutableLiveData<Side>> provider18, Provider<MutableLiveData<TermTradeState>> provider19, Provider<MutableLiveData<StopTradeState>> provider20, Provider<RemoteConfigRepository> provider21) {
        this.ToggleMessageCompanion = provider;
        this.ToggleMessage = provider2;
        this.WakelockPlusApiCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.WakelockPlusApiCompanioncodec2 = provider5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = provider6;
        this.WakelockPlusApiCodec = provider7;
        this.IsEnabledMessageCompanion = provider8;
        this.ArtificialStackFrames = provider9;
        this.ICustomTabsCallback = provider10;
        this.WakelockPlusApi = provider11;
        this.Messages_gKt = provider12;
        this.ColorUtils = provider13;
        this.FlutterError = provider14;
        this.ICustomTabsCallbackStubProxy = provider15;
        this.IsEnabledMessage = provider16;
        this._BOUNDARY = provider17;
        this._CREATION = provider18;
        this.ICustomTabsCallbackDefault = provider19;
        this.CoroutineDebuggingKt = provider20;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider21;
    }

    private StockBaseTradeViewModel IsEnabledMessage() {
        int i = 2 % 2;
        StockBaseTradeViewModel stockBaseTradeViewModel = new StockBaseTradeViewModel(this.ToggleMessageCompanion.get(), this.ToggleMessage.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApiCompanioncodec2.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda1.get(), this.WakelockPlusApiCodec.get(), this.IsEnabledMessageCompanion.get(), this.ArtificialStackFrames.get(), this.ICustomTabsCallback.get(), this.WakelockPlusApi.get(), this.Messages_gKt.get(), this.ColorUtils.get(), this.FlutterError.get(), this.ICustomTabsCallbackStubProxy.get(), this.IsEnabledMessage.get(), this._BOUNDARY.get(), this._CREATION.get(), this.ICustomTabsCallbackDefault.get(), this.CoroutineDebuggingKt.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get());
        int i2 = ICustomTabsCallbackStub + 119;
        ICustomTabsCallback_Parcel = i2 % 128;
        if (i2 % 2 == 0) {
            return stockBaseTradeViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockBaseTradeViewModel_Factory ColorUtilsCompanion(Provider<Scheduler> provider, Provider<Scheduler> provider2, Provider<StockTradingInteractor> provider3, Provider<StockBaseTradeInteractor> provider4, Provider<StockTradingSimpleTradeInteractor> provider5, Provider<IReporter> provider6, Provider<Resources> provider7, Provider<StockBaseTradeAnalytics> provider8, Provider<String> provider9, Provider<String> provider10, Provider<BehaviorSubject<Quote>> provider11, Provider<BehaviorSubject<Quote>> provider12, Provider<BehaviorSubject<Integer>> provider13, Provider<BehaviorSubject<Integer>> provider14, Provider<MutableLiveData<Double>> provider15, Provider<MutableLiveData<Double>> provider16, Provider<MutableLiveData<StockTradingSimpleTradeUIModel>> provider17, Provider<MutableLiveData<Side>> provider18, Provider<MutableLiveData<TermTradeState>> provider19, Provider<MutableLiveData<StopTradeState>> provider20, Provider<RemoteConfigRepository> provider21) {
        int i = 2 % 2;
        StockBaseTradeViewModel_Factory stockBaseTradeViewModel_Factory = new StockBaseTradeViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11, provider12, provider13, provider14, provider15, provider16, provider17, provider18, provider19, provider20, provider21);
        int i2 = ICustomTabsCallback_Parcel + 79;
        ICustomTabsCallbackStub = i2 % 128;
        int i3 = i2 % 2;
        return stockBaseTradeViewModel_Factory;
    }
}
