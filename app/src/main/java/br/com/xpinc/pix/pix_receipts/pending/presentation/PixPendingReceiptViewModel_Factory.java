package br.com.xpinc.pix.pix_receipts.pending.presentation;

import br.com.xpinc.pix.pix_receipts.pending.analytics.IPixPendingReceiptAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixPendingReceiptViewModel_Factory implements Factory<PixPendingReceiptViewModel> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixPendingReceiptAnalytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixPendingReceiptViewModel pixPendingReceiptViewModelIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return pixPendingReceiptViewModelIsEnabledMessage;
    }

    private PixPendingReceiptViewModel_Factory(Provider<IPixPendingReceiptAnalytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private PixPendingReceiptViewModel IsEnabledMessage() {
        int i = 2 % 2;
        PixPendingReceiptViewModel pixPendingReceiptViewModel = new PixPendingReceiptViewModel(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixPendingReceiptViewModel;
    }

    public static PixPendingReceiptViewModel_Factory IsEnabledMessageCompanion(Provider<IPixPendingReceiptAnalytics> provider) {
        int i = 2 % 2;
        PixPendingReceiptViewModel_Factory pixPendingReceiptViewModel_Factory = new PixPendingReceiptViewModel_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixPendingReceiptViewModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
