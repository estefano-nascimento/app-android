package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.di;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.service.WatchlistsBottomSheetService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory implements Factory<WatchlistsBottomSheetService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        WatchlistsBottomSheetService watchlistsBottomSheetServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistsBottomSheetServiceIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private WatchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private WatchlistsBottomSheetService IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WatchlistsBottomSheetService watchlistsBottomSheetServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessage.get());
        int i3 = ColorUtilsCompanion + 99;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return watchlistsBottomSheetServiceIsEnabledMessage;
    }

    public static WatchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        WatchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory watchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory = new WatchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlistsBottomSheetRepositoryModuleBuilder_ProvideFeedServiceFactory;
    }

    private static WatchlistsBottomSheetService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatchlistsBottomSheetService watchlistsBottomSheetService = (WatchlistsBottomSheetService) Preconditions.IsEnabledMessage(WatchlistsBottomSheetRepositoryModuleBuilder.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistsBottomSheetService;
    }
}
