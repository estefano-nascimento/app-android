package br.com.xpinc.stock.commons.antifraud.di;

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

/* JADX INFO: loaded from: classes.dex */
public final class AntifraudModule_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private final Provider<Analytics> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final Provider<BearerProviderSession> FlutterError;
    private final Provider<String> IsEnabledMessage;
    private final Provider<OtpGenerator> IsEnabledMessageCompanion;
    private final Provider<String> Messages_gKt;
    private final Provider<SelectedEnvironment> ToggleMessage;
    private final Provider<UserSessionManager> ToggleMessageCompanion;
    private final Provider<Interceptor> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return antifraudSDKIsEnabledMessageCompanion;
        }
        throw null;
    }

    private AntifraudModule_ProvidesAntiFraudSDKFactory(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpGenerator> provider3, Provider<CustomerCache> provider4, Provider<String> provider5, Provider<UserSessionManager> provider6, Provider<String> provider7, Provider<Interceptor> provider8, Provider<Analytics> provider9) {
        this.ToggleMessage = provider;
        this.FlutterError = provider2;
        this.IsEnabledMessageCompanion = provider3;
        this.ColorUtilsCompanion = provider4;
        this.Messages_gKt = provider5;
        this.ToggleMessageCompanion = provider6;
        this.IsEnabledMessage = provider7;
        this.WakelockPlusApiCompanion = provider8;
        this.ColorUtils = provider9;
    }

    private AntifraudSDK IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.ToggleMessage.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.ToggleMessageCompanion.get(), this.IsEnabledMessage.get(), this.WakelockPlusApiCompanion.get(), this.ColorUtils.get());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
        return antifraudSDKIsEnabledMessageCompanion;
    }

    public static AntifraudModule_ProvidesAntiFraudSDKFactory ColorUtilsCompanion(Provider<SelectedEnvironment> provider, Provider<BearerProviderSession> provider2, Provider<OtpGenerator> provider3, Provider<CustomerCache> provider4, Provider<String> provider5, Provider<UserSessionManager> provider6, Provider<String> provider7, Provider<Interceptor> provider8, Provider<Analytics> provider9) {
        int i = 2 % 2;
        AntifraudModule_ProvidesAntiFraudSDKFactory antifraudModule_ProvidesAntiFraudSDKFactory = new AntifraudModule_ProvidesAntiFraudSDKFactory(provider, provider2, provider3, provider4, provider5, provider6, provider7, provider8, provider9);
        int i2 = WakelockPlusApi + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        return antifraudModule_ProvidesAntiFraudSDKFactory;
    }

    private static AntifraudSDK IsEnabledMessageCompanion(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(AntifraudModule.FlutterError(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 62 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 73;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return antifraudSDK;
    }
}
