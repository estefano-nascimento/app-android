package br.com.xpinc.riskgenius.recommendation.di;

import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import br.com.xpinc.riskgenius.simulate.service.SimulateApi;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SimulateRecommendationModule_ProvidesSimulateRecommendationRepositoryFactory implements Factory<ISimulateRepository> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final SimulateRecommendationModule ColorUtils;
    private final Provider<SimulateApi> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ISimulateRepository iSimulateRepositoryColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iSimulateRepositoryColorUtilsCompanion;
        }
        throw null;
    }

    private ISimulateRepository ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ISimulateRepository iSimulateRepositoryIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ColorUtils, this.FlutterError.get());
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return iSimulateRepositoryIsEnabledMessageCompanion;
    }

    private static ISimulateRepository IsEnabledMessageCompanion(SimulateRecommendationModule simulateRecommendationModule, SimulateApi simulateApi) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ISimulateRepository iSimulateRepository = (ISimulateRepository) Preconditions.IsEnabledMessage(simulateRecommendationModule.ColorUtilsCompanion(simulateApi), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iSimulateRepository;
    }
}
