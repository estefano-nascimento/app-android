package br.com.xpinc.security.antifraud;

import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.platform.PlatformProvider;
import dagger.internal.Factory;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudProviderImpl_Factory implements Factory<AntifraudProviderImpl> {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final Provider<FacialBiometricAnalytics> ColorUtils;
    private final Provider<AntifraudEnvironmentProvider> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<Analytics> IsEnabledMessage;
    private final Provider<BearerProviderSession> IsEnabledMessageCompanion;
    private final Provider<PlatformProvider> Messages_gKt;
    private final Provider<OtpGenerator> ToggleMessage;
    private final Provider<RemoteConfig> ToggleMessageCompanion;
    private final Provider<UserSessionManager> WakelockPlusApi;
    private final Provider<Interceptor> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ColorUtils();
            obj.hashCode();
            throw null;
        }
        AntifraudProviderImpl antifraudProviderImplColorUtils = ColorUtils();
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 39;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            return antifraudProviderImplColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private AntifraudProviderImpl ColorUtils() {
        int i = 2 % 2;
        AntifraudProviderImpl antifraudProviderImpl = new AntifraudProviderImpl(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessage.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.Messages_gKt.get());
        int i2 = WakelockPlusApiCodec + 47;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return antifraudProviderImpl;
    }
}
