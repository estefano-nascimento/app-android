package br.com.xpinc.pix.pix_receipts.expanded.di;

import br.com.xpinc.pix.pix_receipts.base.domain.model.ReceiptInformation;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptExpandedModule_ProvideReceiptInformationFactory implements Factory<ReceiptInformation> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<PixReceiptExpandedActivity> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ReceiptInformation receiptInformationColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 89 / 0;
        }
        return receiptInformationColorUtils;
    }

    private PixReceiptExpandedModule_ProvideReceiptInformationFactory(Provider<PixReceiptExpandedActivity> provider) {
        this.ColorUtils = provider;
    }

    private ReceiptInformation ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(this.ColorUtils.get());
            throw null;
        }
        ReceiptInformation receiptInformationFlutterError = FlutterError(this.ColorUtils.get());
        int i3 = IsEnabledMessage + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return receiptInformationFlutterError;
        }
        throw null;
    }

    public static PixReceiptExpandedModule_ProvideReceiptInformationFactory IsEnabledMessageCompanion(Provider<PixReceiptExpandedActivity> provider) {
        int i = 2 % 2;
        PixReceiptExpandedModule_ProvideReceiptInformationFactory pixReceiptExpandedModule_ProvideReceiptInformationFactory = new PixReceiptExpandedModule_ProvideReceiptInformationFactory(provider);
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptExpandedModule_ProvideReceiptInformationFactory;
    }

    private static ReceiptInformation FlutterError(PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            PixReceiptExpandedModule.IsEnabledMessage(pixReceiptExpandedActivity);
            throw null;
        }
        ReceiptInformation receiptInformationIsEnabledMessage = PixReceiptExpandedModule.IsEnabledMessage(pixReceiptExpandedActivity);
        int i3 = IsEnabledMessage + 125;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return receiptInformationIsEnabledMessage;
        }
        throw null;
    }
}
