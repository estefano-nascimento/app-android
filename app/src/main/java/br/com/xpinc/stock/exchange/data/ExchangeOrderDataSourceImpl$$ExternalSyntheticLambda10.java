package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Limit;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda10 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        List list = (List) obj;
        if (i2 % 2 != 0) {
            ExchangeOrderDataSourceImpl.IsEnabledMessage(list);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Limit limitIsEnabledMessage = ExchangeOrderDataSourceImpl.IsEnabledMessage(list);
        int i3 = IsEnabledMessageCompanion + 93;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return limitIsEnabledMessage;
    }
}
