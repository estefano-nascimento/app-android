package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda11 implements Function {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return ExchangeQuoteDataSourceImpl.IsEnabledMessage(function1, obj);
        }
        ExchangeQuoteDataSourceImpl.IsEnabledMessage(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
