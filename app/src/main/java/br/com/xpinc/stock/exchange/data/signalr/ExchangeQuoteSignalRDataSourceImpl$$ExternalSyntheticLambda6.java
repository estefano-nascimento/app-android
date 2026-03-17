package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import io.reactivex.CompletableSource;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda6 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceColorUtils = ExchangeQuoteSignalRDataSourceImpl.ColorUtils((StockConnectionResult) obj);
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 5;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return completableSourceColorUtils;
    }
}
