package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeGraphDataSourceImpl$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return ExchangeGraphDataSourceImpl.IsEnabledMessageCompanion(function1, obj);
        }
        ExchangeGraphDataSourceImpl.IsEnabledMessageCompanion(function1, obj);
        throw null;
    }
}
