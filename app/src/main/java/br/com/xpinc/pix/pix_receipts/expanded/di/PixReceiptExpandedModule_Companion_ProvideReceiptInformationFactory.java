package br.com.xpinc.pix.pix_receipts.expanded.di;

import br.com.xpinc.pix.pix_receipts.base.domain.model.ReceiptInformation;
import br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PixReceiptExpandedModule_Companion_ProvideReceiptInformationFactory implements Factory<ReceiptInformation> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<PixReceiptExpandedActivity> FlutterError;
    private final PixReceiptExpandedModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        ReceiptInformation receiptInformationColorUtils = ColorUtils();
        int i3 = IsEnabledMessageCompanion + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return receiptInformationColorUtils;
        }
        throw null;
    }

    private ReceiptInformation ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ReceiptInformation receiptInformationColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtils + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return receiptInformationColorUtilsCompanion;
    }

    private static ReceiptInformation ColorUtilsCompanion(PixReceiptExpandedModule.Companion companion, PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            companion.ColorUtilsCompanion(pixReceiptExpandedActivity);
            throw null;
        }
        ReceiptInformation receiptInformationColorUtilsCompanion = companion.ColorUtilsCompanion(pixReceiptExpandedActivity);
        int i3 = ColorUtils + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return receiptInformationColorUtilsCompanion;
    }
}
