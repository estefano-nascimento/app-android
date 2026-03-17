package br.com.xpinc.finance.transference.receipt.expanded.di;

import br.com.xpinc.finance.transference.receipt.expanded.di.ExpandedBilletReceiptActivityModule;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import br.com.xpinc.finance.transference.receipt.expanded.presentation.ExpandedTransferReceiptActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedBilletReceiptActivityModule_Companion_ProvideTransferReceiptInformationFactory implements Factory<TransferReceiptInformation> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ExpandedBilletReceiptActivityModule.Companion ColorUtils;
    private final Provider<ExpandedTransferReceiptActivity> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferReceiptInformation transferReceiptInformationColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 125;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return transferReceiptInformationColorUtils;
    }

    private TransferReceiptInformation ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
        }
        int i3 = 46 / 0;
        return ColorUtilsCompanion(this.ColorUtils, this.ColorUtilsCompanion.get());
    }

    private static TransferReceiptInformation ColorUtilsCompanion(ExpandedBilletReceiptActivityModule.Companion companion, ExpandedTransferReceiptActivity expandedTransferReceiptActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TransferReceiptInformation transferReceiptInformationFlutterError = companion.FlutterError(expandedTransferReceiptActivity);
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return transferReceiptInformationFlutterError;
    }
}
