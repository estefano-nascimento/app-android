package br.com.xpinc.credit.analytics;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class CreditAnalyticsImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            CreditAnalyticsImpl.IsEnabledMessage(this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = CreditAnalyticsImpl.IsEnabledMessage(this.ColorUtils, this.IsEnabledMessageCompanion, this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
        int i3 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 6 / 0;
        }
        return analyticsParamsIsEnabledMessage;
    }
}
