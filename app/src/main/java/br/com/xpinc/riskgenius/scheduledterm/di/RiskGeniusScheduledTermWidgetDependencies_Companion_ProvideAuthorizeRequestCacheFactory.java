package br.com.xpinc.riskgenius.scheduledterm.di;

import br.com.xpinc.riskgenius.authorize.data.cache.AuthorizeRequestCache;
import br.com.xpinc.riskgenius.config.XpRiskGeniusSdk;
import br.com.xpinc.riskgenius.scheduledterm.di.RiskGeniusScheduledTermWidgetDependencies;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class RiskGeniusScheduledTermWidgetDependencies_Companion_ProvideAuthorizeRequestCacheFactory implements Factory<AuthorizeRequestCache> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final RiskGeniusScheduledTermWidgetDependencies.Companion ColorUtilsCompanion;
    private final Provider<XpRiskGeniusSdk> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeRequestCache authorizeRequestCacheIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return authorizeRequestCacheIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AuthorizeRequestCache IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AuthorizeRequestCache authorizeRequestCacheColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i3 = FlutterError + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return authorizeRequestCacheColorUtils;
    }

    private static AuthorizeRequestCache ColorUtils(RiskGeniusScheduledTermWidgetDependencies.Companion companion, XpRiskGeniusSdk xpRiskGeniusSdk) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AuthorizeRequestCache authorizeRequestCache = (AuthorizeRequestCache) Preconditions.IsEnabledMessage(companion.ColorUtils(xpRiskGeniusSdk), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 5;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return authorizeRequestCache;
        }
        throw null;
    }
}
