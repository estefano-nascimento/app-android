package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountBiometricModule_Companion_ProvideSSEBaseAnalysisURLFactory implements Factory<String> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<SelectedEnvironment> ColorUtilsCompanion;
    private final DigitalAccountBiometricModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        String strIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.FlutterError, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private static String ColorUtilsCompanion(DigitalAccountBiometricModule.Companion companion, SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.IsEnabledMessageCompanion(selectedEnvironment), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
