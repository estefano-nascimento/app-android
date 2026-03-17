package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda10 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ MutableLiveData ColorUtils;
    public final /* synthetic */ int ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            RXExtKt.FlutterError(this.ColorUtils, this.ColorUtilsCompanion);
            throw null;
        }
        Unit unitFlutterError = RXExtKt.FlutterError(this.ColorUtils, this.ColorUtilsCompanion);
        int i3 = IsEnabledMessageCompanion + 85;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 63 / 0;
        }
        return unitFlutterError;
    }
}
