package br.com.xpinc.finance.transference.ted.presentation.di;

import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.finance.transference.ted.presentation.di.TransferenceUsingAgencyAndAccountModule;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class TransferenceUsingAgencyAndAccountModule_Companion_ProvideContactBankDataFactory implements Factory<ContactBankData> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<TransferenceUsingAgencyAndAccountActivity> ColorUtilsCompanion;
    private final TransferenceUsingAgencyAndAccountModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ContactBankData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ContactBankData contactBankDataIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return contactBankDataIsEnabledMessage;
        }
        throw null;
    }

    private static ContactBankData IsEnabledMessage(TransferenceUsingAgencyAndAccountModule.Companion companion, TransferenceUsingAgencyAndAccountActivity transferenceUsingAgencyAndAccountActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ContactBankData contactBankDataIsEnabledMessage = companion.IsEnabledMessage(transferenceUsingAgencyAndAccountActivity);
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return contactBankDataIsEnabledMessage;
    }
}
