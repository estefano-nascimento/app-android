package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeQrCodeUIModel_Factory implements Factory<PixChargeQrCodeUIModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Resources> ColorUtils;
    private final Provider<CustomerCache> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeQrCodeUIModel pixChargeQrCodeUIModelColorUtils = ColorUtils();
        if (i3 == 0) {
            int i4 = 39 / 0;
        }
        return pixChargeQrCodeUIModelColorUtils;
    }

    private PixChargeQrCodeUIModel_Factory(Provider<Resources> provider, Provider<CustomerCache> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PixChargeQrCodeUIModel ColorUtils() {
        int i = 2 % 2;
        PixChargeQrCodeUIModel pixChargeQrCodeUIModel = new PixChargeQrCodeUIModel(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 91;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeQrCodeUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixChargeQrCodeUIModel_Factory ColorUtils(Provider<Resources> provider, Provider<CustomerCache> provider2) {
        int i = 2 % 2;
        PixChargeQrCodeUIModel_Factory pixChargeQrCodeUIModel_Factory = new PixChargeQrCodeUIModel_Factory(provider, provider2);
        int i2 = FlutterError + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 53 / 0;
        }
        return pixChargeQrCodeUIModel_Factory;
    }
}
