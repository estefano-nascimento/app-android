package br.com.xpinc.finance.transference.receipt.expanded.di;

import br.com.xpinc.finance.transference.receipt.expanded.di.ExpandedBilletReceiptActivityModule;
import br.com.xpinc.finance.transference.receipt.expanded.domain.model.TransferReceiptInformation;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class ExpandedBilletReceiptActivityModule_Companion_ProvideExpandedScreenViewTagFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<TransferReceiptInformation> ColorUtilsCompanion;
    private final ExpandedBilletReceiptActivityModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    private String IsEnabledMessage() {
        String strColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            strColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
            int i3 = 96 / 0;
        } else {
            strColorUtils = ColorUtils(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        }
        int i4 = ColorUtils + 33;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return strColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtils(ExpandedBilletReceiptActivityModule.Companion companion, TransferReceiptInformation transferReceiptInformation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = companion.ColorUtilsCompanion(transferReceiptInformation);
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }
}
