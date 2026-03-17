package br.com.xpinc.pix.pix_receipts.expanded.di;

import br.com.xpinc.pix.pix_receipts.expanded.di.PixReceiptExpandedModule;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PixReceiptExpandedModule_Companion_ProvideReceiptIdFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<PixReceiptExpandedActivity> ColorUtils;
    private final PixReceiptExpandedModule.Companion FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtilsCompanion;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.FlutterError, this.ColorUtils.get());
        }
        FlutterError(this.FlutterError, this.ColorUtils.get());
        throw null;
    }

    private static String FlutterError(PixReceiptExpandedModule.Companion companion, PixReceiptExpandedActivity pixReceiptExpandedActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = companion.FlutterError(pixReceiptExpandedActivity);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return strFlutterError;
    }
}
