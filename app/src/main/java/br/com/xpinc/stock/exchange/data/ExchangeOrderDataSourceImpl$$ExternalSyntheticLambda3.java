package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        StockConnectionStateResult stockConnectionStateResult = (StockConnectionStateResult) obj;
        if (i2 % 2 == 0) {
            ExchangeOrderDataSourceImpl.FlutterError(stockConnectionStateResult);
            throw null;
        }
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultFlutterError = ExchangeOrderDataSourceImpl.FlutterError(stockConnectionStateResult);
        int i3 = FlutterError + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return stockExchangeConnectionStateResultFlutterError;
    }
}
