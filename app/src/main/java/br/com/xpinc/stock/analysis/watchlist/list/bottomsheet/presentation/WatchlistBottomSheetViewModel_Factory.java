package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistBottomSheetViewModel_Factory implements Factory<WatchlistBottomSheetViewModel> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    private final Provider<Scheduler> ColorUtils;
    private final Provider<String> FlutterError;
    private final Provider<Scheduler> IsEnabledMessage;
    private final Provider<WatchlistsBottomSheetRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModelIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistBottomSheetViewModelIsEnabledMessage = IsEnabledMessage();
            int i3 = 24 / 0;
        } else {
            watchlistBottomSheetViewModelIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtilsCompanion + 119;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistBottomSheetViewModelIsEnabledMessage;
        }
        throw null;
    }

    private WatchlistBottomSheetViewModel_Factory(Provider<WatchlistsBottomSheetRepository> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<String> provider4) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
        this.FlutterError = provider4;
    }

    private WatchlistBottomSheetViewModel IsEnabledMessage() {
        int i = 2 % 2;
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModel = new WatchlistBottomSheetViewModel(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistBottomSheetViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistBottomSheetViewModel_Factory IsEnabledMessageCompanion(Provider<WatchlistsBottomSheetRepository> provider, Provider<Scheduler> provider2, Provider<Scheduler> provider3, Provider<String> provider4) {
        int i = 2 % 2;
        WatchlistBottomSheetViewModel_Factory watchlistBottomSheetViewModel_Factory = new WatchlistBottomSheetViewModel_Factory(provider, provider2, provider3, provider4);
        int i2 = ToggleMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistBottomSheetViewModel_Factory;
        }
        throw null;
    }
}
