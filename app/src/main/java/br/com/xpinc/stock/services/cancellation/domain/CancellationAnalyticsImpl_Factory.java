package br.com.xpinc.stock.services.cancellation.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
public final class CancellationAnalyticsImpl_Factory implements Factory<CancellationAnalyticsImpl> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        CancellationAnalyticsImpl cancellationAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = IsEnabledMessageCompanion + 1;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 54 / 0;
        }
        return cancellationAnalyticsImplColorUtilsCompanion;
    }

    private CancellationAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.FlutterError = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private CancellationAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        CancellationAnalyticsImpl cancellationAnalyticsImpl = new CancellationAnalyticsImpl(this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 9 / 0;
        }
        return cancellationAnalyticsImpl;
    }

    public static CancellationAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        CancellationAnalyticsImpl_Factory cancellationAnalyticsImpl_Factory = new CancellationAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cancellationAnalyticsImpl_Factory;
    }
}
