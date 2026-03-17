package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$4 extends FunctionReferenceImpl implements Function1<ReceiptVO, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(receiptVO, "");
            ((TransferenceUsingAgencyAndAccountViewModel) this.receiver).ColorUtils(receiptVO);
        } else {
            Intrinsics.checkNotNullParameter(receiptVO, "");
            ((TransferenceUsingAgencyAndAccountViewModel) this.receiver).ColorUtils(receiptVO);
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(receiptVO);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$4(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountViewModel.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", 0);
    }
}
