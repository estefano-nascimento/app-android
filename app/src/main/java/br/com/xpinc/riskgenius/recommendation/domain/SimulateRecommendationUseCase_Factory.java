package br.com.xpinc.riskgenius.recommendation.domain;

import br.com.xpinc.riskgenius.simulate.ISimulateRepository;
import dagger.internal.Factory;
import io.reactivex.Scheduler;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class SimulateRecommendationUseCase_Factory implements Factory<SimulateRecommendationUseCase> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Scheduler> ColorUtilsCompanion;
    private final Provider<ISimulateRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private SimulateRecommendationUseCase ColorUtilsCompanion() {
        int i = 2 % 2;
        SimulateRecommendationUseCase simulateRecommendationUseCase = new SimulateRecommendationUseCase(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 49;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return simulateRecommendationUseCase;
    }
}
