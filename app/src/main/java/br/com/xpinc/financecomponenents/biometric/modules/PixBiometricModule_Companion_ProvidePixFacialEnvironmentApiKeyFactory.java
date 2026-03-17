package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.modules.PixBiometricModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_Companion_ProvidePixFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final PixBiometricModule.Companion ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils(this.ColorUtilsCompanion, this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private static String ColorUtils(PixBiometricModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
