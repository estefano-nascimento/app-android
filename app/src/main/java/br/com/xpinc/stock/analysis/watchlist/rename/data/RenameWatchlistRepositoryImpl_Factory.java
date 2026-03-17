package br.com.xpinc.stock.analysis.watchlist.rename.data;

import br.com.xpinc.commons.shared.repositories.auth.AuthRepository;
import br.com.xpinc.stock.analysis.watchlist.rename.data.service.RenameWatchlistService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RenameWatchlistRepositoryImpl_Factory implements Factory<RenameWatchlistRepositoryImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<RenameWatchlistService> ColorUtilsCompanion;
    private final Provider<AuthRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RenameWatchlistRepositoryImpl renameWatchlistRepositoryImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return renameWatchlistRepositoryImplIsEnabledMessageCompanion;
    }

    private RenameWatchlistRepositoryImpl_Factory(Provider<RenameWatchlistService> provider, Provider<AuthRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private RenameWatchlistRepositoryImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RenameWatchlistRepositoryImpl renameWatchlistRepositoryImpl = new RenameWatchlistRepositoryImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return renameWatchlistRepositoryImpl;
        }
        throw null;
    }

    public static RenameWatchlistRepositoryImpl_Factory IsEnabledMessageCompanion(Provider<RenameWatchlistService> provider, Provider<AuthRepository> provider2) {
        int i = 2 % 2;
        RenameWatchlistRepositoryImpl_Factory renameWatchlistRepositoryImpl_Factory = new RenameWatchlistRepositoryImpl_Factory(provider, provider2);
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return renameWatchlistRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
