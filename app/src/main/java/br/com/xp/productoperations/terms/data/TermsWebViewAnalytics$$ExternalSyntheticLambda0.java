package br.com.xp.productoperations.terms.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class TermsWebViewAnalytics$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final /* synthetic */ String ColorUtilsCompanion;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            TermsWebViewAnalytics.$r8$lambda$rNSu8O3lOcIoIAnr5kaEx95tJjo(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
            obj2.hashCode();
            throw null;
        }
        AnalyticsImpl.AnalyticsParams analyticsParams$r8$lambda$rNSu8O3lOcIoIAnr5kaEx95tJjo = TermsWebViewAnalytics.$r8$lambda$rNSu8O3lOcIoIAnr5kaEx95tJjo(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, (AnalyticsImpl.AnalyticsParams) obj);
        int i3 = ColorUtils + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return analyticsParams$r8$lambda$rNSu8O3lOcIoIAnr5kaEx95tJjo;
        }
        throw null;
    }

    public /* synthetic */ TermsWebViewAnalytics$$ExternalSyntheticLambda0(String str, String str2) {
        this.IsEnabledMessageCompanion = str;
        this.ColorUtilsCompanion = str2;
    }
}
