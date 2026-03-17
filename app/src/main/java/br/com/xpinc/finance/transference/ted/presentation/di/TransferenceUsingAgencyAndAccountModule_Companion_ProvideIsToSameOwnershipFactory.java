package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.finance.transference.ted.presentation.di.TransferenceUsingAgencyAndAccountModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountModule_Companion_ProvideIsToSameOwnershipFactory implements Factory<Boolean> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final TransferenceUsingAgencyAndAccountModule.Companion ColorUtils;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return boolColorUtilsCompanion;
        }
        throw null;
    }

    private Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(FlutterError(this.ColorUtils, this.ColorUtilsCompanion.get()));
        }
        Boolean.valueOf(FlutterError(this.ColorUtils, this.ColorUtilsCompanion.get()));
        throw null;
    }

    private static boolean FlutterError(TransferenceUsingAgencyAndAccountModule.Companion companion, TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zColorUtilsCompanion = companion.ColorUtilsCompanion(transferenceUsingAgencyAndAccountActivity);
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtilsCompanion;
    }
}
