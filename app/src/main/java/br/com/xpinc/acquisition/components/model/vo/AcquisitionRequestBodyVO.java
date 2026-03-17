package br.com.xpinc.acquisition.components.model.vo;

import br.com.xpinc.acquisition.components.model.types.AcquisitionTermType;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsflyer.AppsFlyerProperties;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b]\b\u0086\b\u0018\u00002\u00020\u0001B×\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010'J\u0012\u0010+\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0012\u0010-\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b-\u0010.J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010'J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010'J\u0012\u00101\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010'J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010'J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010'J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010'J\u0012\u00107\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b7\u0010,J\u0012\u00108\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b8\u00102J\u0012\u00109\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b9\u00102J\u0012\u0010:\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b:\u0010.J\u0012\u0010;\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b;\u0010.J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010'J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010'J\u0012\u0010>\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b>\u0010.J\u0012\u0010?\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b?\u00102J\u0012\u0010@\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010'J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010'J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010'J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010'J\u0012\u0010F\u001a\u0004\u0018\u00010\u001cHÆ\u0003¢\u0006\u0004\bF\u0010AJ\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010'Jà\u0002\u0010H\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bH\u0010IJ\u001a\u0010K\u001a\u00020\u001c2\b\u0010J\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bK\u0010LJ\u0010\u0010M\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bM\u0010NJ\u0010\u0010O\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bO\u0010'R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010P\u001a\u0004\bQ\u0010'R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010R\u001a\u0004\bS\u0010)R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010P\u001a\u0004\bT\u0010'R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010U\u001a\u0004\bV\u0010,R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010W\u001a\u0004\bX\u0010.R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010P\u001a\u0004\bY\u0010'\"\u0004\bZ\u0010[R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010P\u001a\u0004\b\\\u0010'\"\u0004\b]\u0010[R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010^\u001a\u0004\b_\u00102\"\u0004\b`\u0010aR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010P\u001a\u0004\bb\u0010'\"\u0004\bc\u0010[R$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010P\u001a\u0004\bd\u0010'\"\u0004\be\u0010[R$\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010P\u001a\u0004\bf\u0010'\"\u0004\bg\u0010[R$\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010P\u001a\u0004\bh\u0010'\"\u0004\bi\u0010[R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bj\u0010,R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010^\u001a\u0004\bk\u00102R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010^\u001a\u0004\bl\u00102R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010W\u001a\u0004\bm\u0010.R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010W\u001a\u0004\bn\u0010.R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010P\u001a\u0004\bo\u0010'R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010P\u001a\u0004\bp\u0010'R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010W\u001a\u0004\bq\u0010.R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010^\u001a\u0004\br\u00102R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010s\u001a\u0004\bt\u0010AR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010P\u001a\u0004\bu\u0010'R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010P\u001a\u0004\bv\u0010'R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b \u0010P\u001a\u0004\b \u0010'R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010P\u001a\u0004\bw\u0010'R\u001c\u0010\"\u001a\u0004\u0018\u00010\u001c8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010s\u001a\u0004\bx\u0010AR\u001c\u0010#\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010P\u001a\u0004\by\u0010'"}, d2 = {"Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "", "", "offerCode", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "termType", "quantityOrdered", "", "assetId", "", "valueOrdered", "orderDate", "modality", "", AppsFlyerProperties.CHANNEL, "reasonException", "requestingUser", "ip", "offeringId", "customerCode", "modalityId", "requestedValue", "reservedValue", "requestedPrice", "fundId", "operationType", "value", "redemptionAccountType", "", "automaticInvestmentEnabled", "automaticInvestmentVersion", "redemptionValue", "isTotalRedemption", "accountSelected", "cpRiskAccepted", "agreementType", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "component3", "component4", "()Ljava/lang/Long;", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "()Ljava/lang/Boolean;", "component23", "component24", "component25", "component26", "component27", "component28", "copy", "(Ljava/lang/String;Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionRequestBodyVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOfferCode", "Lbr/com/xpinc/acquisition/components/model/types/AcquisitionTermType;", "getTermType", "getQuantityOrdered", "Ljava/lang/Long;", "getAssetId", "Ljava/lang/Double;", "getValueOrdered", "getOrderDate", "setOrderDate", "(Ljava/lang/String;)V", "getModality", "setModality", "Ljava/lang/Integer;", "getChannel", "setChannel", "(Ljava/lang/Integer;)V", "getReasonException", "setReasonException", "getRequestingUser", "setRequestingUser", "getIp", "setIp", "getOfferingId", "setOfferingId", "getCustomerCode", "getModalityId", "getRequestedValue", "getReservedValue", "getRequestedPrice", "getFundId", "getOperationType", "getValue", "getRedemptionAccountType", "Ljava/lang/Boolean;", "getAutomaticInvestmentEnabled", "getAutomaticInvestmentVersion", "getRedemptionValue", "getAccountSelected", "getCpRiskAccepted", "getAgreementType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRequestBodyVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String accountSelected;
    private final String agreementType;
    private final Long assetId;
    private final Boolean automaticInvestmentEnabled;
    private final String automaticInvestmentVersion;
    private Integer channel;
    private final Boolean cpRiskAccepted;
    private final Long customerCode;
    private final String fundId;
    private String ip;
    private final String isTotalRedemption;
    private String modality;
    private final Integer modalityId;
    private final String offerCode;
    private String offeringId;
    private final String operationType;
    private String orderDate;
    private final String quantityOrdered;
    private String reasonException;
    private final Integer redemptionAccountType;
    private final String redemptionValue;
    private final Double requestedPrice;
    private final Integer requestedValue;
    private String requestingUser;
    private final Double reservedValue;
    private final AcquisitionTermType termType;
    private final Double value;
    private final Double valueOrdered;

    public AcquisitionRequestBodyVO(String str, AcquisitionTermType acquisitionTermType, String str2, Long l, Double d, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, Long l2, Integer num2, Integer num3, Double d2, Double d3, String str9, String str10, Double d4, Integer num4, Boolean bool, String str11, String str12, String str13, String str14, Boolean bool2, String str15) {
        this.offerCode = str;
        this.termType = acquisitionTermType;
        this.quantityOrdered = str2;
        this.assetId = l;
        this.valueOrdered = d;
        this.orderDate = str3;
        this.modality = str4;
        this.channel = num;
        this.reasonException = str5;
        this.requestingUser = str6;
        this.ip = str7;
        this.offeringId = str8;
        this.customerCode = l2;
        this.modalityId = num2;
        this.requestedValue = num3;
        this.reservedValue = d2;
        this.requestedPrice = d3;
        this.fundId = str9;
        this.operationType = str10;
        this.value = d4;
        this.redemptionAccountType = num4;
        this.automaticInvestmentEnabled = bool;
        this.automaticInvestmentVersion = str11;
        this.redemptionValue = str12;
        this.isTotalRedemption = str13;
        this.accountSelected = str14;
        this.cpRiskAccepted = bool2;
        this.agreementType = str15;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRequestBodyVO(String str, AcquisitionTermType acquisitionTermType, String str2, Long l, Double d, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, Long l2, Integer num2, Integer num3, Double d2, Double d3, String str9, String str10, Double d4, Integer num4, Boolean bool, String str11, String str12, String str13, String str14, Boolean bool2, String str15, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AcquisitionTermType acquisitionTermType2;
        String str16;
        Integer num5;
        String str17;
        String str18;
        Long l3;
        Double d5;
        Integer num6;
        Integer num7;
        String str19;
        String str20;
        String str21;
        Double d6;
        Boolean bool3;
        Object obj = null;
        String str22 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            acquisitionTermType2 = null;
        } else {
            acquisitionTermType2 = acquisitionTermType;
        }
        if ((i & 4) != 0) {
            int i4 = 2 % 2;
            str16 = null;
        } else {
            str16 = str2;
        }
        Long l4 = (i & 8) != 0 ? null : l;
        Double d7 = (i & 16) != 0 ? null : d;
        String str23 = (i & 32) != 0 ? null : str3;
        String str24 = (i & 64) != 0 ? null : str4;
        if ((i & 128) != 0) {
            int i5 = IsEnabledMessage + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            num5 = null;
        } else {
            num5 = num;
        }
        if ((i & 256) != 0) {
            int i7 = FlutterError + 15;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str17 = null;
        } else {
            str17 = str5;
        }
        String str25 = (i & 512) != 0 ? null : str6;
        String str26 = (i & 1024) != 0 ? null : str7;
        if ((i & 2048) != 0) {
            int i8 = FlutterError + 1;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str18 = null;
        } else {
            str18 = str8;
        }
        if ((i & 4096) != 0) {
            int i9 = IsEnabledMessage + 61;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 63 / 0;
            }
            l3 = null;
        } else {
            l3 = l2;
        }
        Integer num8 = (i & 8192) != 0 ? null : num2;
        Integer num9 = (i & 16384) != 0 ? null : num3;
        if ((i & 32768) != 0) {
            int i11 = 2 % 2;
            d5 = null;
        } else {
            d5 = d2;
        }
        Double d8 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : d3;
        if ((i & 131072) != 0) {
            num6 = num9;
            int i12 = IsEnabledMessage + 15;
            num7 = num8;
            FlutterError = i12 % 128;
            if (i12 % 2 != 0) {
                throw null;
            }
            int i13 = 2 % 2;
            str19 = null;
            str20 = null;
        } else {
            num6 = num9;
            num7 = num8;
            str19 = null;
            str20 = str9;
        }
        String str27 = (i & 262144) != 0 ? str19 : str10;
        if ((i & 524288) != 0) {
            int i14 = FlutterError + 53;
            str21 = str20;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 != 0) {
                int i15 = 2 % 2;
            }
            d6 = null;
        } else {
            str21 = str20;
            d6 = d4;
        }
        Integer num10 = (1048576 & i) != 0 ? null : num4;
        if ((i & 2097152) != 0) {
            int i16 = 2 % 2;
            bool3 = null;
        } else {
            bool3 = bool;
        }
        this(str22, acquisitionTermType2, str16, l4, d7, str23, str24, num5, str17, str25, str26, str18, l3, num7, num6, d5, d8, str21, str27, d6, num10, bool3, (i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0 ? null : str11, (i & 8388608) != 0 ? null : str12, (i & 16777216) != 0 ? null : str13, (i & 33554432) != 0 ? null : str14, (i & 67108864) != 0 ? null : bool2, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? null : str15);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.offerCode;
        AcquisitionTermType acquisitionTermType = this.termType;
        String str2 = this.quantityOrdered;
        Long l = this.assetId;
        Double d = this.valueOrdered;
        String str3 = this.orderDate;
        String str4 = this.modality;
        Integer num = this.channel;
        String str5 = this.reasonException;
        String str6 = this.requestingUser;
        String str7 = this.ip;
        String str8 = this.offeringId;
        Long l2 = this.customerCode;
        Integer num2 = this.modalityId;
        Integer num3 = this.requestedValue;
        Double d2 = this.reservedValue;
        Double d3 = this.requestedPrice;
        String str9 = this.fundId;
        String str10 = this.operationType;
        Double d4 = this.value;
        Integer num4 = this.redemptionAccountType;
        Boolean bool = this.automaticInvestmentEnabled;
        String str11 = this.automaticInvestmentVersion;
        String str12 = this.redemptionValue;
        String str13 = this.isTotalRedemption;
        String str14 = this.accountSelected;
        Boolean bool2 = this.cpRiskAccepted;
        String str15 = this.agreementType;
        StringBuilder sb = new StringBuilder("AcquisitionRequestBodyVO(offerCode=");
        sb.append(str);
        sb.append(", termType=");
        sb.append(acquisitionTermType);
        sb.append(", quantityOrdered=");
        sb.append(str2);
        sb.append(", assetId=");
        sb.append(l);
        sb.append(", valueOrdered=");
        sb.append(d);
        sb.append(", orderDate=");
        sb.append(str3);
        sb.append(", modality=");
        sb.append(str4);
        sb.append(", channel=");
        sb.append(num);
        sb.append(", reasonException=");
        sb.append(str5);
        sb.append(", requestingUser=");
        sb.append(str6);
        sb.append(", ip=");
        sb.append(str7);
        sb.append(", offeringId=");
        sb.append(str8);
        sb.append(", customerCode=");
        sb.append(l2);
        sb.append(", modalityId=");
        sb.append(num2);
        sb.append(", requestedValue=");
        sb.append(num3);
        sb.append(", reservedValue=");
        sb.append(d2);
        sb.append(", requestedPrice=");
        sb.append(d3);
        sb.append(", fundId=");
        sb.append(str9);
        sb.append(", operationType=");
        sb.append(str10);
        sb.append(", value=");
        sb.append(d4);
        sb.append(", redemptionAccountType=");
        sb.append(num4);
        sb.append(", automaticInvestmentEnabled=");
        sb.append(bool);
        sb.append(", automaticInvestmentVersion=");
        sb.append(str11);
        sb.append(", redemptionValue=");
        sb.append(str12);
        sb.append(", isTotalRedemption=");
        sb.append(str13);
        sb.append(", accountSelected=");
        sb.append(str14);
        sb.append(", cpRiskAccepted=");
        sb.append(bool2);
        sb.append(", agreementType=");
        sb.append(str15);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRequestingUser(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.requestingUser = str;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
    }

    public final void setReasonException(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.reasonException = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setOrderDate(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.orderDate = str;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setOfferingId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.offeringId = str;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setModality(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.modality = str;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIp(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.ip = str;
        int i5 = i3 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setChannel(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.channel = num;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final String isTotalRedemption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.isTotalRedemption;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i;
        int iHashCode4;
        int i2;
        int iHashCode5;
        int i3;
        int i4;
        int i5;
        int iHashCode6;
        int i6;
        int iHashCode7;
        int i7;
        int iHashCode8;
        int i8;
        int iHashCode9;
        int i9 = 2 % 2;
        String str = this.offerCode;
        int iHashCode10 = str == null ? 0 : str.hashCode();
        AcquisitionTermType acquisitionTermType = this.termType;
        if (acquisitionTermType == null) {
            int i10 = FlutterError + 71;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            iHashCode = 0;
        } else {
            iHashCode = acquisitionTermType.hashCode();
        }
        String str2 = this.quantityOrdered;
        int iHashCode11 = str2 == null ? 0 : str2.hashCode();
        Long l = this.assetId;
        int iHashCode12 = l == null ? 0 : l.hashCode();
        Double d = this.valueOrdered;
        if (d == null) {
            int i12 = IsEnabledMessage + 95;
            FlutterError = i12 % 128;
            iHashCode2 = i12 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode2 = d.hashCode();
        }
        String str3 = this.orderDate;
        int iHashCode13 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.modality;
        int iHashCode14 = str4 == null ? 0 : str4.hashCode();
        Integer num = this.channel;
        if (num == null) {
            int i13 = IsEnabledMessage + 33;
            FlutterError = i13 % 128;
            int i14 = i13 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = num.hashCode();
        }
        String str5 = this.reasonException;
        int iHashCode15 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.requestingUser;
        int iHashCode16 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.ip;
        int iHashCode17 = str7 == null ? 0 : str7.hashCode();
        String str8 = this.offeringId;
        int iHashCode18 = str8 == null ? 0 : str8.hashCode();
        Long l2 = this.customerCode;
        int iHashCode19 = l2 == null ? 0 : l2.hashCode();
        Integer num2 = this.modalityId;
        int iHashCode20 = num2 == null ? 0 : num2.hashCode();
        Integer num3 = this.requestedValue;
        int iHashCode21 = num3 == null ? 0 : num3.hashCode();
        Double d2 = this.reservedValue;
        int iHashCode22 = d2 == null ? 0 : d2.hashCode();
        Double d3 = this.requestedPrice;
        if (d3 == null) {
            int i15 = FlutterError + 93;
            i = iHashCode20;
            IsEnabledMessage = i15 % 128;
            int i16 = i15 % 2;
            iHashCode4 = 0;
        } else {
            i = iHashCode20;
            iHashCode4 = d3.hashCode();
        }
        String str9 = this.fundId;
        if (str9 == null) {
            int i17 = FlutterError + 117;
            i2 = iHashCode4;
            IsEnabledMessage = i17 % 128;
            iHashCode5 = i17 % 2 == 0 ? 1 : 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = str9.hashCode();
        }
        String str10 = this.operationType;
        if (str10 == null) {
            i3 = iHashCode5;
            i4 = 0;
        } else {
            int iHashCode23 = str10.hashCode();
            int i18 = FlutterError + 11;
            i3 = iHashCode5;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
            i4 = iHashCode23;
        }
        Double d4 = this.value;
        int iHashCode24 = d4 == null ? 0 : d4.hashCode();
        Integer num4 = this.redemptionAccountType;
        int iHashCode25 = num4 == null ? 0 : num4.hashCode();
        Boolean bool = this.automaticInvestmentEnabled;
        int iHashCode26 = bool == null ? 0 : bool.hashCode();
        String str11 = this.automaticInvestmentVersion;
        if (str11 == null) {
            int i20 = IsEnabledMessage + 79;
            i5 = i4;
            FlutterError = i20 % 128;
            int i21 = i20 % 2;
            iHashCode6 = 0;
        } else {
            i5 = i4;
            iHashCode6 = str11.hashCode();
        }
        String str12 = this.redemptionValue;
        if (str12 == null) {
            int i22 = IsEnabledMessage + 69;
            i6 = iHashCode6;
            FlutterError = i22 % 128;
            iHashCode7 = i22 % 2 != 0 ? 1 : 0;
        } else {
            i6 = iHashCode6;
            iHashCode7 = str12.hashCode();
        }
        String str13 = this.isTotalRedemption;
        if (str13 == null) {
            int i23 = IsEnabledMessage + 71;
            i7 = iHashCode7;
            FlutterError = i23 % 128;
            int i24 = i23 % 2;
            iHashCode8 = 0;
        } else {
            i7 = iHashCode7;
            iHashCode8 = str13.hashCode();
        }
        String str14 = this.accountSelected;
        if (str14 == null) {
            int i25 = IsEnabledMessage + 111;
            i8 = iHashCode8;
            FlutterError = i25 % 128;
            int i26 = i25 % 2;
            iHashCode9 = 0;
        } else {
            i8 = iHashCode8;
            iHashCode9 = str14.hashCode();
        }
        Boolean bool2 = this.cpRiskAccepted;
        int iHashCode27 = bool2 == null ? 0 : bool2.hashCode();
        String str15 = this.agreementType;
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode10 * 31) + iHashCode) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode2) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode3) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode18) * 31) + iHashCode19) * 31) + i) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + i2) * 31) + i3) * 31) + i5) * 31) + iHashCode24) * 31) + iHashCode25) * 31) + iHashCode26) * 31) + i6) * 31) + i7) * 31) + i8) * 31) + iHashCode9) * 31) + iHashCode27) * 31) + (str15 != null ? str15.hashCode() : 0);
    }

    public final Double getValueOrdered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.valueOrdered;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Double getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.value;
        if (i3 == 0) {
            int i4 = 75 / 0;
        }
        return d;
    }

    public final AcquisitionTermType getTermType() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AcquisitionTermType acquisitionTermType = this.termType;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return acquisitionTermType;
        }
        throw null;
    }

    public final Double getReservedValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.reservedValue;
        if (i3 == 0) {
            int i4 = 49 / 0;
        }
        return d;
    }

    public final String getRequestingUser() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.requestingUser;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final Integer getRequestedValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.requestedValue;
        int i5 = i2 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getRequestedPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.requestedPrice;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getRedemptionValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.redemptionValue;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getRedemptionAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.redemptionAccountType;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 8 / 0;
        }
        return num;
    }

    public final String getReasonException() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.reasonException;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return str;
    }

    public final String getQuantityOrdered() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.quantityOrdered;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getOrderDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.orderDate;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOperationType() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.operationType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOfferingId() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.offeringId;
        }
        throw null;
    }

    public final String getOfferCode() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.offerCode;
            int i4 = 6 / 0;
        } else {
            str = this.offerCode;
        }
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getModalityId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.modalityId;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getModality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.modality;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIp() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ip;
        if (i3 == 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final String getFundId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.fundId;
        int i4 = i2 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Long getCustomerCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.customerCode;
        }
        throw null;
    }

    public final Boolean getCpRiskAccepted() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.cpRiskAccepted;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final Integer getChannel() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.channel;
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String getAutomaticInvestmentVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.automaticInvestmentVersion;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getAutomaticInvestmentEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.automaticInvestmentEnabled;
        int i5 = i3 + 109;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 73 / 0;
        }
        return bool;
    }

    public final Long getAssetId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Long l = this.assetId;
        int i5 = i3 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String getAgreementType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.agreementType;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAccountSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.accountSelected;
        int i5 = i3 + 57;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 55;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof AcquisitionRequestBodyVO)) {
            int i3 = FlutterError + 39;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = (AcquisitionRequestBodyVO) other;
        if (!Intrinsics.areEqual(this.offerCode, acquisitionRequestBodyVO.offerCode)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.termType, acquisitionRequestBodyVO.termType)) {
            int i5 = FlutterError + 3;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.quantityOrdered, acquisitionRequestBodyVO.quantityOrdered)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.assetId, acquisitionRequestBodyVO.assetId)) {
            int i7 = IsEnabledMessage + 35;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.valueOrdered, (Object) acquisitionRequestBodyVO.valueOrdered) || !Intrinsics.areEqual(this.orderDate, acquisitionRequestBodyVO.orderDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.modality, acquisitionRequestBodyVO.modality)) {
            int i9 = IsEnabledMessage + 59;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.channel, acquisitionRequestBodyVO.channel) || !Intrinsics.areEqual(this.reasonException, acquisitionRequestBodyVO.reasonException) || !Intrinsics.areEqual(this.requestingUser, acquisitionRequestBodyVO.requestingUser) || !Intrinsics.areEqual(this.ip, acquisitionRequestBodyVO.ip) || !Intrinsics.areEqual(this.offeringId, acquisitionRequestBodyVO.offeringId) || !Intrinsics.areEqual(this.customerCode, acquisitionRequestBodyVO.customerCode) || !Intrinsics.areEqual(this.modalityId, acquisitionRequestBodyVO.modalityId) || !Intrinsics.areEqual(this.requestedValue, acquisitionRequestBodyVO.requestedValue)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.reservedValue, (Object) acquisitionRequestBodyVO.reservedValue)) {
            int i11 = IsEnabledMessage + 37;
            FlutterError = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.requestedPrice, (Object) acquisitionRequestBodyVO.requestedPrice) || !Intrinsics.areEqual(this.fundId, acquisitionRequestBodyVO.fundId) || !Intrinsics.areEqual(this.operationType, acquisitionRequestBodyVO.operationType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.value, (Object) acquisitionRequestBodyVO.value)) {
            int i13 = IsEnabledMessage + 25;
            FlutterError = i13 % 128;
            return i13 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.redemptionAccountType, acquisitionRequestBodyVO.redemptionAccountType)) {
            return false;
        }
        if (Intrinsics.areEqual(this.automaticInvestmentEnabled, acquisitionRequestBodyVO.automaticInvestmentEnabled)) {
            if (!Intrinsics.areEqual(this.automaticInvestmentVersion, acquisitionRequestBodyVO.automaticInvestmentVersion)) {
                return false;
            }
            if (Intrinsics.areEqual(this.redemptionValue, acquisitionRequestBodyVO.redemptionValue)) {
                return Intrinsics.areEqual(this.isTotalRedemption, acquisitionRequestBodyVO.isTotalRedemption) && Intrinsics.areEqual(this.accountSelected, acquisitionRequestBodyVO.accountSelected) && Intrinsics.areEqual(this.cpRiskAccepted, acquisitionRequestBodyVO.cpRiskAccepted) && Intrinsics.areEqual(this.agreementType, acquisitionRequestBodyVO.agreementType);
            }
            int i14 = IsEnabledMessage + 93;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        int i16 = IsEnabledMessage;
        int i17 = i16 + 79;
        FlutterError = i17 % 128;
        int i18 = i17 % 2;
        int i19 = i16 + 33;
        FlutterError = i19 % 128;
        if (i19 % 2 != 0) {
            int i20 = 63 / 0;
        }
        return false;
    }

    public final AcquisitionRequestBodyVO copy(String offerCode, AcquisitionTermType termType, String quantityOrdered, Long assetId, Double valueOrdered, String orderDate, String modality, Integer channel, String reasonException, String requestingUser, String ip, String offeringId, Long customerCode, Integer modalityId, Integer requestedValue, Double reservedValue, Double requestedPrice, String fundId, String operationType, Double value, Integer redemptionAccountType, Boolean automaticInvestmentEnabled, String automaticInvestmentVersion, String redemptionValue, String isTotalRedemption, String accountSelected, Boolean cpRiskAccepted, String agreementType) {
        int i = 2 % 2;
        AcquisitionRequestBodyVO acquisitionRequestBodyVO = new AcquisitionRequestBodyVO(offerCode, termType, quantityOrdered, assetId, valueOrdered, orderDate, modality, channel, reasonException, requestingUser, ip, offeringId, customerCode, modalityId, requestedValue, reservedValue, requestedPrice, fundId, operationType, value, redemptionAccountType, automaticInvestmentEnabled, automaticInvestmentVersion, redemptionValue, isTotalRedemption, accountSelected, cpRiskAccepted, agreementType);
        int i2 = FlutterError + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRequestBodyVO;
    }

    public final String component9() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.reasonException;
            int i4 = 93 / 0;
        } else {
            str = this.reasonException;
        }
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.channel;
        int i4 = i3 + 59;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.modality;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderDate;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.valueOrdered;
        int i5 = i3 + 37;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final Long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Long l = this.assetId;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quantityOrdered;
        int i5 = i2 + 53;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final String component28() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agreementType;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return str;
    }

    public final Boolean component27() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.cpRiskAccepted;
        int i5 = i3 + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component26() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountSelected;
        }
        throw null;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.isTotalRedemption;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component24() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.redemptionValue;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component23() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.automaticInvestmentVersion;
        int i5 = i2 + 57;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component22() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.automaticInvestmentEnabled;
        int i4 = i2 + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final Integer component21() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.redemptionAccountType;
        int i5 = i2 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component20() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.value;
        if (i3 == 0) {
            int i4 = 97 / 0;
        }
        return d;
    }

    public final AcquisitionTermType component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionTermType acquisitionTermType = this.termType;
        int i4 = i2 + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionTermType;
    }

    public final String component19() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.operationType;
        int i4 = i2 + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.fundId;
        int i5 = i3 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component17() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requestedPrice;
        }
        throw null;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Double d = this.reservedValue;
        int i5 = i2 + 31;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Integer component15() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.requestedValue;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.modalityId;
        int i5 = i3 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final Long component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Long l = this.customerCode;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.offeringId;
        int i4 = i2 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.ip;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.requestingUser;
        int i4 = i2 + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.offerCode;
        if (i3 != 0) {
            int i4 = 29 / 0;
        }
        return str;
    }

    public static /* synthetic */ AcquisitionRequestBodyVO copy$default(AcquisitionRequestBodyVO acquisitionRequestBodyVO, String str, AcquisitionTermType acquisitionTermType, String str2, Long l, Double d, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, Long l2, Integer num2, Integer num3, Double d2, Double d3, String str9, String str10, Double d4, Integer num4, Boolean bool, String str11, String str12, String str13, String str14, Boolean bool2, String str15, int i, Object obj) {
        String str16;
        String str17;
        Long l3;
        Integer num5;
        Integer num6;
        Integer num7;
        Double d5;
        String str18;
        String str19;
        String str20;
        String str21;
        Double d6;
        Double d7;
        Integer num8;
        Boolean bool3;
        Boolean bool4;
        String str22;
        Boolean bool5;
        int i2 = 2 % 2;
        String str23 = (i & 1) != 0 ? acquisitionRequestBodyVO.offerCode : str;
        AcquisitionTermType acquisitionTermType2 = (i & 2) != 0 ? acquisitionRequestBodyVO.termType : acquisitionTermType;
        String str24 = (i & 4) != 0 ? acquisitionRequestBodyVO.quantityOrdered : str2;
        Long l4 = (i & 8) != 0 ? acquisitionRequestBodyVO.assetId : l;
        Double d8 = (i & 16) != 0 ? acquisitionRequestBodyVO.valueOrdered : d;
        String str25 = (i & 32) != 0 ? acquisitionRequestBodyVO.orderDate : str3;
        String str26 = (i & 64) != 0 ? acquisitionRequestBodyVO.modality : str4;
        Integer num9 = (i & 128) != 0 ? acquisitionRequestBodyVO.channel : num;
        String str27 = (i & 256) != 0 ? acquisitionRequestBodyVO.reasonException : str5;
        String str28 = (i & 512) != 0 ? acquisitionRequestBodyVO.requestingUser : str6;
        String str29 = (i & 1024) != 0 ? acquisitionRequestBodyVO.ip : str7;
        if ((i & 2048) != 0) {
            int i3 = IsEnabledMessage + 51;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str16 = acquisitionRequestBodyVO.offeringId;
        } else {
            str16 = str8;
        }
        Object obj2 = null;
        if ((i & 4096) != 0) {
            int i5 = IsEnabledMessage + 39;
            str17 = str16;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                Long l5 = acquisitionRequestBodyVO.customerCode;
                throw null;
            }
            l3 = acquisitionRequestBodyVO.customerCode;
        } else {
            str17 = str16;
            l3 = l2;
        }
        Integer num10 = (i & 8192) != 0 ? acquisitionRequestBodyVO.modalityId : num2;
        if ((i & 16384) != 0) {
            int i6 = FlutterError + 37;
            num5 = num10;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                Integer num11 = acquisitionRequestBodyVO.requestedValue;
                obj2.hashCode();
                throw null;
            }
            num6 = acquisitionRequestBodyVO.requestedValue;
        } else {
            num5 = num10;
            num6 = num3;
        }
        Double d9 = (32768 & i) != 0 ? acquisitionRequestBodyVO.reservedValue : d2;
        Double d10 = (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? acquisitionRequestBodyVO.requestedPrice : d3;
        if ((i & 131072) != 0) {
            d5 = d10;
            int i7 = FlutterError + 63;
            num7 = num6;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str18 = acquisitionRequestBodyVO.fundId;
        } else {
            num7 = num6;
            d5 = d10;
            str18 = str9;
        }
        if ((262144 & i) != 0) {
            int i9 = IsEnabledMessage + 57;
            str19 = str18;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            str20 = acquisitionRequestBodyVO.operationType;
            if (i10 != 0) {
                int i11 = 39 / 0;
            }
        } else {
            str19 = str18;
            str20 = str10;
        }
        if ((524288 & i) != 0) {
            int i12 = FlutterError + 45;
            str21 = str20;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            d6 = acquisitionRequestBodyVO.value;
        } else {
            str21 = str20;
            d6 = d4;
        }
        Integer num12 = (1048576 & i) != 0 ? acquisitionRequestBodyVO.redemptionAccountType : num4;
        if ((i & 2097152) != 0) {
            num8 = num12;
            int i14 = FlutterError + 57;
            d7 = d6;
            IsEnabledMessage = i14 % 128;
            if (i14 % 2 == 0) {
                Boolean bool6 = acquisitionRequestBodyVO.automaticInvestmentEnabled;
                obj2.hashCode();
                throw null;
            }
            bool3 = acquisitionRequestBodyVO.automaticInvestmentEnabled;
        } else {
            d7 = d6;
            num8 = num12;
            bool3 = bool;
        }
        String str30 = (4194304 & i) != 0 ? acquisitionRequestBodyVO.automaticInvestmentVersion : str11;
        String str31 = (i & 8388608) != 0 ? acquisitionRequestBodyVO.redemptionValue : str12;
        String str32 = (i & 16777216) != 0 ? acquisitionRequestBodyVO.isTotalRedemption : str13;
        String str33 = (i & 33554432) != 0 ? acquisitionRequestBodyVO.accountSelected : str14;
        if ((i & 67108864) != 0) {
            str22 = str33;
            int i15 = IsEnabledMessage + 35;
            bool4 = bool3;
            FlutterError = i15 % 128;
            int i16 = i15 % 2;
            bool5 = acquisitionRequestBodyVO.cpRiskAccepted;
            if (i16 != 0) {
                int i17 = 77 / 0;
            }
        } else {
            bool4 = bool3;
            str22 = str33;
            bool5 = bool2;
        }
        AcquisitionRequestBodyVO acquisitionRequestBodyVOCopy = acquisitionRequestBodyVO.copy(str23, acquisitionTermType2, str24, l4, d8, str25, str26, num9, str27, str28, str29, str17, l3, num5, num7, d9, d5, str19, str21, d7, num8, bool4, str30, str31, str32, str22, bool5, (i & C.BUFFER_FLAG_FIRST_SAMPLE) != 0 ? acquisitionRequestBodyVO.agreementType : str15);
        int i18 = FlutterError + 119;
        IsEnabledMessage = i18 % 128;
        int i19 = i18 % 2;
        return acquisitionRequestBodyVOCopy;
    }

    public AcquisitionRequestBodyVO() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 268435455, null);
    }
}
