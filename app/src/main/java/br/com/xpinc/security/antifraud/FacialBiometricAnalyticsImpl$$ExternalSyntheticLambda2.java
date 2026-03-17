package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class FacialBiometricAnalyticsImpl$$ExternalSyntheticLambda2 implements Function1 {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsColorUtils = FacialBiometricAnalyticsImpl.ColorUtils(this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = FlutterError + 15;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return analyticsParamsColorUtils;
    }
}
