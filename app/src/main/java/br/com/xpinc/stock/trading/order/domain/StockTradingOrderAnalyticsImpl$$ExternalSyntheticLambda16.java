package br.com.xpinc.stock.trading.order.domain;

import android.os.Bundle;
import br.com.topaz.heartbeat.sensors.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda16 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        Bundle bundle = (Bundle) obj;
        Object[] objArr = new Object[1];
        if (i2 % 2 == 0) {
            objArr[0] = bundle;
            unit = (Unit) StockTradingOrderAnalyticsImpl.ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 275699513, objArr, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -275699510);
            int i3 = 45 / 0;
        } else {
            objArr[0] = bundle;
            unit = (Unit) StockTradingOrderAnalyticsImpl.ColorUtilsCompanion(a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 275699513, objArr, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), -275699510);
        }
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }
}
