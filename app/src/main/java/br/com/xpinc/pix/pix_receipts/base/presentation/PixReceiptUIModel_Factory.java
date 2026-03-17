package br.com.xpinc.pix.pix_receipts.base.presentation;

import android.content.res.Resources;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptUIModel_Factory implements Factory<PixReceiptUIModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Resources> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        PixReceiptUIModel pixReceiptUIModelIsEnabledMessage = IsEnabledMessage();
        int i3 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return pixReceiptUIModelIsEnabledMessage;
        }
        throw null;
    }

    private PixReceiptUIModel_Factory(Provider<Resources> provider) {
        this.FlutterError = provider;
    }

    private PixReceiptUIModel IsEnabledMessage() {
        int i = 2 % 2;
        PixReceiptUIModel pixReceiptUIModel = new PixReceiptUIModel(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptUIModel;
    }

    public static PixReceiptUIModel_Factory ColorUtils(Provider<Resources> provider) {
        int i = 2 % 2;
        PixReceiptUIModel_Factory pixReceiptUIModel_Factory = new PixReceiptUIModel_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixReceiptUIModel_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
