package br.com.xpinc.stock.exchange.data;

import br.com.topaz.heartbeat.sensors.a;
import br.com.xpinc.stock.exchange.domain.model.FactorStress;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda5 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FactorStress factorStress = (FactorStress) ExchangeOrderDataSourceImpl.IsEnabledMessage(-2104408484, new Object[]{(rico.com.br.library.bull.socketsdk.data.model.FactorStress) obj}, a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), a.IsEnabledMessageCompanion(), 2104408485, a.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 59 / 0;
        }
        return factorStress;
    }
}
