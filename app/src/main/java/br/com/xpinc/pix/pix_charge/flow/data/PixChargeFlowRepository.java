package br.com.xpinc.pix.pix_charge.flow.data;

import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.QrCodeDataResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/data/PixChargeFlowRepository;", "Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;)V", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeFlowRepository implements IPixChargeFlowRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final IPixRequestHandler IsEnabledMessage;

    @Inject
    public PixChargeFlowRepository(IPixRequestHandler iPixRequestHandler) {
        Intrinsics.checkNotNullParameter(iPixRequestHandler, "");
        this.IsEnabledMessage = iPixRequestHandler;
    }

    @Override // br.com.xpinc.pix.pix_charge.flow.data.IPixChargeFlowRepository
    public final Object ColorUtilsCompanion(GenerateQrCodeRequest generateQrCodeRequest, Continuation<? super QrCodeDataResponse> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IPixRequestHandler iPixRequestHandler = this.IsEnabledMessage;
        Double amount = generateQrCodeRequest.getAmount();
        String key = generateQrCodeRequest.getKey();
        String description = generateQrCodeRequest.getDescription();
        if (description == null) {
            description = "";
        }
        Object objIsEnabledMessage = iPixRequestHandler.IsEnabledMessage(amount, key, description, continuation);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }
}
