package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class FacialBiometricAnalytics$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtils = 0;
    private static int Messages_gKt = 1;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = FacialBiometricAnalytics.ColorUtils(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.FlutterError, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = ColorUtils + 107;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsParamsColorUtils;
        }
        throw null;
    }
}
