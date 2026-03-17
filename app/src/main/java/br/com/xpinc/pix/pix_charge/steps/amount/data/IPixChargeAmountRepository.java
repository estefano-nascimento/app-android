package br.com.xpinc.pix.pix_charge.steps.amount.data;

import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H¦@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IPixChargeAmountRepository {
    Object IsEnabledMessageCompanion(Continuation<? super List<PixKeyResponse>> continuation);
}
