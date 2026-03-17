package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountBiometricModule_Companion_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private final Provider<BearerProviderSession> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final DigitalAccountBiometricModule.Companion FlutterError;
    private final Provider<IFacialBiometricAnalytics> IsEnabledMessage;
    private final Provider<Analytics> IsEnabledMessageCompanion;
    private final Provider<Interceptor> Messages_gKt;
    private final Provider<SelectedEnvironment> ToggleMessage;
    private final Provider<OtpProvider> ToggleMessageCompanion;
    private final Provider<String> WakelockPlusApi;
    private final Provider<UserSessionManager> WakelockPlusApiCodec;
    private final Provider<RemoteConfig> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessage = IsEnabledMessage();
        int i4 = WakelockPlusApiCompanioncodec2 + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKIsEnabledMessage;
    }

    private AntifraudSDK IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.ToggleMessage.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get(), this.WakelockPlusApi.get(), this.WakelockPlusApiCodec.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.IsEnabledMessageCompanion.get(), this.Messages_gKt.get());
        int i4 = WakelockPlusApiCompanioncodec2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKIsEnabledMessageCompanion;
    }

    private static AntifraudSDK IsEnabledMessageCompanion(DigitalAccountBiometricModule.Companion companion, SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpProvider otpProvider, String str, UserSessionManager userSessionManager, String str2, IFacialBiometricAnalytics iFacialBiometricAnalytics, RemoteConfig remoteConfig, Analytics analytics, Interceptor interceptor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 41;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(selectedEnvironment, bearerProviderSession, otpProvider, str, userSessionManager, str2, iFacialBiometricAnalytics, remoteConfig, analytics, interceptor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (AntifraudSDK) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
