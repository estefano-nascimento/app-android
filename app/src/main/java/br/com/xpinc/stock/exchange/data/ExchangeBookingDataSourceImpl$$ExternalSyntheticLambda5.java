package br.com.xpinc.stock.exchange.data;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda5 implements Function1 {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = ExchangeBookingDataSourceImpl.IsEnabledMessageCompanion((Pair) obj);
        if (i3 != 0) {
            return Boolean.valueOf(zIsEnabledMessageCompanion);
        }
        int i4 = 73 / 0;
        return Boolean.valueOf(zIsEnabledMessageCompanion);
    }
}
