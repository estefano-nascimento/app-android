package br.com.xpinc.pix.pix_receipts.expanded.di;

import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptExpandedModule_ProvideReceiptIdFactory implements Factory<String> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PixReceiptExpandedActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = FlutterError + 75;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixReceiptExpandedModule_ProvideReceiptIdFactory(Provider<PixReceiptExpandedActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    public static PixReceiptExpandedModule_ProvideReceiptIdFactory FlutterError(Provider<PixReceiptExpandedActivity> provider) {
        int i = 2 % 2;
        PixReceiptExpandedModule_ProvideReceiptIdFactory pixReceiptExpandedModule_ProvideReceiptIdFactory = new PixReceiptExpandedModule_ProvideReceiptIdFactory(provider);
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptExpandedModule_ProvideReceiptIdFactory;
    }

    private static String ColorUtilsCompanion(PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return PixReceiptExpandedModule.ColorUtilsCompanion(pixReceiptExpandedActivity);
        }
        PixReceiptExpandedModule.ColorUtilsCompanion(pixReceiptExpandedActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
