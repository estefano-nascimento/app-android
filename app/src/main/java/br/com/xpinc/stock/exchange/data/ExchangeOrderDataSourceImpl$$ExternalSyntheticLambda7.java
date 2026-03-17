package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.FactorStress;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeOrderDataSourceImpl$$ExternalSyntheticLambda7 implements Function1 {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FactorStress factorStressColorUtilsCompanion = ExchangeOrderDataSourceImpl.ColorUtilsCompanion((rico.com.br.library.bull.socketsdk.data.model.FactorStress) obj);
        int i4 = ColorUtilsCompanion + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return factorStressColorUtilsCompanion;
    }
}
