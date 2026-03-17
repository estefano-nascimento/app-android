package br.com.xpinc.stock.analysis.watchlist.list.data;

import android.content.SharedPreferences;
import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.stock.analysis.watchlist.list.data.service.WatchlistService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class WatchlistRepositoryImp_Factory implements Factory<WatchlistRepositoryImp> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<AuthRepository> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<WatchlistService> FlutterError;
    private final Provider<SharedPreferences> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistRepositoryImp watchlistRepositoryImpColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 67;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return watchlistRepositoryImpColorUtils;
    }

    private WatchlistRepositoryImp_Factory(Provider<WatchlistService> provider, Provider<CustomerCache> provider2, Provider<SharedPreferences> provider3, Provider<AuthRepository> provider4) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
        this.IsEnabledMessage = provider3;
        this.ColorUtils = provider4;
    }

    private WatchlistRepositoryImp ColorUtils() {
        int i = 2 % 2;
        WatchlistRepositoryImp watchlistRepositoryImp = new WatchlistRepositoryImp(this.FlutterError.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = IsEnabledMessageCompanion + 117;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistRepositoryImp;
        }
        throw null;
    }

    public static WatchlistRepositoryImp_Factory IsEnabledMessageCompanion(Provider<WatchlistService> provider, Provider<CustomerCache> provider2, Provider<SharedPreferences> provider3, Provider<AuthRepository> provider4) {
        int i = 2 % 2;
        WatchlistRepositoryImp_Factory watchlistRepositoryImp_Factory = new WatchlistRepositoryImp_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistRepositoryImp_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
