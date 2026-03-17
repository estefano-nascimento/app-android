package br.com.xpinc.pix.pix_charge.flow.di;

import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory implements Factory<GenerateQrCodeRequest> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static final PixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory IsEnabledMessage = new PixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GenerateQrCodeRequest generateQrCodeRequestColorUtils = ColorUtils();
        int i4 = FlutterError + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 71 / 0;
        }
        return generateQrCodeRequestColorUtils;
    }

    static {
        int i = ColorUtils + 53;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static GenerateQrCodeRequest ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        GenerateQrCodeRequest generateQrCodeRequestColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return generateQrCodeRequestColorUtilsCompanion;
        }
        throw null;
    }

    private static GenerateQrCodeRequest ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GenerateQrCodeRequest generateQrCodeRequest = (GenerateQrCodeRequest) Preconditions.IsEnabledMessage(PixChargeFlowModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return generateQrCodeRequest;
    }

    public static PixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        PixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory pixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory = IsEnabledMessage;
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 0 / 0;
        }
        return pixChargeFlowModule_ProvidesGenerateQrCodeRequestFactory;
    }
}
