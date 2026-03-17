package br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.domain;

import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class SymbolSearchAnalyticsImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessage = SymbolSearchAnalyticsImpl.IsEnabledMessage((CustomAnalyticsEventBuilder) obj);
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        int i5 = IsEnabledMessage + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsEventBuilderIsEnabledMessage;
    }
}
