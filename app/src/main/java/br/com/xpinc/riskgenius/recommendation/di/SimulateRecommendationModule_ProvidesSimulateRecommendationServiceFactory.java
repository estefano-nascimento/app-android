package br.com.xpinc.riskgenius.recommendation.di;

import br.com.xpinc.riskgenius.simulate.service.SimulateApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes8.dex */
public final class SimulateRecommendationModule_ProvidesSimulateRecommendationServiceFactory implements Factory<SimulateApi> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Retrofit> IsEnabledMessage;
    private final SimulateRecommendationModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private SimulateApi ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion, this.IsEnabledMessage.get());
        throw null;
    }

    private static SimulateApi IsEnabledMessage(SimulateRecommendationModule simulateRecommendationModule, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SimulateApi simulateApi = (SimulateApi) Preconditions.IsEnabledMessage(simulateRecommendationModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 75;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return simulateApi;
    }
}
