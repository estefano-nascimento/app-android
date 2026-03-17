package br.com.xpinc.stock.home.footerlinks.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FooterLinksAnalyticsImpl_Factory implements Factory<FooterLinksAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FooterLinksAnalyticsImpl footerLinksAnalyticsImplFlutterError = FlutterError();
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        return footerLinksAnalyticsImplFlutterError;
    }

    private FooterLinksAnalyticsImpl_Factory(Provider<Analytics> provider) {
        this.IsEnabledMessage = provider;
    }

    private FooterLinksAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        FooterLinksAnalyticsImpl footerLinksAnalyticsImpl = new FooterLinksAnalyticsImpl(this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return footerLinksAnalyticsImpl;
    }

    public static FooterLinksAnalyticsImpl_Factory FlutterError(Provider<Analytics> provider) {
        int i = 2 % 2;
        FooterLinksAnalyticsImpl_Factory footerLinksAnalyticsImpl_Factory = new FooterLinksAnalyticsImpl_Factory(provider);
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return footerLinksAnalyticsImpl_Factory;
    }
}
