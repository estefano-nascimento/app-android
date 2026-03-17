package br.com.xpinc.stock.analysis.watchlist.rename.di;

import br.com.xpinc.stock.analysis.watchlist.rename.data.service.RenameWatchlistService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class RenameWatchlistModule_ProvideAddSymbolServiceFactory implements Factory<RenameWatchlistService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private RenameWatchlistModule_ProvideAddSymbolServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessage = provider;
    }

    private RenameWatchlistService IsEnabledMessageCompanion() {
        RenameWatchlistService renameWatchlistServiceFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            renameWatchlistServiceFlutterError = FlutterError(this.IsEnabledMessage.get());
            int i3 = 34 / 0;
        } else {
            renameWatchlistServiceFlutterError = FlutterError(this.IsEnabledMessage.get());
        }
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return renameWatchlistServiceFlutterError;
    }

    public static RenameWatchlistModule_ProvideAddSymbolServiceFactory IsEnabledMessage(Provider<Retrofit> provider) {
        int i = 2 % 2;
        RenameWatchlistModule_ProvideAddSymbolServiceFactory renameWatchlistModule_ProvideAddSymbolServiceFactory = new RenameWatchlistModule_ProvideAddSymbolServiceFactory(provider);
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return renameWatchlistModule_ProvideAddSymbolServiceFactory;
    }

    private static RenameWatchlistService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(RenameWatchlistModule.IsEnabledMessageCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (RenameWatchlistService) objIsEnabledMessage;
        }
        int i4 = 80 / 0;
        return (RenameWatchlistService) objIsEnabledMessage;
    }
}
