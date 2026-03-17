package br.com.xpinc.stock.analysis.watchlist.list.domain;

import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class WatchlistAnalyticsImpl$$ExternalSyntheticLambda9 implements Function1 {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ boolean ColorUtils;
    public final /* synthetic */ WatchlistAnalyticsImpl ColorUtilsCompanion;
    public final /* synthetic */ boolean IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnalyticsEventBuilder analyticsEventBuilderColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, (CustomAnalyticsEventBuilder) obj);
            int i3 = 72 / 0;
        } else {
            analyticsEventBuilderColorUtils = WatchlistAnalyticsImpl.ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils, (CustomAnalyticsEventBuilder) obj);
        }
        int i4 = IsEnabledMessageCompanion + 3;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsEventBuilderColorUtils;
        }
        throw null;
    }
}
