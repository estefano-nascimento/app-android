package br.com.xpinc.stock.analysis.watchlist.rename.di;

import br.com.xpinc.stock.analysis.watchlist.rename.data.service.RenameWatchlistService;
import br.com.xpinc.stock.analysis.watchlist.rename.di.RenameWatchlistModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class RenameWatchlistModule_Companion_ProvideAddSymbolServiceFactory implements Factory<RenameWatchlistService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;
    private final RenameWatchlistModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        RenameWatchlistService renameWatchlistServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            renameWatchlistServiceIsEnabledMessage = IsEnabledMessage();
            int i3 = 5 / 0;
        } else {
            renameWatchlistServiceIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return renameWatchlistServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RenameWatchlistService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RenameWatchlistService renameWatchlistServiceColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return renameWatchlistServiceColorUtils;
    }

    private static RenameWatchlistService ColorUtils(RenameWatchlistModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (RenameWatchlistService) objIsEnabledMessage;
        }
        throw null;
    }
}
