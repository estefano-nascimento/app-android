package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory implements Factory<ContactBankData> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ContactBankData contactBankDataIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contactBankDataIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private TransferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory(Provider<TransferenceUsingAgencyAndAccountActivity> provider) {
        this.ColorUtils = provider;
    }

    private ContactBankData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContactBankData contactBankDataIsEnabledMessage = IsEnabledMessage(this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return contactBankDataIsEnabledMessage;
    }

    public static TransferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory FlutterError(Provider<TransferenceUsingAgencyAndAccountActivity> provider) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory transferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory = new TransferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory(provider);
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceUsingAgencyAndAccountModule_ProvideContactBankDataFactory;
        }
        throw null;
    }

    private static ContactBankData IsEnabledMessage(TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ContactBankData contactBankDataFlutterError = TransferenceUsingAgencyAndAccountModule.FlutterError(transferenceUsingAgencyAndAccountActivity);
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return contactBankDataFlutterError;
        }
        throw null;
    }
}
