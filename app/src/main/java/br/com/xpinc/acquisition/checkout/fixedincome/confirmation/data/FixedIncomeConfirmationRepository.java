package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data;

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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u0006\u0010\u0003\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;", "p0", "<init>", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;", "", "p1", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderRequest;Ljava/lang/Boolean;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FixedIncomeConfirmationRepository implements IFixedIncomeConfirmationRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FixedIncomeConfirmationService ColorUtils;

    @Inject
    public FixedIncomeConfirmationRepository(FixedIncomeConfirmationService fixedIncomeConfirmationService) {
        Intrinsics.checkNotNullParameter(fixedIncomeConfirmationService, "");
        this.ColorUtils = fixedIncomeConfirmationService;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.IFixedIncomeConfirmationRepository
    public final Single<AcquisitionConfigResponse> FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<AcquisitionConfigResponse> singleColorUtils = this.ColorUtils.ColorUtils(p0);
        int i4 = ColorUtilsCompanion + 17;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleColorUtils;
    }

    @Override // br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.IFixedIncomeConfirmationRepository
    public final Single<AcquisitionOrderResultResponse> ColorUtilsCompanion(AcquisitionOrderRequest p0, Boolean p1) {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FixedIncomeConfirmationService fixedIncomeConfirmationService = this.ColorUtils;
        String urlPath = p0.getUrlPath();
        String strJoinToString$default = CollectionsKt.joinToString$default(p0.getKeys(), ",", null, null, 0, null, null, 62, null);
        AcquisitionRequestBodyVO body = p0.getBody();
        String offerCode = body.getOfferCode();
        AcquisitionTermType termType = body.getTermType();
        if (termType != null) {
            Integer type = termType.getType();
            int i4 = ColorUtilsCompanion + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 % 4;
            }
            num = type;
        } else {
            num = null;
        }
        return fixedIncomeConfirmationService.IsEnabledMessage(urlPath, strJoinToString$default, new AcquisitionOrderBody(offerCode, num, body.getQuantityOrdered(), null, null, null, null, null, null, body.getAutomaticInvestmentEnabled(), body.getAutomaticInvestmentVersion(), null, null, null, p1, body.getCpRiskAccepted(), body.getAgreementType(), 14840, null));
    }
}
