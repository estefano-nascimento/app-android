package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FacialBiometricAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsFlutterError = FacialBiometricAnalytics.FlutterError(this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsFlutterError;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
