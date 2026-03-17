package br.com.xpinc.stock.exchange.data;

import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeBookingDataSourceImpl$$ExternalSyntheticLambda6 implements Predicate {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = ExchangeBookingDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, obj);
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return zIsEnabledMessageCompanion;
    }
}
