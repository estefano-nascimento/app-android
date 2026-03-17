package br.com.xpinc.stock.analysis.watchlist.create.di;

import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class CreateWatchlistModule_ProvideCreateWatchlistServiceFactory implements Factory<CreateWatchlistService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistServiceIsEnabledMessage;
    }

    private CreateWatchlistModule_ProvideCreateWatchlistServiceFactory(Provider<Retrofit> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private CreateWatchlistService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistServiceColorUtils = ColorUtils(this.ColorUtilsCompanion.get());
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistServiceColorUtils;
    }

    public static CreateWatchlistModule_ProvideCreateWatchlistServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        CreateWatchlistModule_ProvideCreateWatchlistServiceFactory createWatchlistModule_ProvideCreateWatchlistServiceFactory = new CreateWatchlistModule_ProvideCreateWatchlistServiceFactory(provider);
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return createWatchlistModule_ProvideCreateWatchlistServiceFactory;
    }

    private static CreateWatchlistService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistService = (CreateWatchlistService) Preconditions.IsEnabledMessage(CreateWatchlistModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 15;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return createWatchlistService;
        }
        throw null;
    }
}
