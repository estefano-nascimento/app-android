package br.com.xpinc.finance.transference.receipt.collapsed.di;

import br.com.xpinc.finance.transference.receipt.collapsed.di.CollapsedTransferReceiptActivityModule;
import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CollapsedTransferReceiptActivityModule_Companion_ProvideBilletInformationFactory implements Factory<ReceiptVO> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<CollapsedTransferReceiptActivity> ColorUtils;
    private final CollapsedTransferReceiptActivityModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        ReceiptVO receiptVOFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            receiptVOFlutterError = FlutterError();
            int i3 = 92 / 0;
        } else {
            receiptVOFlutterError = FlutterError();
        }
        int i4 = FlutterError + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptVOFlutterError;
    }

    private ReceiptVO FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtils.get());
        int i4 = ColorUtilsCompanion + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return receiptVOIsEnabledMessage;
        }
        throw null;
    }

    private static ReceiptVO IsEnabledMessage(CollapsedTransferReceiptActivityModule.Companion companion, CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOFlutterError = companion.FlutterError(collapsedTransferReceiptActivity);
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return receiptVOFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
