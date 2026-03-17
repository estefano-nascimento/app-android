package br.com.xpinc.stock.analysis.watchlist.ordination.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistOrdinationRepositoryImp_Factory implements Factory<WatchlistOrdinationRepositoryImp> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<WatchlistOrdinationService> FlutterError;
    private final Provider<AuthRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WatchlistOrdinationRepositoryImp watchlistOrdinationRepositoryImpColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return watchlistOrdinationRepositoryImpColorUtilsCompanion;
    }

    private WatchlistOrdinationRepositoryImp_Factory(Provider<WatchlistOrdinationService> provider, Provider<AuthRepository> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private WatchlistOrdinationRepositoryImp ColorUtilsCompanion() {
        int i = 2 % 2;
        WatchlistOrdinationRepositoryImp watchlistOrdinationRepositoryImp = new WatchlistOrdinationRepositoryImp(this.FlutterError.get(), this.IsEnabledMessageCompanion.get());
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return watchlistOrdinationRepositoryImp;
    }

    public static WatchlistOrdinationRepositoryImp_Factory IsEnabledMessage(Provider<WatchlistOrdinationService> provider, Provider<AuthRepository> provider2) {
        int i = 2 % 2;
        WatchlistOrdinationRepositoryImp_Factory watchlistOrdinationRepositoryImp_Factory = new WatchlistOrdinationRepositoryImp_Factory(provider, provider2);
        int i2 = ColorUtils + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistOrdinationRepositoryImp_Factory;
        }
        throw null;
    }
}
