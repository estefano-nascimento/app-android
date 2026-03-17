package br.com.xpinc.stock.exchange.data;

import java.util.List;
import kotlin.jvm.functions.Function1;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Publisher publisherIsEnabledMessage = ExchangeQuoteDataSourceImpl.IsEnabledMessage((List) obj);
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return publisherIsEnabledMessage;
    }
}
