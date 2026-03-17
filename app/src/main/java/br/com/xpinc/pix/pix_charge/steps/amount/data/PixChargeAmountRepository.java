package br.com.xpinc.pix.pix_charge.steps.amount.data;

import br.com.xpinc.pix.pix_service.api.IPixRequestHandler;
import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0096@¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/steps/amount/data/PixChargeAmountRepository;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/data/IPixChargeAmountRepository;", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;)V", "", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_service/api/IPixRequestHandler;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeAmountRepository implements IPixChargeAmountRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IPixRequestHandler ColorUtils;

    @Inject
    public PixChargeAmountRepository(IPixRequestHandler iPixRequestHandler) {
        Intrinsics.checkNotNullParameter(iPixRequestHandler, "");
        this.ColorUtils = iPixRequestHandler;
    }

    @Override // br.com.xpinc.pix.pix_charge.steps.amount.data.IPixChargeAmountRepository
    public final Object IsEnabledMessageCompanion(Continuation<? super List<PixKeyResponse>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = this.ColorUtils.ColorUtils(continuation);
        int i4 = ColorUtils + 5;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        throw null;
    }
}
