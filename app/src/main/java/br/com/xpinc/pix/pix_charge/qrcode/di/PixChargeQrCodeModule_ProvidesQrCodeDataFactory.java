package br.com.xpinc.pix.pix_charge.qrcode.di;

import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeQrCodeModule_ProvidesQrCodeDataFactory implements Factory<QrCodeData> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PixChargeQrCodeActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QrCodeData qrCodeDataFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 87;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return qrCodeDataFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixChargeQrCodeModule_ProvidesQrCodeDataFactory(Provider<PixChargeQrCodeActivity> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private QrCodeData FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion.get());
        throw null;
    }

    public static PixChargeQrCodeModule_ProvidesQrCodeDataFactory ColorUtils(Provider<PixChargeQrCodeActivity> provider) {
        int i = 2 % 2;
        PixChargeQrCodeModule_ProvidesQrCodeDataFactory pixChargeQrCodeModule_ProvidesQrCodeDataFactory = new PixChargeQrCodeModule_ProvidesQrCodeDataFactory(provider);
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeQrCodeModule_ProvidesQrCodeDataFactory;
    }

    private static QrCodeData ColorUtilsCompanion(PixChargeQrCodeActivity pixChargeQrCodeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QrCodeData qrCodeData = (QrCodeData) Preconditions.IsEnabledMessage(PixChargeQrCodeModule.IsEnabledMessage(pixChargeQrCodeActivity), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return qrCodeData;
    }
}
