package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda27 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ MutableLiveData IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = RXExtKt.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        int i4 = ColorUtils + 79;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
