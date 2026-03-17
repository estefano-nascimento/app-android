package br.com.xpinc.financecomponenents.biometric;

import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class FacialBiometrictSdkFactory_Factory implements Factory<FacialBiometrictSdkFactory> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Provider<OtpProvider> ColorUtils;
    private final Provider<BearerProviderSession> ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> FlutterError;
    private final Provider<UserSessionManager> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometrictSdkFactory facialBiometrictSdkFactoryColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = WakelockPlusApiCompanion + 23;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 93 / 0;
        }
        return facialBiometrictSdkFactoryColorUtilsCompanion;
    }

    private FacialBiometrictSdkFactory ColorUtilsCompanion() {
        int i = 2 % 2;
        FacialBiometrictSdkFactory facialBiometrictSdkFactory = new FacialBiometrictSdkFactory(this.ColorUtilsCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get());
        int i2 = WakelockPlusApiCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return facialBiometrictSdkFactory;
        }
        throw null;
    }
}
