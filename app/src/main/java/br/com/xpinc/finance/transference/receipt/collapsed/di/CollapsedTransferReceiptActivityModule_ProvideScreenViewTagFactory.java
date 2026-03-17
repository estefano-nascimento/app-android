package br.com.xpinc.finance.transference.receipt.collapsed.di;

import br.com.xpinc.financecomponenents.success.model.ReceiptVO;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class CollapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory implements Factory<String> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<ReceiptVO> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private CollapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory(Provider<ReceiptVO> provider) {
        this.ColorUtils = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.ColorUtils.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static CollapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory ColorUtilsCompanion(Provider<ReceiptVO> provider) {
        int i = 2 % 2;
        CollapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory collapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory = new CollapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory(provider);
        int i2 = IsEnabledMessageCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return collapsedTransferReceiptActivityModule_ProvideScreenViewTagFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion(ReceiptVO receiptVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(CollapsedTransferReceiptActivityModule.ColorUtilsCompanion(receiptVO), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
