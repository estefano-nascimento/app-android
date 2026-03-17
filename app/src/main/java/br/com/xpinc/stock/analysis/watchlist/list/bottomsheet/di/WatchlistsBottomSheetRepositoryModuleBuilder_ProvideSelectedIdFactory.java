package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory implements Factory<String> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<WatchlistsBottomSheetFragment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return strIsEnabledMessage;
    }

    private WatchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory(Provider<WatchlistsBottomSheetFragment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static WatchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory FlutterError(Provider<WatchlistsBottomSheetFragment> provider) {
        int i = 2 % 2;
        WatchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory watchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory = new WatchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory(provider);
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return watchlistsBottomSheetRepositoryModuleBuilder_ProvideSelectedIdFactory;
    }

    private static String IsEnabledMessageCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(WatchlistsBottomSheetRepositoryModuleBuilder.IsEnabledMessage(watchlistsBottomSheetFragment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (String) objIsEnabledMessage;
        }
        int i4 = 19 / 0;
        return (String) objIsEnabledMessage;
    }
}
