package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda21 implements Function {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteIsEnabledMessageCompanion = ExchangeQuoteDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, obj);
        int i4 = FlutterError + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return quoteIsEnabledMessageCompanion;
    }
}
