package br.com.xpinc.stock.exchange.data.signalr;

import io.reactivex.CompletableSource;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda7 implements Function {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceMessages_gKt = ExchangeQuoteSignalRDataSourceImpl.Messages_gKt(this.IsEnabledMessage, obj);
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        return completableSourceMessages_gKt;
    }
}
