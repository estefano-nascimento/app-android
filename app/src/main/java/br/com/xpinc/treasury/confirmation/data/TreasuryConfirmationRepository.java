package br.com.xpinc.treasury.confirmation.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderBody;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderRequest;
import br.com.xpinc.acquisition.components.model.types.AcquisitionTermType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\n2\u0006\u0010\u0003\u001a\u00020\u000e2\b\u0010\b\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/data/TreasuryConfirmationRepository;", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;", "p0", "<init>", "(Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;)V", "", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "ColorUtils", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;)Lio/reactivex/Single;", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryConfirmationRepository implements ITreasuryConfirmationRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ITreasuryConfirmationService IsEnabledMessageCompanion;

    @Inject
    public TreasuryConfirmationRepository(ITreasuryConfirmationService iTreasuryConfirmationService) {
        Intrinsics.checkNotNullParameter(iTreasuryConfirmationService, "");
        this.IsEnabledMessageCompanion = iTreasuryConfirmationService;
    }

    @Override // br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationRepository
    public final Single<AcquisitionConfigResponse> ColorUtils(String p0, double p1, String p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Single<AcquisitionConfigResponse> singleColorUtils = this.IsEnabledMessageCompanion.ColorUtils(p0, p1, p2);
        int i4 = IsEnabledMessageCompanion + 121;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationRepository
    public final Single<AcquisitionOrderResultResponse> IsEnabledMessage(AcquisitionOrderRequest p0, Boolean p1) {
        Integer type;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ITreasuryConfirmationService iTreasuryConfirmationService = this.IsEnabledMessageCompanion;
        String urlPath = p0.getUrlPath();
        String strJoinToString$default = CollectionsKt.joinToString$default(p0.getKeys(), ",", null, null, 0, null, null, 62, null);
        AcquisitionRequestBodyVO body = p0.getBody();
        String offerCode = body.getOfferCode();
        AcquisitionTermType termType = body.getTermType();
        if (termType != null) {
            int i4 = ColorUtils + 99;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            type = termType.getType();
        } else {
            int i6 = IsEnabledMessageCompanion + 91;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            type = null;
        }
        return iTreasuryConfirmationService.IsEnabledMessageCompanion(urlPath, strJoinToString$default, new AcquisitionOrderBody(offerCode, type, body.getQuantityOrdered(), body.getOrderDate(), null, null, null, null, null, null, null, null, null, null, p1, null, null, 114672, null));
    }
}
