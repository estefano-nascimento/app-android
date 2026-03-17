package br.com.xpinc.login.tokenlegacy.registration.dinamo.domain;

import br.com.xpinc.login.tokenlegacy.core.domain.XpTokenClientConfig;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class XpTokenDinamoRegistration_Factory implements Factory<XpTokenDinamoRegistration> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<XpTokenClientConfig> ColorUtils;
    private final Provider<DinamoRegistrationInteractor> ColorUtilsCompanion;
    private final Provider<XpTokenStorageInteractor> FlutterError;
    private final Provider<OtpGenerator> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        XpTokenDinamoRegistration xpTokenDinamoRegistrationColorUtils;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            xpTokenDinamoRegistrationColorUtils = ColorUtils();
            int i3 = 1 / 0;
        } else {
            xpTokenDinamoRegistrationColorUtils = ColorUtils();
        }
        int i4 = IsEnabledMessage + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 13 / 0;
        }
        return xpTokenDinamoRegistrationColorUtils;
    }

    private XpTokenDinamoRegistration ColorUtils() {
        int i = 2 % 2;
        XpTokenDinamoRegistration xpTokenDinamoRegistration = new XpTokenDinamoRegistration(this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtils.get());
        int i2 = WakelockPlusApi + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return xpTokenDinamoRegistration;
    }
}
