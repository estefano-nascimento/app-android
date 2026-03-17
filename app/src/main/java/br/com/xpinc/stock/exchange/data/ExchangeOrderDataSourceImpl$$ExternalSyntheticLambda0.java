package br.com.xpinc.stock.exchange.data;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ ExchangeOrderDataSourceImpl FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List listIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            listIsEnabledMessage = ExchangeOrderDataSourceImpl.IsEnabledMessage(this.FlutterError, (List) obj);
            int i3 = 40 / 0;
        } else {
            listIsEnabledMessage = ExchangeOrderDataSourceImpl.IsEnabledMessage(this.FlutterError, (List) obj);
        }
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return listIsEnabledMessage;
        }
        throw null;
    }
}
