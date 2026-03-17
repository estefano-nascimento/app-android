package br.com.xpinc.finance.transference.receipt.collapsed.di;

import br.com.xpinc.finance.transference.receipt.collapsed.di.CollapsedTransferReceiptActivityModule;
import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CollapsedTransferReceiptActivityModule_Companion_ProvideScreenViewTagFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<ReceiptVO> FlutterError;
    private final CollapsedTransferReceiptActivityModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    private String IsEnabledMessageCompanion() {
        String strIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get());
            int i3 = 28 / 0;
        } else {
            strIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.FlutterError.get());
        }
        int i4 = ColorUtils + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessage(CollapsedTransferReceiptActivityModule.Companion companion, ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(receiptVO), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
