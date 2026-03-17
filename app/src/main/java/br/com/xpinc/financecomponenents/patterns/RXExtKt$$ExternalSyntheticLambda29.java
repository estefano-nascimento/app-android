package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda29 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ MutableLiveData IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = RXExtKt.ToggleMessageCompanion(this.IsEnabledMessageCompanion);
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 16 / 0;
        }
        return unitToggleMessageCompanion;
    }
}
