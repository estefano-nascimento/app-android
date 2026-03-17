package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.antifraud.AntifraudSDK;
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

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountBiometricModule_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Provider<OtpProvider> ColorUtils;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final Provider<Analytics> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<IFacialBiometricAnalytics> IsEnabledMessageCompanion;
    private final Provider<String> Messages_gKt;
    private final Provider<Interceptor> ToggleMessage;
    private final Provider<SelectedEnvironment> ToggleMessageCompanion;
    private final Provider<UserSessionManager> WakelockPlusApi;
    private final Provider<RemoteConfig> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        AntifraudSDK antifraudSDKColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 53;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            antifraudSDKColorUtils = ColorUtils();
            int i3 = 13 / 0;
        } else {
            antifraudSDKColorUtils = ColorUtils();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 119;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return antifraudSDKColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private DigitalAccountBiometricModule_ProvidesAntiFraudSDKFactory(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpProvider> provider3, Provider<String> provider4, Provider<UserSessionManager> provider5, Provider<String> provider6, Provider<IFacialBiometricAnalytics> provider7, Provider<RemoteConfig> provider8, Provider<Analytics> provider9, Provider<Interceptor> provider10) {
        this.ToggleMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
        this.ColorUtils = provider3;
        this.Messages_gKt = provider4;
        this.WakelockPlusApi = provider5;
        this.IsEnabledMessage = provider6;
        this.IsEnabledMessageCompanion = provider7;
        this.WakelockPlusApiCompanion = provider8;
        this.FlutterError = provider9;
        this.ToggleMessage = provider10;
    }

    private AntifraudSDK ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessage = IsEnabledMessage(this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.Messages_gKt.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApiCompanion.get(), this.FlutterError.get(), this.ToggleMessage.get());
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 0 / 0;
        }
        return antifraudSDKIsEnabledMessage;
    }

    public static DigitalAccountBiometricModule_ProvidesAntiFraudSDKFactory IsEnabledMessageCompanion(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpProvider> provider3, Provider<String> provider4, Provider<UserSessionManager> provider5, Provider<String> provider6, Provider<IFacialBiometricAnalytics> provider7, Provider<RemoteConfig> provider8, Provider<Analytics> provider9, Provider<Interceptor> provider10) {
        int i = 2 % 2;
        DigitalAccountBiometricModule_ProvidesAntiFraudSDKFactory digitalAccountBiometricModule_ProvidesAntiFraudSDKFactory = new DigitalAccountBiometricModule_ProvidesAntiFraudSDKFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9, provider10);
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountBiometricModule_ProvidesAntiFraudSDKFactory;
    }

    private static AntifraudSDK IsEnabledMessage(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpProvider otpProvider, String str, UserSessionManager userSessionManager, String str2, IFacialBiometricAnalytics iFacialBiometricAnalytics, RemoteConfig remoteConfig, Analytics analytics, Interceptor interceptor) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(DigitalAccountBiometricModule.ColorUtilsCompanion(selectedEnvironment, bearerProviderSession, otpProvider, str, userSessionManager, str2, iFacialBiometricAnalytics, remoteConfig, analytics, interceptor), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        int i5 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return antifraudSDK;
    }
}
