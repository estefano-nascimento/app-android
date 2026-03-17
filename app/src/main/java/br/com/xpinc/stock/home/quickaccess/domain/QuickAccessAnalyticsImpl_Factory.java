package br.com.xpinc.stock.home.quickaccess.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class QuickAccessAnalyticsImpl_Factory implements Factory<QuickAccessAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Analytics> FlutterError;
    private final Provider<XpIncBrandsRepository> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessAnalyticsImpl quickAccessAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quickAccessAnalyticsImplColorUtilsCompanion;
        }
        throw null;
    }

    private QuickAccessAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.FlutterError = provider;
        this.IsEnabledMessage = provider2;
    }

    private QuickAccessAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        QuickAccessAnalyticsImpl quickAccessAnalyticsImpl = new QuickAccessAnalyticsImpl(this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return quickAccessAnalyticsImpl;
    }

    public static QuickAccessAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        QuickAccessAnalyticsImpl_Factory quickAccessAnalyticsImpl_Factory = new QuickAccessAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return quickAccessAnalyticsImpl_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
