package br.com.xpinc.finance.transference.ted.presentation;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$setupObservers$1 extends FunctionReferenceImpl implements Function1<ReceiptVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final void IsEnabledMessageCompanion(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(receiptVO, "");
        TransferenceUsingAgencyAndAccountActivity.IsEnabledMessageCompanion((TransferenceUsingAgencyAndAccountActivity) this.receiver, receiptVO);
        int i4 = IsEnabledMessage + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(receiptVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    TransferenceUsingAgencyAndAccountActivity$setupObservers$1(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/financecomponenents/success/model/ReceiptVO;)V", 0);
    }
}
