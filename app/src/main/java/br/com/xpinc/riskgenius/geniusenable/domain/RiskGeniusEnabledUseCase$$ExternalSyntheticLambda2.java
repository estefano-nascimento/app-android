package br.com.xpinc.riskgenius.geniusenable.domain;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RiskGeniusEnabledUseCase$$ExternalSyntheticLambda2 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ boolean[] IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (Pair) obj);
        int i4 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
