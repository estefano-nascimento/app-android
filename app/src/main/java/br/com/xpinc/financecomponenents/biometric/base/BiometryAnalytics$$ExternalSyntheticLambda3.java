package br.com.xpinc.financecomponenents.biometric.base;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BiometryAnalytics$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            analyticsParamsIsEnabledMessage = BiometryAnalytics.IsEnabledMessage(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
            int i3 = 70 / 0;
        } else {
            analyticsParamsIsEnabledMessage = BiometryAnalytics.IsEnabledMessage(this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        }
        int i4 = IsEnabledMessage + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsIsEnabledMessage;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
