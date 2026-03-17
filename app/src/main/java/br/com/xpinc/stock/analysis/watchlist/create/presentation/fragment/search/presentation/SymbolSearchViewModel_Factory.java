package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SearchQuoteActivityInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain.SymbolSearchAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SymbolSearchViewModel_Factory implements Factory<SymbolSearchViewModel> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<SymbolSearchAnalytics> ColorUtilsCompanion;
    private final Provider<Scheduler> FlutterError;
    private final Provider<SearchQuoteActivityInteractor> IsEnabledMessage;
    private final Provider<PublishSubject<String>> IsEnabledMessageCompanion;
    private final Provider<PublishSubject<List<QuoteSearchItem>>> Messages_gKt;
    private final Provider<CrashReporter> ToggleMessageCompanion;
    private final Provider<RemoteConfigRepository> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SymbolSearchViewModel symbolSearchViewModelColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return symbolSearchViewModelColorUtilsCompanion;
    }

    private SymbolSearchViewModel_Factory(Provider<SearchQuoteActivityInteractor> provider, Provider<SymbolSearchAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7, Provider<PublishSubject<String>> provider8) {
        this.IsEnabledMessage = provider;
        this.ColorUtilsCompanion = provider2;
        this.ToggleMessageCompanion = provider3;
        this.WakelockPlusApiCompanion = provider4;
        this.FlutterError = provider5;
        this.ColorUtils = provider6;
        this.Messages_gKt = provider7;
        this.IsEnabledMessageCompanion = provider8;
    }

    private SymbolSearchViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        SymbolSearchViewModel symbolSearchViewModel = new SymbolSearchViewModel(this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.ColorUtils.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return symbolSearchViewModel;
    }

    public static SymbolSearchViewModel_Factory IsEnabledMessageCompanion(Provider<SearchQuoteActivityInteractor> provider, Provider<SymbolSearchAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7, Provider<PublishSubject<String>> provider8) {
        int i = 2 % 2;
        SymbolSearchViewModel_Factory symbolSearchViewModel_Factory = new SymbolSearchViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return symbolSearchViewModel_Factory;
    }
}
