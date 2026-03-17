package br.com.xpinc.finance.transference.ted.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountUIModel_Factory implements Factory<TransferenceUsingAgencyAndAccountUIModel> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Resources> ColorUtils;
    private final Provider<IRunningAppStrategy> ColorUtilsCompanion;
    private final Provider<ContactBankData> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountUIModel transferenceUsingAgencyAndAccountUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return transferenceUsingAgencyAndAccountUIModelIsEnabledMessageCompanion;
    }

    private TransferenceUsingAgencyAndAccountUIModel_Factory(Provider<Resources> provider, Provider<ContactBankData> provider2, Provider<IRunningAppStrategy> provider3) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
        this.ColorUtilsCompanion = provider3;
    }

    private TransferenceUsingAgencyAndAccountUIModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountUIModel transferenceUsingAgencyAndAccountUIModel = new TransferenceUsingAgencyAndAccountUIModel(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountUIModel;
    }

    public static TransferenceUsingAgencyAndAccountUIModel_Factory IsEnabledMessageCompanion(Provider<Resources> provider, Provider<ContactBankData> provider2, Provider<IRunningAppStrategy> provider3) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountUIModel_Factory transferenceUsingAgencyAndAccountUIModel_Factory = new TransferenceUsingAgencyAndAccountUIModel_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountUIModel_Factory;
    }
}
