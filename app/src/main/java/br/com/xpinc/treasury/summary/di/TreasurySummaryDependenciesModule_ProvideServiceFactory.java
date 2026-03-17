package br.com.xpinc.treasury.summary.di;

import br.com.xpinc.treasury.summary.data.ITreasurySummaryService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryDependenciesModule_ProvideServiceFactory implements Factory<ITreasurySummaryService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 7;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryServiceFlutterError;
    }

    private ITreasurySummaryService FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.FlutterError.get());
            throw null;
        }
        ITreasurySummaryService iTreasurySummaryServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError.get());
        int i3 = ColorUtilsCompanion + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iTreasurySummaryServiceIsEnabledMessageCompanion;
    }

    private static ITreasurySummaryService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryService = (ITreasurySummaryService) Preconditions.IsEnabledMessage(TreasurySummaryDependenciesModule.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryService;
    }
}
