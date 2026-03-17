package br.com.xpinc.riskgenius.recommendation.domain;

import br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SimulateRecommendationUseCase$$ExternalSyntheticLambda1 implements Function {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            SimulateRecommendationUseCase.ColorUtils(this.ColorUtils, obj);
            throw null;
        }
        RiskSimulateRecommendationContent riskSimulateRecommendationContentColorUtils = SimulateRecommendationUseCase.ColorUtils(this.ColorUtils, obj);
        int i3 = FlutterError + 121;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return riskSimulateRecommendationContentColorUtils;
        }
        obj2.hashCode();
        throw null;
    }
}
