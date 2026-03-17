package br.com.xpinc.treasury.summary.di;

import br.com.xpinc.treasury.summary.data.ITreasurySummaryService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
public final class WLTreasurySummaryDependenciesModule_ProvideServiceFactory implements Factory<ITreasurySummaryService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iTreasurySummaryServiceIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ITreasurySummaryService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryServiceIsEnabledMessage = IsEnabledMessage(this.FlutterError.get());
        int i4 = IsEnabledMessage + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iTreasurySummaryServiceIsEnabledMessage;
        }
        throw null;
    }

    private static ITreasurySummaryService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySummaryService iTreasurySummaryService = (ITreasurySummaryService) Preconditions.IsEnabledMessage(WLTreasurySummaryDependenciesModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySummaryService;
    }
}
