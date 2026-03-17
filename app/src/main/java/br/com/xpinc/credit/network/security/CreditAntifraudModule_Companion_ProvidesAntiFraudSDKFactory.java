package br.com.xpinc.credit.network.security;

import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.credit.network.security.CreditAntifraudModule;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_Companion_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final Provider<Analytics> ColorUtils;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final Provider<CustomerCache> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final CreditAntifraudModule.Companion IsEnabledMessageCompanion;
    private final Provider<OtpGenerator> Messages_gKt;
    private final Provider<SelectedEnvironment> ToggleMessage;
    private final Provider<Interceptor> ToggleMessageCompanion;
    private final Provider<String> WakelockPlusApi;
    private final Provider<UserSessionManager> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AntifraudSDK FlutterError() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ToggleMessage.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.FlutterError.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessage.get(), this.ToggleMessageCompanion.get(), this.ColorUtils.get());
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 83 / 0;
        }
        return antifraudSDKIsEnabledMessage;
    }

    private static AntifraudSDK IsEnabledMessage(CreditAntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (AntifraudSDK) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
