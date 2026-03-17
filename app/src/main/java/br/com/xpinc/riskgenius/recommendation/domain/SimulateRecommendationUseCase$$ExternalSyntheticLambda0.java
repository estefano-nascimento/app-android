package br.com.xpinc.riskgenius.recommendation.domain;

import br.com.xpinc.riskgenius.recommendation.domain.model.RiskSimulateRecommendationContent;
import br.com.xpinc.riskgenius.simulate.model.SimulateResultVO;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SimulateRecommendationUseCase$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RiskSimulateRecommendationContent riskSimulateRecommendationContentColorUtils = SimulateRecommendationUseCase.ColorUtils((SimulateResultVO) obj);
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return riskSimulateRecommendationContentColorUtils;
    }
}
