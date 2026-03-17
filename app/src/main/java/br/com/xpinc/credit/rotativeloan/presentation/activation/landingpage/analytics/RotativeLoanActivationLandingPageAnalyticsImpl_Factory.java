package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage.analytics;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanActivationLandingPageAnalyticsImpl_Factory implements Factory<RotativeLoanActivationLandingPageAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationLandingPageAnalyticsImpl rotativeLoanActivationLandingPageAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 75;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanActivationLandingPageAnalyticsImplIsEnabledMessageCompanion;
    }

    private RotativeLoanActivationLandingPageAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private RotativeLoanActivationLandingPageAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageAnalyticsImpl rotativeLoanActivationLandingPageAnalyticsImpl = new RotativeLoanActivationLandingPageAnalyticsImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanActivationLandingPageAnalyticsImpl;
    }

    public static RotativeLoanActivationLandingPageAnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        RotativeLoanActivationLandingPageAnalyticsImpl_Factory rotativeLoanActivationLandingPageAnalyticsImpl_Factory = new RotativeLoanActivationLandingPageAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return rotativeLoanActivationLandingPageAnalyticsImpl_Factory;
        }
        throw null;
    }
}
