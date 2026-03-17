package br.com.xpinc.stock.analysis.watchlist.create.data;

import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchlistRepositoryImpl_Factory implements Factory<CreateWatchlistRepositoryImpl> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<CreateWatchlistService> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistRepositoryImpl createWatchlistRepositoryImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return createWatchlistRepositoryImplColorUtilsCompanion;
        }
        throw null;
    }

    private CreateWatchlistRepositoryImpl_Factory(Provider<CreateWatchlistService> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private CreateWatchlistRepositoryImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CreateWatchlistRepositoryImpl createWatchlistRepositoryImpl = new CreateWatchlistRepositoryImpl(this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return createWatchlistRepositoryImpl;
    }

    public static CreateWatchlistRepositoryImpl_Factory FlutterError(Provider<CreateWatchlistService> provider) {
        int i = 2 % 2;
        CreateWatchlistRepositoryImpl_Factory createWatchlistRepositoryImpl_Factory = new CreateWatchlistRepositoryImpl_Factory(provider);
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return createWatchlistRepositoryImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
