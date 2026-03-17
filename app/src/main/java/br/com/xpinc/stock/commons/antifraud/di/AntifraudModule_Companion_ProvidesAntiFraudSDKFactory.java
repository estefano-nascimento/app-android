package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.stock.commons.antifraud.di.AntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes8.dex */
public final class AntifraudModule_Companion_ProvidesAntiFraudSDKFactory implements Factory<AntifraudSDK> {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCodec = 1;
    private final Provider<BearerProviderSession> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;
    private final AntifraudModule.Companion FlutterError;
    private final Provider<Analytics> IsEnabledMessage;
    private final Provider<String> IsEnabledMessageCompanion;
    private final Provider<String> Messages_gKt;
    private final Provider<UserSessionManager> ToggleMessage;
    private final Provider<OtpGenerator> ToggleMessageCompanion;
    private final Provider<Interceptor> WakelockPlusApi;
    private final Provider<SelectedEnvironment> WakelockPlusApiCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCodec + 83;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 7 / 0;
        }
        return antifraudSDKColorUtilsCompanion;
    }

    private AntifraudSDK ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKColorUtils = ColorUtils(this.FlutterError, this.WakelockPlusApiCompanion.get(), this.ColorUtils.get(), this.ToggleMessageCompanion.get(), this.ColorUtilsCompanion.get(), this.Messages_gKt.get(), this.ToggleMessage.get(), this.IsEnabledMessageCompanion.get(), this.WakelockPlusApi.get(), this.IsEnabledMessage.get());
        int i4 = WakelockPlusApiCodec + 99;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
        return antifraudSDKColorUtils;
    }

    private static AntifraudSDK ColorUtils(AntifraudModule.Companion companion, SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 97;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDK = (AntifraudSDK) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ArtificialStackFrames + 3;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 64 / 0;
        }
        return antifraudSDK;
    }
}
