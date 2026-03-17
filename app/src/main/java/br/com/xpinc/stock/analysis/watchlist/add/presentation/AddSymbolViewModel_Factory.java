package br.com.xpinc.stock.analysis.watchlist.add.presentation;

import br.com.xpinc.commons.shared.reporter.CrashReporter;
import br.com.xpinc.stock.analysis.watchlist.add.data.AddSymbolRepository;
import br.com.xpinc.stock.analysis.watchlist.add.domain.AddSymbolAnalytics;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AddSymbolViewModel_Factory implements Factory<AddSymbolViewModel> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<PublishSubject<List<QuoteSearchItem>>> ColorUtilsCompanion;
    private final Provider<AddSymbolAnalytics> FlutterError;
    private final Provider<RemoteConfigRepository> IsEnabledMessage;
    private final Provider<Scheduler> IsEnabledMessageCompanion;
    private final Provider<AddSymbolRepository> ToggleMessageCompanion;
    private final Provider<CrashReporter> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AddSymbolViewModel addSymbolViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ToggleMessage + 13;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return addSymbolViewModelIsEnabledMessageCompanion;
    }

    private AddSymbolViewModel_Factory(Provider<AddSymbolRepository> provider, Provider<AddSymbolAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7) {
        this.ToggleMessageCompanion = provider;
        this.FlutterError = provider2;
        this.WakelockPlusApi = provider3;
        this.IsEnabledMessage = provider4;
        this.IsEnabledMessageCompanion = provider5;
        this.ColorUtils = provider6;
        this.ColorUtilsCompanion = provider7;
    }

    private AddSymbolViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        AddSymbolViewModel addSymbolViewModel = new AddSymbolViewModel(this.ToggleMessageCompanion.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessage + 89;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return addSymbolViewModel;
    }

    public static AddSymbolViewModel_Factory ColorUtilsCompanion(Provider<AddSymbolRepository> provider, Provider<AddSymbolAnalytics> provider2, Provider<CrashReporter> provider3, Provider<RemoteConfigRepository> provider4, Provider<Scheduler> provider5, Provider<Scheduler> provider6, Provider<PublishSubject<List<QuoteSearchItem>>> provider7) {
        int i = 2 % 2;
        AddSymbolViewModel_Factory addSymbolViewModel_Factory = new AddSymbolViewModel_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return addSymbolViewModel_Factory;
    }
}
