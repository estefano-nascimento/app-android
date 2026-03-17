package br.com.xpinc.treasury.summary.di;

import br.com.xpinc.treasury.summary.data.ITreasurySummaryService;
import br.com.xpinc.treasury.summary.di.WLTreasurySummaryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasurySummaryDependenciesModule_Companion_ProvideServiceFactory implements Factory<ITreasurySummaryService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final WLTreasurySummaryDependenciesModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryServiceColorUtils;
    }

    private ITreasurySummaryService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryServiceColorUtilsCompanion;
    }

    private static ITreasurySummaryService ColorUtilsCompanion(WLTreasurySummaryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (ITreasurySummaryService) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
