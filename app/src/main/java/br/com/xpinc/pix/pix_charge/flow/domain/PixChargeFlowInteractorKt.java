package br.com.xpinc.pix.pix_charge.flow.domain;

import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_service.model.QrCodeDataResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "p0", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;", "ColorUtils", "(Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;)Lbr/com/xpinc/pix/pix_charge/flow/domain/model/QrCodeData;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowInteractorKt {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public static final /* synthetic */ QrCodeData IsEnabledMessage(QrCodeDataResponse qrCodeDataResponse, GenerateQrCodeRequest generateQrCodeRequest) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        QrCodeData qrCodeDataColorUtils = ColorUtils(qrCodeDataResponse, generateQrCodeRequest);
        int i4 = ColorUtilsCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return qrCodeDataColorUtils;
    }

    private static final QrCodeData ColorUtils(QrCodeDataResponse qrCodeDataResponse, GenerateQrCodeRequest generateQrCodeRequest) {
        int i = 2 % 2;
        QrCodeData qrCodeData = new QrCodeData(qrCodeDataResponse.getQrcodeBase64(), qrCodeDataResponse.getQrcodePayload(), generateQrCodeRequest.getMaskedKey(), generateQrCodeRequest.getDescription(), generateQrCodeRequest.getAmount());
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return qrCodeData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
