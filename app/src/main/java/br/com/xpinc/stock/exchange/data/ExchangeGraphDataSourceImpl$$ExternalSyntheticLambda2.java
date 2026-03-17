package br.com.xpinc.stock.exchange.data;

import kotlin.jvm.functions.Function1;
import rico.com.br.library.bull.socketsdk.data.model.Graph;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class ExchangeGraphDataSourceImpl$$ExternalSyntheticLambda2 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        Graph graph = (Graph) obj;
        if (i2 % 2 == 0) {
            ExchangeGraphDataSourceImpl.ColorUtils(graph);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        br.com.xpinc.stock.exchange.domain.model.Graph graphColorUtils = ExchangeGraphDataSourceImpl.ColorUtils(graph);
        int i3 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return graphColorUtils;
    }
}
