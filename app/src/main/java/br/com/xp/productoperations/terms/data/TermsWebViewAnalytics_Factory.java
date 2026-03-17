package br.com.xp.productoperations.terms.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class TermsWebViewAnalytics_Factory implements Factory<TermsWebViewAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewAnalytics termsWebViewAnalyticsFlutterError = FlutterError();
        int i4 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 99 / 0;
        }
        return termsWebViewAnalyticsFlutterError;
    }

    private TermsWebViewAnalytics FlutterError() {
        int i = 2 % 2;
        TermsWebViewAnalytics termsWebViewAnalytics = new TermsWebViewAnalytics(this.IsEnabledMessage.get());
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 16 / 0;
        }
        return termsWebViewAnalytics;
    }
}
