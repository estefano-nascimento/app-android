package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda25 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final /* synthetic */ MutableLiveData IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = RXExtKt.ToggleMessage(this.IsEnabledMessageCompanion);
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return unitToggleMessage;
    }
}
