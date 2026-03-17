package br.com.xp.productoperations.terms.data;

import br.com.xpinc.mobile.commons.analytics.AnalyticsImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class TermsWebViewAnalytics$$ExternalSyntheticLambda1 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    public final /* synthetic */ String ColorUtils;
    public final /* synthetic */ String IsEnabledMessage;
    public final /* synthetic */ String IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            return TermsWebViewAnalytics.m342$r8$lambda$9Yrzx256oIROWCgAwMpa4lMdf4(str, this.ColorUtils, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
        }
        TermsWebViewAnalytics.m342$r8$lambda$9Yrzx256oIROWCgAwMpa4lMdf4(str, this.ColorUtils, this.IsEnabledMessage, (AnalyticsImpl.AnalyticsParams) obj);
        throw null;
    }

    public /* synthetic */ TermsWebViewAnalytics$$ExternalSyntheticLambda1(String str, String str2, String str3) {
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = str2;
        this.IsEnabledMessage = str3;
    }
}
