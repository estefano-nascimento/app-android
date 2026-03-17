package br.com.xpinc.finance.transference.receipt.collapsed.di;

import br.com.xpinc.finance.transference.receipt.collapsed.presentation.CollapsedTransferReceiptActivity;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CollapsedTransferReceiptActivityModule_ProvideBilletInformationFactory implements Factory<ReceiptVO> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<CollapsedTransferReceiptActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        ReceiptVO receiptVOIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return receiptVOIsEnabledMessageCompanion;
    }

    private CollapsedTransferReceiptActivityModule_ProvideBilletInformationFactory(Provider<CollapsedTransferReceiptActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private ReceiptVO IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOFlutterError = FlutterError(this.IsEnabledMessage.get());
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return receiptVOFlutterError;
        }
        throw null;
    }

    public static CollapsedTransferReceiptActivityModule_ProvideBilletInformationFactory IsEnabledMessageCompanion(Provider<CollapsedTransferReceiptActivity> provider) {
        int i = 2 % 2;
        CollapsedTransferReceiptActivityModule_ProvideBilletInformationFactory collapsedTransferReceiptActivityModule_ProvideBilletInformationFactory = new CollapsedTransferReceiptActivityModule_ProvideBilletInformationFactory(provider);
        int i2 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return collapsedTransferReceiptActivityModule_ProvideBilletInformationFactory;
    }

    private static ReceiptVO FlutterError(CollapsedTransferReceiptActivity collapsedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ReceiptVO receiptVOColorUtils = CollapsedTransferReceiptActivityModule.ColorUtils(collapsedTransferReceiptActivity);
        int i4 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptVOColorUtils;
    }
}
