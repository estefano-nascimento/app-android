package br.com.xpinc.stock.exchange.data;

import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDetailDataSourceImpl$$ExternalSyntheticLambda3 implements Function {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = ExchangeQuoteDetailDataSourceImpl.FlutterError(this.IsEnabledMessageCompanion, obj);
        int i4 = IsEnabledMessage + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
