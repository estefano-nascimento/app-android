package br.com.xpinc.stock.exchange.data;

import kotlin.jvm.functions.Function1;
import rico.com.br.library.bull.socketsdk.data.model.Order;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda17 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ ExchangeOrderDataSourceImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolValueOf = Boolean.valueOf(ExchangeOrderDataSourceImpl.ColorUtils(this.IsEnabledMessageCompanion, (Order) obj));
        int i4 = IsEnabledMessage + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return boolValueOf;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
