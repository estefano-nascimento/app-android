package br.com.xpinc.finance.transference.receipt.expanded.di;

import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class ExpandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory implements Factory<TransferReceiptInformation> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<ExpandedTransferReceiptActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        TransferReceiptInformation transferReceiptInformationIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            transferReceiptInformationIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 99 / 0;
        } else {
            transferReceiptInformationIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = FlutterError + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return transferReceiptInformationIsEnabledMessageCompanion;
    }

    private ExpandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory(Provider<ExpandedTransferReceiptActivity> provider) {
        this.IsEnabledMessage = provider;
    }

    private TransferReceiptInformation IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage.get());
        throw null;
    }

    public static ExpandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory IsEnabledMessage(Provider<ExpandedTransferReceiptActivity> provider) {
        int i = 2 % 2;
        ExpandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory expandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory = new ExpandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory(provider);
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return expandedBilletReceiptActivityModule_ProvideTransferReceiptInformationFactory;
    }

    private static TransferReceiptInformation ColorUtilsCompanion(ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TransferReceiptInformation transferReceiptInformationIsEnabledMessage = ExpandedBilletReceiptActivityModule.IsEnabledMessage(expandedTransferReceiptActivity);
        int i4 = ColorUtils + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return transferReceiptInformationIsEnabledMessage;
    }
}
