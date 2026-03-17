package br.com.xpinc.stock.analysis.watchlistdetail.di;

import br.com.xpinc.stock.analysis.watchlistdetail.data.service.WatchlistDetailService;
import br.com.xpinc.stock.analysis.watchlistdetail.di.WatchlistDetailModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class WatchlistDetailModule_Companion_ProvideServiceFactory implements Factory<WatchlistDetailService> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final WatchlistDetailModule.Companion IsEnabledMessage;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            throw null;
        }
        WatchlistDetailService watchlistDetailServiceColorUtils = ColorUtils();
        int i3 = FlutterError + 49;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistDetailServiceColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private WatchlistDetailService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        }
        FlutterError(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static WatchlistDetailService FlutterError(WatchlistDetailModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistDetailService watchlistDetailService = (WatchlistDetailService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistDetailService;
    }
}
