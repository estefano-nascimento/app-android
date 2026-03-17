package br.com.xpinc.financecomponenents.biometric.base;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import br.com.xpinc.mobile.facialbiometrics.configuration.response.FacialBiometricsResult;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class BiometryAnalytics$$ExternalSyntheticLambda1 implements Function1 {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    public final /* synthetic */ BiometryAnalytics ColorUtils;
    public final /* synthetic */ FacialBiometricsResult ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            analyticsParamsColorUtilsCompanion = BiometryAnalytics.ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
            int i3 = 78 / 0;
        } else {
            analyticsParamsColorUtilsCompanion = BiometryAnalytics.ColorUtilsCompanion(this.FlutterError, this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        }
        int i4 = IsEnabledMessageCompanion + 45;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
