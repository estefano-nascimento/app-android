package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FacialBiometricAnalytics$$ExternalSyntheticLambda3 implements Function1 {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtilsCompanion = FacialBiometricAnalytics.ColorUtilsCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = WakelockPlusApi + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsColorUtilsCompanion;
        }
        throw null;
    }
}
