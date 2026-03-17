package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class FacialBiometricAnalyticsImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtils;
        if (i3 == 0) {
            return FacialBiometricAnalyticsImpl.IsEnabledMessage(str, this.FlutterError, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
        }
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessage = FacialBiometricAnalyticsImpl.IsEnabledMessage(str, this.FlutterError, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = 76 / 0;
        return analyticsParamsIsEnabledMessage;
    }
}
