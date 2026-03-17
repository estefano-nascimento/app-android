package br.com.xpinc.treasury.summary.di;

import br.com.xpinc.treasury.summary.data.ITreasurySummaryService;
import br.com.xpinc.treasury.summary.di.TreasurySummaryDependenciesModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryDependenciesModule_Companion_ProvideServiceFactory implements Factory<ITreasurySummaryService> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final TreasurySummaryDependenciesModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ITreasurySummaryService iTreasurySummaryServiceColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            iTreasurySummaryServiceColorUtils = ColorUtils();
            int i3 = 35 / 0;
        } else {
            iTreasurySummaryServiceColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryServiceColorUtils;
    }

    private ITreasurySummaryService ColorUtils() {
        ITreasurySummaryService iTreasurySummaryServiceColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iTreasurySummaryServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
            int i3 = 29 / 0;
        } else {
            iTreasurySummaryServiceColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        }
        int i4 = FlutterError + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasurySummaryServiceColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ITreasurySummaryService ColorUtilsCompanion(TreasurySummaryDependenciesModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryService = (ITreasurySummaryService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 35;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasurySummaryService;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
