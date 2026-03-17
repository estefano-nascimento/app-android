package br.com.xpinc.finance.transference.ted.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Request;
import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.finance.transference.ted.data.repository.ITransferenceUsingAgencyAndAccountRepository;
import br.com.xpinc.finance.transference.ted.domain.model.ContactBankData;
import br.com.xpinc.finance.transference.ted.domain.pattern.ITransferenceUsingAgencyAndAccountBuilder;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class TransferenceUsingAgencyAndAccountInteractor_Factory implements Factory<TransferenceUsingAgencyAndAccountInteractor> {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO>> ColorUtils;
    private final Provider<IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request>> ColorUtilsCompanion;
    private final Provider<ITransferenceUsingAgencyAndAccountBuilder> FlutterError;
    private final Provider<ContactBankData> IsEnabledMessage;
    private final Provider<ITransferenceUsingAgencyAndAccountRepository> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TransferenceUsingAgencyAndAccountInteractor transferenceUsingAgencyAndAccountInteractorColorUtils = ColorUtils();
        int i4 = ToggleMessage + 47;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 97 / 0;
        }
        return transferenceUsingAgencyAndAccountInteractorColorUtils;
    }

    private TransferenceUsingAgencyAndAccountInteractor_Factory(Provider<ITransferenceUsingAgencyAndAccountRepository> provider, Provider<IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO>> provider2, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider3, Provider<ContactBankData> provider4, Provider<IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request>> provider5) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtils = provider2;
        this.FlutterError = provider3;
        this.IsEnabledMessage = provider4;
        this.ColorUtilsCompanion = provider5;
    }

    private TransferenceUsingAgencyAndAccountInteractor ColorUtils() {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountInteractor transferenceUsingAgencyAndAccountInteractor = new TransferenceUsingAgencyAndAccountInteractor(this.IsEnabledMessageCompanion.get(), this.ColorUtils.get(), this.FlutterError.get(), this.IsEnabledMessage.get(), this.ColorUtilsCompanion.get());
        int i2 = ToggleMessageCompanion + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return transferenceUsingAgencyAndAccountInteractor;
    }

    public static TransferenceUsingAgencyAndAccountInteractor_Factory ColorUtils(Provider<ITransferenceUsingAgencyAndAccountRepository> provider, Provider<IMapper<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO>> provider2, Provider<ITransferenceUsingAgencyAndAccountBuilder> provider3, Provider<ContactBankData> provider4, Provider<IMapper<TransferenceUsingAgencyAndAccountV2Request, TransferenceUsingAgencyAndAccountV2Request>> provider5) {
        int i = 2 % 2;
        TransferenceUsingAgencyAndAccountInteractor_Factory transferenceUsingAgencyAndAccountInteractor_Factory = new TransferenceUsingAgencyAndAccountInteractor_Factory(provider, provider2, provider3, provider4, provider5);
        int i2 = ToggleMessageCompanion + 7;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return transferenceUsingAgencyAndAccountInteractor_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
