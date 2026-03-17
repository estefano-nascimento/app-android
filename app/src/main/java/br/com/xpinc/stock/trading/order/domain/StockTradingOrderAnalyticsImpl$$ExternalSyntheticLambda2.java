package br.com.xpinc.stock.trading.order.domain;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class StockTradingOrderAnalyticsImpl$$ExternalSyntheticLambda2 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = StockTradingOrderAnalyticsImpl.ToggleMessageCompanion((Bundle) obj);
        int i4 = IsEnabledMessageCompanion + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unitToggleMessageCompanion;
        }
        throw null;
    }
}
