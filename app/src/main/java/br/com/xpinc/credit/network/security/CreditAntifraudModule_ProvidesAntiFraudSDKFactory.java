package br.com.xpinc.credit.network.security;

import br.com.xpinc.antifraud.AntifraudSDK;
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
public final class CreditAntifraudModule_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private final Provider<String> ColorUtils;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final Provider<OtpGenerator> FlutterError;
    private final Provider<CustomerCache> IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;
    private final Provider<Interceptor> Messages_gKt;
    private final Provider<UserSessionManager> ToggleMessage;
    private final Provider<SelectedEnvironment> ToggleMessageCompanion;
    private final Provider<String> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKColorUtils = ColorUtils();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 1;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKColorUtils;
    }

    private AntifraudSDK ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessage = IsEnabledMessage(this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.WakelockPlusApi.get(), this.ToggleMessage.get(), this.ColorUtils.get(), this.Messages_gKt.get(), this.IsEnabledMessageCompanion.get());
        int i4 = WakelockPlusApiCompanion + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKIsEnabledMessage;
    }

    private static AntifraudSDK IsEnabledMessage(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(CreditAntifraudModule.ColorUtilsCompanion(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = WakelockPlusApiCompanion + 53;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDK;
    }
}
