package br.com.xpinc.pix.pix_charge.qrcode.presentation;

import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeQrCodeViewModel_Factory implements Factory<PixChargeQrCodeViewModel> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final Provider<IPixChargeQrCodeUIModel> FlutterError;
    private final Provider<QrCodeData> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        PixChargeQrCodeViewModel pixChargeQrCodeViewModelFlutterError = FlutterError();
        int i3 = ColorUtils + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return pixChargeQrCodeViewModelFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private PixChargeQrCodeViewModel_Factory(Provider<QrCodeData> provider, Provider<IPixChargeQrCodeUIModel> provider2) {
        this.IsEnabledMessage = provider;
        this.FlutterError = provider2;
    }

    private PixChargeQrCodeViewModel FlutterError() {
        int i = 2 % 2;
        PixChargeQrCodeViewModel pixChargeQrCodeViewModel = new PixChargeQrCodeViewModel(this.IsEnabledMessage.get(), this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeQrCodeViewModel;
        }
        throw null;
    }

    public static PixChargeQrCodeViewModel_Factory FlutterError(Provider<QrCodeData> provider, Provider<IPixChargeQrCodeUIModel> provider2) {
        int i = 2 % 2;
        PixChargeQrCodeViewModel_Factory pixChargeQrCodeViewModel_Factory = new PixChargeQrCodeViewModel_Factory(provider, provider2);
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 9 / 0;
        }
        return pixChargeQrCodeViewModel_Factory;
    }
}
