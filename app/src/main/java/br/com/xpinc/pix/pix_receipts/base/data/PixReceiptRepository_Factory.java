package br.com.xpinc.pix.pix_receipts.base.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptRepository_Factory implements Factory<PixReceiptRepository> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IPixRequestHandler> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        throw null;
    }

    private PixReceiptRepository_Factory(Provider<IPixRequestHandler> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private PixReceiptRepository ColorUtils() {
        int i = 2 % 2;
        PixReceiptRepository pixReceiptRepository = new PixReceiptRepository(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixReceiptRepository;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixReceiptRepository_Factory IsEnabledMessageCompanion(Provider<IPixRequestHandler> provider) {
        int i = 2 % 2;
        PixReceiptRepository_Factory pixReceiptRepository_Factory = new PixReceiptRepository_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptRepository_Factory;
    }
}
