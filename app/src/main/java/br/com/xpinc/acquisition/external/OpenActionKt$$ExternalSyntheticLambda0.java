package br.com.xpinc.acquisition.external;

import android.app.Activity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class OpenActionKt$$ExternalSyntheticLambda0 implements Function0 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Activity ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = OpenActionKt.IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion);
        int i4 = FlutterError + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 59 / 0;
        }
        return unitIsEnabledMessageCompanion;
    }
}
