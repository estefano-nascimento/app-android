package br.com.xpinc.pix.pix_receipts.base.domain;

import br.com.xpinc.pix.pix_receipts.base.data.IPixReceiptRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptInteractor_Factory implements Factory<PixReceiptInteractor> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IPixReceiptRepository> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptInteractor pixReceiptInteractorIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixReceiptInteractorIsEnabledMessageCompanion;
        }
        throw null;
    }

    private PixReceiptInteractor_Factory(Provider<IPixReceiptRepository> provider) {
        this.ColorUtils = provider;
    }

    private PixReceiptInteractor IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixReceiptInteractor pixReceiptInteractor = new PixReceiptInteractor(this.ColorUtils.get());
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptInteractor;
    }

    public static PixReceiptInteractor_Factory FlutterError(Provider<IPixReceiptRepository> provider) {
        int i = 2 % 2;
        PixReceiptInteractor_Factory pixReceiptInteractor_Factory = new PixReceiptInteractor_Factory(provider);
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptInteractor_Factory;
    }
}
