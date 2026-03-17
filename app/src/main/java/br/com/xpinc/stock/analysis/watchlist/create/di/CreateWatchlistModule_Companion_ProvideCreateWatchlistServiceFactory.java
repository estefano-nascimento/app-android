package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistService;
import br.com.xpinc.stock.analysis.watchlist.create.di.CreateWatchlistModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class CreateWatchlistModule_Companion_ProvideCreateWatchlistServiceFactory implements Factory<CreateWatchlistService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CreateWatchlistModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistServiceColorUtils;
    }

    private CreateWatchlistService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError, this.IsEnabledMessage.get());
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return createWatchlistServiceIsEnabledMessage;
        }
        throw null;
    }

    private static CreateWatchlistService IsEnabledMessage(CreateWatchlistModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistService = (CreateWatchlistService) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistService;
    }
}
