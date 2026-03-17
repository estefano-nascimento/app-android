package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.model.Graph;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeGraphDataSourceImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ ExchangeGraphDataSourceImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Graph graphColorUtilsCompanion = ExchangeGraphDataSourceImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Graph) obj);
        int i4 = ColorUtils + 87;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return graphColorUtilsCompanion;
    }
}
