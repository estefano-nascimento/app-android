package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class FacialBiometricAnalyticsImpl$$ExternalSyntheticLambda3 implements Function1 {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String FlutterError;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl.AnalyticsParams analyticsParamsIsEnabledMessageCompanion = FacialBiometricAnalyticsImpl.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        int i4 = WakelockPlusApi + 57;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return analyticsParamsIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
