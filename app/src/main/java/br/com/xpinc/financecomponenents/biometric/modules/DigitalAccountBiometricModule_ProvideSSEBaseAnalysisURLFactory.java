package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class DigitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<SelectedEnvironment> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private DigitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory(Provider<SelectedEnvironment> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static DigitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory IsEnabledMessage(Provider<SelectedEnvironment> provider) {
        int i = 2 % 2;
        DigitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory digitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory = new DigitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory(provider);
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 90 / 0;
        }
        return digitalAccountBiometricModule_ProvideSSEBaseAnalysisURLFactory;
    }

    private static String ColorUtilsCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(DigitalAccountBiometricModule.FlutterError(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
