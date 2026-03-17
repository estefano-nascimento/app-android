package br.com.xpinc.pix.pix_charge.qrcode.di;

import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.qrcode.di.PixChargeQrCodeModule;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeActivity;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class PixChargeQrCodeModule_Companion_ProvidesQrCodeDataFactory implements Factory<QrCodeData> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final PixChargeQrCodeModule.Companion ColorUtilsCompanion;
    private final Provider<PixChargeQrCodeActivity> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        QrCodeData qrCodeDataIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            qrCodeDataIsEnabledMessage = IsEnabledMessage();
            int i3 = 69 / 0;
        } else {
            qrCodeDataIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return qrCodeDataIsEnabledMessage;
    }

    private QrCodeData IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        QrCodeData qrCodeDataColorUtils = ColorUtils(this.ColorUtilsCompanion, this.FlutterError.get());
        int i4 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return qrCodeDataColorUtils;
        }
        throw null;
    }

    private static QrCodeData ColorUtils(PixChargeQrCodeModule.Companion companion, PixChargeQrCodeActivity pixChargeQrCodeActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        QrCodeData qrCodeData = (QrCodeData) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(pixChargeQrCodeActivity), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return qrCodeData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
