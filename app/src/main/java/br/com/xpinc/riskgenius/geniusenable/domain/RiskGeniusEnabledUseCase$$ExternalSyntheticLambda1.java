package br.com.xpinc.riskgenius.geniusenable.domain;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RiskGeniusEnabledUseCase$$ExternalSyntheticLambda1 implements Function {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            RiskGeniusEnabledUseCase.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = RiskGeniusEnabledUseCase.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
        int i3 = FlutterError + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }
}
