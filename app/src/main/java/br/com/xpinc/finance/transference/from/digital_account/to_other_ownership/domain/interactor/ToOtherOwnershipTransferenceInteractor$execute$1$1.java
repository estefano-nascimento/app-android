package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.domain.interactor;

import br.com.xpinc.finance.service.core.model.XPDigitalAccountBody;
import br.com.xpinc.finance.transference.service.model.TransferenceToOtherXPAccountResponse;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceInteractor$execute$1$1 extends FunctionReferenceImpl implements Function1<XPDigitalAccountBody<TransferenceToOtherXPAccountResponse>, ReceiptVO> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final ReceiptVO IsEnabledMessageCompanion(XPDigitalAccountBody<TransferenceToOtherXPAccountResponse> xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPDigitalAccountBody, "");
        ReceiptVO receiptVO = (ReceiptVO) ((IMapper) this.receiver).IsEnabledMessageCompanion(xPDigitalAccountBody);
        int i4 = ColorUtilsCompanion + 7;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return receiptVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ ReceiptVO invoke(XPDigitalAccountBody<TransferenceToOtherXPAccountResponse> xPDigitalAccountBody) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOIsEnabledMessageCompanion = IsEnabledMessageCompanion(xPDigitalAccountBody);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = FlutterError + 99;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return receiptVOIsEnabledMessageCompanion;
    }

    ToOtherOwnershipTransferenceInteractor$execute$1$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
