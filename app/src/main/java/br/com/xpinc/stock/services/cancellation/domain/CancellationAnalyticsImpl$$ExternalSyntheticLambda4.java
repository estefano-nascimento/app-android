package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class CancellationAnalyticsImpl$$ExternalSyntheticLambda4 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ CancellationAnalyticsImpl IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            CancellationAnalyticsImpl.ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion, (CustomAnalyticsEventBuilder) obj);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtils = CancellationAnalyticsImpl.ColorUtils(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtilsCompanion, (CustomAnalyticsEventBuilder) obj);
        int i3 = FlutterError + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return analyticsEventBuilderColorUtils;
        }
        obj2.hashCode();
        throw null;
    }
}
