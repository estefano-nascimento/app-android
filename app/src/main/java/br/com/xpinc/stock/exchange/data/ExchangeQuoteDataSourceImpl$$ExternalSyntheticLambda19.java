package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDataSourceImpl$$ExternalSyntheticLambda19 implements Predicate {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        if (i3 != 0) {
            return ExchangeQuoteDataSourceImpl.ColorUtils(function1, obj);
        }
        ExchangeQuoteDataSourceImpl.ColorUtils(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
