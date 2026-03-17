package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$1 extends FunctionReferenceImpl implements Function1<ReceiptVO, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void IsEnabledMessageCompanion(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptVO, "");
        ToOtherOwnershipTransferenceViewModel.FlutterError((ToOtherOwnershipTransferenceViewModel) this.receiver, receiptVO);
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(receiptVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 119;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    ToOtherOwnershipTransferenceViewModel$sendThirdPartyTransferRequest$1(Object obj) {
        super(1, obj, ToOtherOwnershipTransferenceViewModel.class, "onTransferRequestSuccess", "onTransferRequestSuccess(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", 0);
    }
}
