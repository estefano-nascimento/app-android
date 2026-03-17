package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory implements Factory<Boolean> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return boolColorUtilsCompanion;
    }

    private TransferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory(Provider<TransferenceUsingAgencyAndAccountActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(FlutterError(this.IsEnabledMessage.get()));
        }
        Boolean.valueOf(FlutterError(this.IsEnabledMessage.get()));
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static TransferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory IsEnabledMessage(Provider<TransferenceUsingAgencyAndAccountActivity> provider) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory transferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory = new TransferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory(provider);
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountModule_ProvideIsToSameOwnershipFactory;
    }

    private static boolean FlutterError(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            TransferenceUsingAgencyAndAccountModule.ColorUtils(transferenceUsingAgencyAndAccountActivity);
            obj.hashCode();
            throw null;
        }
        boolean zColorUtils = TransferenceUsingAgencyAndAccountModule.ColorUtils(transferenceUsingAgencyAndAccountActivity);
        int i3 = ColorUtilsCompanion + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return zColorUtils;
        }
        obj.hashCode();
        throw null;
    }
}
