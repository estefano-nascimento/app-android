package br.com.xpinc.financecomponenents.patterns;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda11 implements Consumer {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            RXExtKt.WakelockPlusApiCodec(this.IsEnabledMessage, obj);
            int i3 = 73 / 0;
        } else {
            RXExtKt.WakelockPlusApiCodec(this.IsEnabledMessage, obj);
        }
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
