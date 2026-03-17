package br.com.xpinc.finance.transference.ted.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TransferenceUsingAgencyAndAccountV2Response;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1 extends FunctionReferenceImpl implements Function1<TransferenceUsingAgencyAndAccountV2Response, ReceiptVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final ReceiptVO IsEnabledMessage(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(transferenceUsingAgencyAndAccountV2Response, "");
        ReceiptVO receiptVO = (ReceiptVO) ((IMapper) this.receiver).IsEnabledMessageCompanion(transferenceUsingAgencyAndAccountV2Response);
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return receiptVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ ReceiptVO invoke(TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i2 % 128;
        TransferenceUsingAgencyAndAccountV2Response transferenceUsingAgencyAndAccountV2Response2 = transferenceUsingAgencyAndAccountV2Response;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(transferenceUsingAgencyAndAccountV2Response2);
        }
        IsEnabledMessage(transferenceUsingAgencyAndAccountV2Response2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    TransferenceUsingAgencyAndAccountInteractor$requestTransferenceUsingAgencyAndAccount$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
