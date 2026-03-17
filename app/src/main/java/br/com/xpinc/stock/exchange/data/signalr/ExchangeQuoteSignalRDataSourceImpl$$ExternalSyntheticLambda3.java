package br.com.xpinc.stock.exchange.data.signalr;

import io.reactivex.Completable;
import io.reactivex.Flowable;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ ExchangeQuoteSignalRDataSourceImpl ColorUtilsCompanion;
    public final /* synthetic */ List IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (Completable) obj);
            throw null;
        }
        Flowable flowableColorUtilsCompanion = ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, (Completable) obj);
        int i3 = IsEnabledMessage + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return flowableColorUtilsCompanion;
    }
}
