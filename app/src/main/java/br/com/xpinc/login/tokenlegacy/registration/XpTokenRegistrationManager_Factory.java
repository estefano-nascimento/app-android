package br.com.xpinc.login.tokenlegacy.registration;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.XpTokenDinamoRegistration;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class XpTokenRegistrationManager_Factory implements Factory<XpTokenRegistrationManager> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<XpTokenDinamoRegistration> ColorUtils;
    private final Provider<XpTokenStorageInteractor> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        XpTokenRegistrationManager xpTokenRegistrationManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return xpTokenRegistrationManagerIsEnabledMessageCompanion;
    }

    private XpTokenRegistrationManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        XpTokenRegistrationManager xpTokenRegistrationManager = new XpTokenRegistrationManager(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = FlutterError + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 31 / 0;
        }
        return xpTokenRegistrationManager;
    }
}
