package br.com.xpinc.commons.biometric.di;

import android.content.Context;
import br.com.xpinc.commons.biometric.domain.LocalAuthManager;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsBiometricModule_ProvidesLocalAuthManagerFactory implements Factory<LocalAuthManager> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Context> ColorUtils;
    private final Provider<Logger> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthManager localAuthManagerIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return localAuthManagerIsEnabledMessageCompanion;
    }

    private LocalAuthManager IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils.get(), this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.ColorUtils.get(), this.IsEnabledMessage.get());
        throw null;
    }

    private static LocalAuthManager ColorUtilsCompanion(Context context, Logger logger) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(CommonsBiometricModule.IsEnabledMessage(context, logger), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (LocalAuthManager) objIsEnabledMessage;
        }
        int i4 = 20 / 0;
        return (LocalAuthManager) objIsEnabledMessage;
    }
}
