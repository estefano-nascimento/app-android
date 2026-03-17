package br.com.xpinc.acquisition.base.domain.mapper.requestbody;

import br.com.xpinc.acquisition.base.model.AcquisitionOrderBodyResponse;
import br.com.xpinc.acquisition.commons.mapper.INullableMapper;
import br.com.xpinc.acquisition.components.model.types.AcquisitionTermType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionRequestBodyVO;
import javax.inject.Inject;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/requestbody/AcquisitionRequestBodyMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/INullableMapper;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "<init>", "()V", "p0", "ColorUtils", "(Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRequestBodyMapper implements INullableMapper<AcquisitionOrderBodyResponse, AcquisitionRequestBodyVO> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public AcquisitionRequestBodyMapper() {
    }

    public static AcquisitionRequestBodyVO ColorUtils(AcquisitionOrderBodyResponse p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == null) {
            return null;
        }
        String offerCode = p0.getOfferCode();
        AcquisitionTermType.Companion companion = AcquisitionTermType.INSTANCE;
        AcquisitionTermType acquisitionTermTypeColorUtilsCompanion = AcquisitionTermType.Companion.ColorUtilsCompanion(p0.getTermType());
        String quantityOrdered = p0.getQuantityOrdered();
        String orderDate = p0.getOrderDate();
        String modality = p0.getModality();
        Long assetId = p0.getAssetId();
        Double valueOrdered = p0.getValueOrdered();
        Integer channel = p0.getChannel();
        String reasonException = p0.getReasonException();
        String requestingUser = p0.getRequestingUser();
        String offeringId = p0.getOfferingId();
        Long customerCode = p0.getCustomerCode();
        Integer modalityId = p0.getModalityId();
        Integer requestedValue = p0.getRequestedValue();
        Double requestedPrice = p0.getRequestedPrice();
        Double reservedValue = p0.getReservedValue();
        Double value = p0.getValue();
        String str = null;
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = new AcquisitionRequestBodyVO(offerCode, acquisitionTermTypeColorUtilsCompanion, quantityOrdered, assetId, valueOrdered, orderDate, modality, channel, reasonException, requestingUser, str, offeringId, customerCode, modalityId, requestedValue, reservedValue, requestedPrice, p0.getFundId(), p0.getOperationType(), value, p0.getRedemptionAccountType(), null, null, p0.getRedemptionValue(), p0.isTotalRedemption(), p0.getAccountSelected(), p0.getCpRiskAccepted(), p0.getAgreementType(), 6292480, null);
        int i4 = ColorUtils + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionRequestBodyVO;
    }
}
