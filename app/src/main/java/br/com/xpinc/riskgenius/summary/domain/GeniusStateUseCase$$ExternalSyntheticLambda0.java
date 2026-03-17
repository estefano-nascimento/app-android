package br.com.xpinc.riskgenius.summary.domain;

import br.com.xpinc.riskgenius.simulate.domain.model.GeniusState;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class GeniusStateUseCase$$ExternalSyntheticLambda0 implements Callable {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ GeniusStateUseCase ColorUtilsCompanion;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        GeniusState geniusStateColorUtilsCompanion = GeniusStateUseCase.ColorUtilsCompanion(this.ColorUtilsCompanion);
        int i4 = FlutterError + 13;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
        return geniusStateColorUtilsCompanion;
    }
}
