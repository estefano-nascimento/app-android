package br.com.xpinc.mobile.commons.analytics.v4;

import android.content.Context;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.analytics.AnalyticsRemoteConfig;
import br.com.xpinc.mobile.commons.analytics.LogAnalytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import com.google.firebase.analytics.FirebaseAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsImpl_Factory implements Factory<AnalyticsImpl> {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private final Provider<FirebaseAnalytics> ColorUtils;
    private final Provider<XpIncBrandsRepository> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<AnalyticsRemoteConfig> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;
    private final Provider<LogAnalytics> ToggleMessage;
    private final Provider<SelectedEnvironment> ToggleMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsImpl analyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanion + 79;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return analyticsImplColorUtilsCompanion;
    }

    private AnalyticsImpl_Factory(Provider<Context> provider, Provider<FirebaseAnalytics> provider2, Provider<SelectedEnvironment> provider3, Provider<AnalyticsRemoteConfig> provider4, Provider<LogAnalytics> provider5, Provider<CustomerCache> provider6, Provider<XpIncBrandsRepository> provider7) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.ToggleMessageCompanion = provider3;
        this.IsEnabledMessage = provider4;
        this.ToggleMessage = provider5;
        this.FlutterError = provider6;
        this.ColorUtilsCompanion = provider7;
    }

    private AnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        AnalyticsImpl analyticsImpl = new AnalyticsImpl(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.ColorUtilsCompanion.get());
        int i2 = WakelockPlusApi + 75;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return analyticsImpl;
    }

    public static AnalyticsImpl_Factory ColorUtilsCompanion(Provider<Context> provider, Provider<FirebaseAnalytics> provider2, Provider<SelectedEnvironment> provider3, Provider<AnalyticsRemoteConfig> provider4, Provider<LogAnalytics> provider5, Provider<CustomerCache> provider6, Provider<XpIncBrandsRepository> provider7) {
        int i = 2 % 2;
        AnalyticsImpl_Factory analyticsImpl_Factory = new AnalyticsImpl_Factory(provider, provider2, provider3, provider4, provider5, provider6, provider7);
        int i2 = WakelockPlusApi + 105;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsImpl_Factory;
        }
        throw null;
    }
}
