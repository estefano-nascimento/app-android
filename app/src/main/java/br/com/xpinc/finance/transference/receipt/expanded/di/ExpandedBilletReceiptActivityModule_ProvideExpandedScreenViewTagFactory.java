package br.com.xpinc.finance.transference.receipt.expanded.di;

import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedBilletReceiptActivityModule_ProvideExpandedScreenViewTagFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<TransferReceiptInformation> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = ColorUtils + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return strFlutterError;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        }
        IsEnabledMessage(this.IsEnabledMessageCompanion.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage(TransferReceiptInformation transferReceiptInformation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = ExpandedBilletReceiptActivityModule.IsEnabledMessage(transferReceiptInformation);
        int i4 = ColorUtils + 101;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
        return strIsEnabledMessage;
    }
}
