package br.com.xpinc.commons.biometric.di;

import android.content.Context;
import br.com.xpinc.commons.biometric.di.CommonsBiometricModule;
import br.com.xpinc.commons.biometric.domain.LocalAuthManager;
import br.com.xpinc.mobile.commons.monitor.log.logger.Logger;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsBiometricModule_Companion_ProvidesLocalAuthManagerFactory implements Factory<LocalAuthManager> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<Context> ColorUtils;
    private final CommonsBiometricModule.Companion FlutterError;
    private final Provider<Logger> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LocalAuthManager localAuthManagerColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 53;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return localAuthManagerColorUtilsCompanion;
        }
        throw null;
    }

    private LocalAuthManager ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(this.FlutterError, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        }
        int i3 = 69 / 0;
        return IsEnabledMessage(this.FlutterError, this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
    }

    private static LocalAuthManager IsEnabledMessage(CommonsBiometricModule.Companion companion, Context context, Logger logger) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.FlutterError(context, logger), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            throw null;
        }
        LocalAuthManager localAuthManager = (LocalAuthManager) objIsEnabledMessage;
        int i4 = IsEnabledMessage + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return localAuthManager;
        }
        obj.hashCode();
        throw null;
    }
}
