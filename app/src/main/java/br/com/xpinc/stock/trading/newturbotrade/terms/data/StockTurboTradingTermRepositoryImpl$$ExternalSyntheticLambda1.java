package br.com.xpinc.stock.trading.newturbotrade.terms.data;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class StockTurboTradingTermRepositoryImpl$$ExternalSyntheticLambda1 implements Function {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 ColorUtilsCompanion;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        Boolean boolIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            boolIsEnabledMessage = StockTurboTradingTermRepositoryImpl.IsEnabledMessage(this.ColorUtilsCompanion, obj);
            int i3 = 73 / 0;
        } else {
            boolIsEnabledMessage = StockTurboTradingTermRepositoryImpl.IsEnabledMessage(this.ColorUtilsCompanion, obj);
        }
        int i4 = IsEnabledMessageCompanion + 17;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return boolIsEnabledMessage;
        }
        throw null;
    }
}
