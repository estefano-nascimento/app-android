package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_ProvidePixFacialEnvironmentApiKeyFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        String strIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 98 / 0;
        } else {
            strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private static String IsEnabledMessage(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(PixBiometricModule.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
