package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda4 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        StockExchangeConnectionStateResult stockExchangeConnectionStateResultColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stockExchangeConnectionStateResultColorUtilsCompanion = ExchangeOrderDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
            int i3 = 42 / 0;
        } else {
            stockExchangeConnectionStateResultColorUtilsCompanion = ExchangeOrderDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, obj);
        }
        int i4 = IsEnabledMessage + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockExchangeConnectionStateResultColorUtilsCompanion;
        }
        throw null;
    }
}
