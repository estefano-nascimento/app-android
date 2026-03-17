package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda8 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double dMessages_gKt = ExchangeBookingDataSourceImpl.Messages_gKt(this.IsEnabledMessageCompanion, obj);
        int i4 = IsEnabledMessage + 1;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return dMessages_gKt;
    }
}
