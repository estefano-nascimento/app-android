package br.com.xpinc.stock.exchange.data;

import io.reactivex.SingleSource;
import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeQuoteDetailDataSourceImpl$$ExternalSyntheticLambda2 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ ExchangeQuoteDetailDataSourceImpl ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            ExchangeQuoteDetailDataSourceImpl.ColorUtils(this.ColorUtilsCompanion, (Response) obj);
            throw null;
        }
        SingleSource singleSourceColorUtils = ExchangeQuoteDetailDataSourceImpl.ColorUtils(this.ColorUtilsCompanion, (Response) obj);
        int i3 = FlutterError + 93;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceColorUtils;
        }
        throw null;
    }
}
