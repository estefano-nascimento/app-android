package br.com.xpinc.mobile.soma.toast;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SomaXpToast$$ExternalSyntheticLambda0 implements Function0 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = SomaXpToast.ColorUtils();
        int i4 = ColorUtilsCompanion + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 77 / 0;
        }
        return unitColorUtils;
    }
}
