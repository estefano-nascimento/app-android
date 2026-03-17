package br.com.xpinc.stock.exchange.data.signalr;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda2 implements Consumer {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessage(this.ColorUtils, obj);
        int i4 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
