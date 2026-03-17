package br.com.xpinc.riskgenius.geniusenable.domain;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RiskGeniusEnabledUseCase$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ RiskGeniusEnabledUseCase FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RiskGeniusEnabledUseCase riskGeniusEnabledUseCase = this.FlutterError;
        Boolean bool = (Boolean) obj;
        if (i3 != 0) {
            return RiskGeniusEnabledUseCase.FlutterError(riskGeniusEnabledUseCase, bool);
        }
        RiskGeniusEnabledUseCase.FlutterError(riskGeniusEnabledUseCase, bool);
        throw null;
    }
}
