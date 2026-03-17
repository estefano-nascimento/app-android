package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.service.WatchlistsBottomSheetService;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di.WatchlistsBottomSheetRepositoryModuleBuilder;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistsBottomSheetRepositoryModuleBuilder_Companion_ProvideFeedServiceFactory implements Factory<WatchlistsBottomSheetService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> FlutterError;
    private final WatchlistsBottomSheetRepositoryModuleBuilder.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private WatchlistsBottomSheetService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        }
        FlutterError(this.IsEnabledMessage, this.FlutterError.get());
        throw null;
    }

    private static WatchlistsBottomSheetService FlutterError(WatchlistsBottomSheetRepositoryModuleBuilder.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (WatchlistsBottomSheetService) objIsEnabledMessage;
        }
        int i4 = 11 / 0;
        return (WatchlistsBottomSheetService) objIsEnabledMessage;
    }
}
