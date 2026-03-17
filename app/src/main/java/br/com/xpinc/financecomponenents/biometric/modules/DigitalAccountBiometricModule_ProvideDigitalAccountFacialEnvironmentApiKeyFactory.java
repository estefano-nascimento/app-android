package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private DigitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory(Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static DigitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory ColorUtils(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        DigitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory digitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory = new DigitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory(provider);
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return digitalAccountBiometricModule_ProvideDigitalAccountFacialEnvironmentApiKeyFactory;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(DigitalAccountBiometricModule.ColorUtils(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
