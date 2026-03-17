package br.com.xpinc.stock.analysis.watchlist.create.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchListViewModel_Factory implements Factory<CreateWatchListViewModel> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<CreateWatchlistAnalytics> ColorUtilsCompanion;
    private final Provider<RemoteConfigRepository> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<PublishSubject<List<QuoteSearchItem>>> IsEnabledMessageCompanion;
    private final Provider<CrashReporter> Messages_gKt;
    private final Provider<CreateWatchlistRepository> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchListViewModel createWatchListViewModelColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 1 / 0;
        }
        return createWatchListViewModelColorUtils;
    }

    private CreateWatchListViewModel_Factory(Provider<CreateWatchlistRepository> provider, Provider<CreateWatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7) {
        this.WakelockPlusApi = provider;
        this.ColorUtilsCompanion = provider2;
        this.Messages_gKt = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessage = provider5;
        this.ColorUtils = provider6;
        this.IsEnabledMessageCompanion = provider7;
    }

    private CreateWatchListViewModel ColorUtils() {
        int i = 2 % 2;
        CreateWatchListViewModel createWatchListViewModel = new CreateWatchListViewModel(this.WakelockPlusApi.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return createWatchListViewModel;
    }

    public static CreateWatchListViewModel_Factory ColorUtils(Provider<CreateWatchlistRepository> provider, Provider<CreateWatchlistAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7) {
        int i = 2 % 2;
        CreateWatchListViewModel_Factory createWatchListViewModel_Factory = new CreateWatchListViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return createWatchListViewModel_Factory;
        }
        throw null;
    }
}
