package br.com.xpinc.riskgenius.geniusenable.domain;

import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RiskGeniusEnabledUseCase$$ExternalSyntheticLambda4 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ RiskGeniusEnabledUseCase IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(this.IsEnabledMessage, (Throwable) obj);
        int i3 = ColorUtils + 101;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return boolIsEnabledMessageCompanion;
        }
        throw null;
    }
}
