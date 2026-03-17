package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountBiometricModule_Companion_ProvideDigitalAccountFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final DigitalAccountBiometricModule.Companion ColorUtils;
    private final Provider<SelectedEnvironment> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        IsEnabledMessageCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
        throw null;
    }

    private static String IsEnabledMessageCompanion(DigitalAccountBiometricModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtils(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
