package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_account.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountResponse;
import br.com.xpinc.finance.transference.service.model.AccountDetailsResponse;
import br.com.xpinc.finance.transference.ui.components.bottom_sheet.account_confirmation.model.BeneficiaryInformation;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class AccountDetailsInteractor$getBeneficiaryInformation$1 extends FunctionReferenceImpl implements Function1<XPDigitalAccountResponse<AccountDetailsResponse>, BeneficiaryInformation> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final BeneficiaryInformation IsEnabledMessage(XPDigitalAccountResponse<AccountDetailsResponse> xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
            return (BeneficiaryInformation) ((IMapper) this.receiver).IsEnabledMessageCompanion(xPDigitalAccountResponse);
        }
        Intrinsics.checkNotNullParameter(xPDigitalAccountResponse, "");
        int i3 = 22 / 0;
        return (BeneficiaryInformation) ((IMapper) this.receiver).IsEnabledMessageCompanion(xPDigitalAccountResponse);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ BeneficiaryInformation invoke(XPDigitalAccountResponse<AccountDetailsResponse> xPDigitalAccountResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        BeneficiaryInformation beneficiaryInformationIsEnabledMessage = IsEnabledMessage(xPDigitalAccountResponse);
        int i4 = ColorUtils + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return beneficiaryInformationIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    AccountDetailsInteractor$getBeneficiaryInformation$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
