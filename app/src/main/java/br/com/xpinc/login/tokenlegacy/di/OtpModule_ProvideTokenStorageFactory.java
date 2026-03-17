package br.com.xpinc.login.tokenlegacy.di;

import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import br.com.xpinc.login.tokenlegacy.storage.domain.XpTokenStorageInteractor;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class OtpModule_ProvideTokenStorageFactory implements Factory<XpTokenStorageInteractor> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final OtpModule IsEnabledMessage;
    private final Provider<LocalStorageInjector> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private XpTokenStorageInteractor ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        XpTokenStorageInteractor xpTokenStorageInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.IsEnabledMessageCompanion.get());
        int i3 = FlutterError + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 95 / 0;
        }
        return xpTokenStorageInteractorIsEnabledMessageCompanion;
    }

    private static XpTokenStorageInteractor IsEnabledMessageCompanion(OtpModule otpModule, LocalStorageInjector localStorageInjector) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        XpTokenStorageInteractor xpTokenStorageInteractor = (XpTokenStorageInteractor) Preconditions.IsEnabledMessage(otpModule.FlutterError(localStorageInjector), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return xpTokenStorageInteractor;
        }
        throw null;
    }
}
