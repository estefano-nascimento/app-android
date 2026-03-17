package br.com.xpinc.stock.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.domain.StockMarketInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class StockMarketViewModel_Factory implements Factory<StockMarketViewModel> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCodec;
    private final Provider<StockMarketInteractor> ColorUtils;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<PublishSubject<Boolean>> IsEnabledMessage;
    private final Provider<CrashReporter> IsEnabledMessageCompanion;
    private final Provider<PublishSubject<Boolean>> Messages_gKt;
    private final Provider<PublishSubject<Boolean>> ToggleMessage;
    private final Provider<PublishSubject<Boolean>> ToggleMessageCompanion;
    private final Provider<PublishSubject<Boolean>> WakelockPlusApi;
    private final Provider<PublishSubject<Boolean>> WakelockPlusApiCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        StockMarketViewModel stockMarketViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCodec + 77;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return stockMarketViewModelIsEnabledMessageCompanion;
    }

    private StockMarketViewModel_Factory(Provider<PublishSubject<Boolean>> provider, Provider<PublishSubject<Boolean>> provider2, Provider<PublishSubject<Boolean>> provider3, Provider<PublishSubject<Boolean>> provider4, Provider<PublishSubject<Boolean>> provider5, Provider<PublishSubject<Boolean>> provider6, Provider<Scheduler> provider7, Provider<Scheduler> provider8, Provider<StockMarketInteractor> provider9, Provider<RemoteConfigRepository> provider10, Provider<CrashReporter> provider11) {
        this.IsEnabledMessage = provider;
        this.ToggleMessageCompanion = provider2;
        this.ToggleMessage = provider3;
        this.WakelockPlusApi = provider4;
        this.Messages_gKt = provider5;
        this.WakelockPlusApiCompanion = provider6;
        this.FlutterError = provider7;
        this.ColorUtilsCompanion = provider8;
        this.ColorUtils = provider9;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = provider10;
        this.IsEnabledMessageCompanion = provider11;
    }

    private StockMarketViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        StockMarketViewModel stockMarketViewModel = new StockMarketViewModel(this.IsEnabledMessage.get(), this.ToggleMessageCompanion.get(), this.ToggleMessage.get(), this.WakelockPlusApi.get(), this.Messages_gKt.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return stockMarketViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static StockMarketViewModel_Factory IsEnabledMessage(Provider<PublishSubject<Boolean>> provider, Provider<PublishSubject<Boolean>> provider2, Provider<PublishSubject<Boolean>> provider3, Provider<PublishSubject<Boolean>> provider4, Provider<PublishSubject<Boolean>> provider5, Provider<PublishSubject<Boolean>> provider6, Provider<Scheduler> provider7, Provider<Scheduler> provider8, Provider<StockMarketInteractor> provider9, Provider<RemoteConfigRepository> provider10, Provider<CrashReporter> provider11) {
        int i = 2 % 2;
        StockMarketViewModel_Factory stockMarketViewModel_Factory = new StockMarketViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10, provider11);
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 15 / 0;
        }
        return stockMarketViewModel_Factory;
    }
}
