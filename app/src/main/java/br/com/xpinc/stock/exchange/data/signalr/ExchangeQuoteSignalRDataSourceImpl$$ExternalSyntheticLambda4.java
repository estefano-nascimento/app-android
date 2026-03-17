package br.com.xpinc.stock.exchange.data.signalr;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda4 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Flowable flowableToggleMessage = ExchangeQuoteSignalRDataSourceImpl.ToggleMessage(this.FlutterError, obj);
        if (i3 != 0) {
            int i4 = 83 / 0;
        }
        return flowableToggleMessage;
    }
}
