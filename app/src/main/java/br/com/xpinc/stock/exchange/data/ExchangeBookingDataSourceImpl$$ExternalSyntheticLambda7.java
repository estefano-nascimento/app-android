package br.com.xpinc.stock.exchange.data;

import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda7 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessage = i2 % 128;
        Pair pair = (Pair) obj;
        if (i2 % 2 != 0) {
            ExchangeBookingDataSourceImpl.ColorUtilsCompanion(pair);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Double dColorUtilsCompanion = ExchangeBookingDataSourceImpl.ColorUtilsCompanion(pair);
        int i3 = IsEnabledMessage + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return dColorUtilsCompanion;
    }
}
