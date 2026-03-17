package br.com.xpinc.stock.home.content.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ContentAnalyticsImpl_Factory implements Factory<ContentAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<XpIncBrandsRepository> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ContentAnalyticsImpl contentAnalyticsImplIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return contentAnalyticsImplIsEnabledMessage;
    }

    private ContentAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
    }

    private ContentAnalyticsImpl IsEnabledMessage() {
        int i = 2 % 2;
        ContentAnalyticsImpl contentAnalyticsImpl = new ContentAnalyticsImpl(this.ColorUtilsCompanion.get(), this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 89 / 0;
        }
        return contentAnalyticsImpl;
    }

    public static ContentAnalyticsImpl_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        ContentAnalyticsImpl_Factory contentAnalyticsImpl_Factory = new ContentAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return contentAnalyticsImpl_Factory;
    }
}
