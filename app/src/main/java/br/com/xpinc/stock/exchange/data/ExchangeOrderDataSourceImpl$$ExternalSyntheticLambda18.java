package br.com.xpinc.stock.exchange.data;

import br.com.topaz.heartbeat.sensors.a;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda18 implements Predicate {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) ExchangeOrderDataSourceImpl.IsEnabledMessage(1412581584, new Object[]{this.ColorUtilsCompanion, obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -1412581579, a.IsEnabledMessageCompanion())).booleanValue();
        int i4 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }
}
