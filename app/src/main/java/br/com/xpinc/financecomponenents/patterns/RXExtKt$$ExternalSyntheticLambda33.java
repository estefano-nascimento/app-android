package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda33 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ MutableLiveData FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unitWakelockPlusApi;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            unitWakelockPlusApi = RXExtKt.WakelockPlusApi(this.FlutterError);
            int i3 = 63 / 0;
        } else {
            unitWakelockPlusApi = RXExtKt.WakelockPlusApi(this.FlutterError);
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unitWakelockPlusApi;
        }
        throw null;
    }
}
