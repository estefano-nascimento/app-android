package br.com.xpinc.stock.home.automatedwallet.domain;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class AutomatedWalletAnalyticsImpl_Factory implements Factory<AutomatedWalletAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpIncBrandsRepository> ColorUtils;
    private final Provider<Analytics> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private AutomatedWalletAnalyticsImpl_Factory(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        this.IsEnabledMessage = provider;
        this.ColorUtils = provider2;
    }

    private AutomatedWalletAnalyticsImpl FlutterError() {
        int i = 2 % 2;
        AutomatedWalletAnalyticsImpl automatedWalletAnalyticsImpl = new AutomatedWalletAnalyticsImpl(this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return automatedWalletAnalyticsImpl;
    }

    public static AutomatedWalletAnalyticsImpl_Factory IsEnabledMessage(Provider<Analytics> provider, Provider<XpIncBrandsRepository> provider2) {
        int i = 2 % 2;
        AutomatedWalletAnalyticsImpl_Factory automatedWalletAnalyticsImpl_Factory = new AutomatedWalletAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return automatedWalletAnalyticsImpl_Factory;
        }
        throw null;
    }
}
