package br.com.xpinc.stock.searchasset.presentation;

import br.com.xpinc.stock.searchasset.domain.SearchAssetAnalytics;
import br.com.xpinc.stock.searchasset.domain.SearchAssetInteractor;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class SearchAssetViewModel_Factory implements Factory<SearchAssetViewModel> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<SearchAssetAnalytics> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<SearchAssetInteractor> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SearchAssetViewModel searchAssetViewModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanion + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return searchAssetViewModelIsEnabledMessageCompanion;
    }

    private SearchAssetViewModel_Factory(Provider<SearchAssetInteractor> provider, Provider<SearchAssetAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtilsCompanion = provider4;
    }

    private SearchAssetViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SearchAssetViewModel searchAssetViewModel = new SearchAssetViewModel(this.IsEnabledMessageCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return searchAssetViewModel;
    }

    public static SearchAssetViewModel_Factory IsEnabledMessage(Provider<SearchAssetInteractor> provider, Provider<SearchAssetAnalytics> provider2, Provider<Scheduler> provider3, Provider<Scheduler> provider4) {
        int i = 2 % 2;
        SearchAssetViewModel_Factory searchAssetViewModel_Factory = new SearchAssetViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApiCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 6 / 0;
        }
        return searchAssetViewModel_Factory;
    }
}
