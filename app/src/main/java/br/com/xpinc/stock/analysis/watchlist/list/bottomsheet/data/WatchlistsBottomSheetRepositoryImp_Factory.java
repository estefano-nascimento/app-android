package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.service.WatchlistsBottomSheetService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistsBottomSheetRepositoryImp_Factory implements Factory<WatchlistsBottomSheetRepositoryImp> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<WatchlistsBottomSheetService> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private WatchlistsBottomSheetRepositoryImp_Factory(Provider<WatchlistsBottomSheetService> provider) {
        this.ColorUtils = provider;
    }

    private WatchlistsBottomSheetRepositoryImp ColorUtilsCompanion() {
        int i = 2 % 2;
        WatchlistsBottomSheetRepositoryImp watchlistsBottomSheetRepositoryImp = new WatchlistsBottomSheetRepositoryImp(this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistsBottomSheetRepositoryImp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static WatchlistsBottomSheetRepositoryImp_Factory ColorUtilsCompanion(Provider<WatchlistsBottomSheetService> provider) {
        int i = 2 % 2;
        WatchlistsBottomSheetRepositoryImp_Factory watchlistsBottomSheetRepositoryImp_Factory = new WatchlistsBottomSheetRepositoryImp_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistsBottomSheetRepositoryImp_Factory;
    }
}
