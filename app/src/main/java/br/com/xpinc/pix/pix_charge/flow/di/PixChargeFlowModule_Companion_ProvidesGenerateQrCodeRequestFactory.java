package br.com.xpinc.pix.pix_charge.flow.di;

import br.com.xpinc.pix.pix_charge.flow.di.PixChargeFlowModule;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes8.dex */
public final class PixChargeFlowModule_Companion_ProvidesGenerateQrCodeRequestFactory implements Factory<GenerateQrCodeRequest> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final PixChargeFlowModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        GenerateQrCodeRequest generateQrCodeRequestColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            generateQrCodeRequestColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 15 / 0;
        } else {
            generateQrCodeRequestColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = ColorUtils + 1;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return generateQrCodeRequestColorUtilsCompanion;
    }

    private GenerateQrCodeRequest ColorUtilsCompanion() {
        GenerateQrCodeRequest generateQrCodeRequestFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            generateQrCodeRequestFlutterError = FlutterError(this.IsEnabledMessage);
            int i3 = 19 / 0;
        } else {
            generateQrCodeRequestFlutterError = FlutterError(this.IsEnabledMessage);
        }
        int i4 = FlutterError + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return generateQrCodeRequestFlutterError;
    }

    private static GenerateQrCodeRequest FlutterError(PixChargeFlowModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        GenerateQrCodeRequest generateQrCodeRequest = (GenerateQrCodeRequest) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return generateQrCodeRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
