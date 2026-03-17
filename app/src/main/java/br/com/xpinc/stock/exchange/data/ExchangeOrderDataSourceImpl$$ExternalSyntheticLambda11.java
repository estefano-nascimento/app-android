package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda11 implements Function {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 FlutterError;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Function1 function1 = this.FlutterError;
        if (i3 == 0) {
            return ExchangeOrderDataSourceImpl.ToggleMessageCompanion(function1, obj);
        }
        ExchangeOrderDataSourceImpl.ToggleMessageCompanion(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
