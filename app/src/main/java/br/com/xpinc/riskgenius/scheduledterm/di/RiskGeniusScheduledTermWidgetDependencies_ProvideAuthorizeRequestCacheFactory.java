package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory implements Factory<AuthorizeRequestCache> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RiskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory(Provider<XpRiskGeniusSdk> provider) {
        this.IsEnabledMessage = provider;
    }

    private AuthorizeRequestCache FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeRequestCache authorizeRequestCacheFlutterError = FlutterError(this.IsEnabledMessage.get());
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return authorizeRequestCacheFlutterError;
    }

    public static RiskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory FlutterError(Provider<XpRiskGeniusSdk> provider) {
        int i = 2 % 2;
        RiskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory riskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory = new RiskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory(provider);
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return riskGeniusScheduledTermWidgetDependencies_ProvideAuthorizeRequestCacheFactory;
    }

    private static AuthorizeRequestCache FlutterError(XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeRequestCache authorizeRequestCache = (AuthorizeRequestCache) Preconditions.IsEnabledMessage(RiskGeniusScheduledTermWidgetDependencies.FlutterError(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 61;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 54 / 0;
        }
        return authorizeRequestCache;
    }
}
