package br.com.xpinc.riskgenius.geniusenable.domain;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class RiskGeniusEnabledUseCase$$ExternalSyntheticLambda3 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(this.ColorUtils, obj);
            throw null;
        }
        Boolean boolIsEnabledMessageCompanion = RiskGeniusEnabledUseCase.IsEnabledMessageCompanion(this.ColorUtils, obj);
        int i3 = FlutterError + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return boolIsEnabledMessageCompanion;
    }
}
