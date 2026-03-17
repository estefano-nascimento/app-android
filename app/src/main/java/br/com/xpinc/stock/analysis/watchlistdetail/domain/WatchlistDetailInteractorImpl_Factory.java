package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xpinc.mobile.commons.dynamiclink.data.DynamicLinkRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.platform.PlatformProvider;
import br.com.xpinc.stock.analysis.insight.data.InsightsRepository;
import br.com.xpinc.stock.analysis.watchlistdetail.data.WatchlistDetailRepository;
import br.com.xpinc.stock.exchange.data.ExchangeQuoteDataSource;
import dagger.internal.Factory;
import java.util.Locale;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistDetailInteractorImpl_Factory implements Factory<WatchlistDetailInteractorImpl> {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<PlatformProvider> ColorUtils;
    private final Provider<InsightsRepository> ColorUtilsCompanion;
    private final Provider<ExchangeQuoteDataSource> FlutterError;
    private final Provider<Locale> IsEnabledMessage;
    private final Provider<DynamicLinkRepository> IsEnabledMessageCompanion;
    private final Provider<String> ToggleMessage;
    private final Provider<WatchlistDetailRepository> WakelockPlusApi;
    private final Provider<SelectedFlavor> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailInteractorImpl watchlistDetailInteractorImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = Messages_gKt + 95;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailInteractorImplIsEnabledMessageCompanion;
    }

    private WatchlistDetailInteractorImpl_Factory(Provider<InsightsRepository> provider, Provider<WatchlistDetailRepository> provider2, Provider<String> provider3, Provider<ExchangeQuoteDataSource> provider4, Provider<Locale> provider5, Provider<SelectedFlavor> provider6, Provider<DynamicLinkRepository> provider7, Provider<PlatformProvider> provider8) {
        this.ColorUtilsCompanion = provider;
        this.WakelockPlusApi = provider2;
        this.ToggleMessage = provider3;
        this.FlutterError = provider4;
        this.IsEnabledMessage = provider5;
        this.WakelockPlusApiCompanion = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.ColorUtils = provider8;
    }

    private WatchlistDetailInteractorImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        WatchlistDetailInteractorImpl watchlistDetailInteractorImpl = new WatchlistDetailInteractorImpl(this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = Messages_gKt + 115;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailInteractorImpl;
    }

    public static WatchlistDetailInteractorImpl_Factory ColorUtils(Provider<InsightsRepository> provider, Provider<WatchlistDetailRepository> provider2, Provider<String> provider3, Provider<ExchangeQuoteDataSource> provider4, Provider<Locale> provider5, Provider<SelectedFlavor> provider6, Provider<DynamicLinkRepository> provider7, Provider<PlatformProvider> provider8) {
        int i = 2 % 2;
        WatchlistDetailInteractorImpl_Factory watchlistDetailInteractorImpl_Factory = new WatchlistDetailInteractorImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8);
        int i2 = Messages_gKt + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistDetailInteractorImpl_Factory;
        }
        throw null;
    }
}
