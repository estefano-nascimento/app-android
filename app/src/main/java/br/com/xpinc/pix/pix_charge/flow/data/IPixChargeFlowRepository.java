package br.com.xpinc.pix.pix_charge.flow.data;

import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_service.model.QrCodeDataResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/flow/data/IPixChargeFlowRepository;", "", "Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;", "p0", "Lbr/com/xpinc/pix/pix_service/model/QrCodeDataResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pix/pix_charge/flow/domain/model/GenerateQrCodeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixChargeFlowRepository {
    Object ColorUtilsCompanion(GenerateQrCodeRequest generateQrCodeRequest, Continuation<? super QrCodeDataResponse> continuation);
}
