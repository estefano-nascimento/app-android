package br.com.xpinc.acquisition.base.model;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsflyer.AppsFlyerProperties;
import com.squareup.moshi.JsonClass;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\bM\b\u0087\b\u0018\u00002\u00020\u0001B³\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010#J\u0012\u0010+\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b+\u0010#J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010#J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010%J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010#J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010#J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u0012\u00101\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b2\u0010%J\u0012\u00103\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b3\u0010%J\u0012\u00104\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b4\u0010)J\u0012\u00105\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b5\u0010)J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010#J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010#J\u0012\u00108\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b8\u0010)J\u0012\u00109\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b9\u0010%J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010#J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010#J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010#J\u0012\u0010=\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010#J¼\u0002\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b@\u0010AJ\u001a\u0010C\u001a\u00020\u001d2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bC\u0010DJ\u0010\u0010E\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010G\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bG\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010H\u001a\u0004\bI\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010J\u001a\u0004\bK\u0010%R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010L\u001a\u0004\bM\u0010'R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010N\u001a\u0004\bO\u0010)R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010H\u001a\u0004\bP\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010H\u001a\u0004\bQ\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010H\u001a\u0004\bR\u0010#R$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010J\u001a\u0004\bS\u0010%\"\u0004\bT\u0010UR$\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010H\u001a\u0004\bV\u0010#\"\u0004\bW\u0010XR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010H\u001a\u0004\bY\u0010#\"\u0004\bZ\u0010XR$\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010H\u001a\u0004\b[\u0010#\"\u0004\b\\\u0010XR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010L\u001a\u0004\b]\u0010'R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010J\u001a\u0004\b^\u0010%R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010J\u001a\u0004\b_\u0010%R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010N\u001a\u0004\b`\u0010)R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010N\u001a\u0004\ba\u0010)R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010H\u001a\u0004\bb\u0010#R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bc\u0010#R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010N\u001a\u0004\bd\u0010)R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010J\u001a\u0004\be\u0010%R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010H\u001a\u0004\bf\u0010#R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010H\u001a\u0004\b\u001b\u0010#R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010H\u001a\u0004\bg\u0010#R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010h\u001a\u0004\bi\u0010>R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010H\u001a\u0004\bj\u0010#"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "", "", "offerCode", "", "termType", "", "assetId", "", "valueOrdered", "quantityOrdered", "orderDate", "modality", AppsFlyerProperties.CHANNEL, "reasonException", "requestingUser", "offeringId", "customerCode", "modalityId", "requestedValue", "reservedValue", "requestedPrice", "operationType", "fundId", "value", "redemptionAccountType", "redemptionValue", "isTotalRedemption", "accountSelected", "", "cpRiskAccepted", "agreementType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/lang/Long;", "component4", "()Ljava/lang/Double;", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "()Ljava/lang/Boolean;", "component25", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOfferCode", "Ljava/lang/Integer;", "getTermType", "Ljava/lang/Long;", "getAssetId", "Ljava/lang/Double;", "getValueOrdered", "getQuantityOrdered", "getOrderDate", "getModality", "getChannel", "setChannel", "(Ljava/lang/Integer;)V", "getReasonException", "setReasonException", "(Ljava/lang/String;)V", "getRequestingUser", "setRequestingUser", "getOfferingId", "setOfferingId", "getCustomerCode", "getModalityId", "getRequestedValue", "getReservedValue", "getRequestedPrice", "getOperationType", "getFundId", "getValue", "getRedemptionAccountType", "getRedemptionValue", "getAccountSelected", "Ljava/lang/Boolean;", "getCpRiskAccepted", "getAgreementType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderBodyResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String accountSelected;
    private final String agreementType;
    private final Long assetId;
    private Integer channel;
    private final Boolean cpRiskAccepted;
    private final Long customerCode;
    private final String fundId;
    private final String isTotalRedemption;
    private final String modality;
    private final Integer modalityId;
    private final String offerCode;
    private String offeringId;
    private final String operationType;
    private final String orderDate;
    private final String quantityOrdered;
    private String reasonException;
    private final Integer redemptionAccountType;
    private final String redemptionValue;
    private final Double requestedPrice;
    private final Integer requestedValue;
    private String requestingUser;
    private final Double reservedValue;
    private final Integer termType;
    private final Double value;
    private final Double valueOrdered;

    public AcquisitionOrderBodyResponse(String str, Integer num, Long l, Double d, String str2, String str3, String str4, Integer num2, String str5, String str6, String str7, Long l2, Integer num3, Integer num4, Double d2, Double d3, String str8, String str9, Double d4, Integer num5, String str10, String str11, String str12, Boolean bool, String str13) {
        this.offerCode = str;
        this.termType = num;
        this.assetId = l;
        this.valueOrdered = d;
        this.quantityOrdered = str2;
        this.orderDate = str3;
        this.modality = str4;
        this.channel = num2;
        this.reasonException = str5;
        this.requestingUser = str6;
        this.offeringId = str7;
        this.customerCode = l2;
        this.modalityId = num3;
        this.requestedValue = num4;
        this.reservedValue = d2;
        this.requestedPrice = d3;
        this.operationType = str8;
        this.fundId = str9;
        this.value = d4;
        this.redemptionAccountType = num5;
        this.redemptionValue = str10;
        this.isTotalRedemption = str11;
        this.accountSelected = str12;
        this.cpRiskAccepted = bool;
        this.agreementType = str13;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AcquisitionOrderBodyResponse(String str, Integer num, Long l, Double d, String str2, String str3, String str4, Integer num2, String str5, String str6, String str7, Long l2, Integer num3, Integer num4, Double d2, Double d3, String str8, String str9, Double d4, Integer num5, String str10, String str11, String str12, Boolean bool, String str13, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num6;
        Long l3;
        String str14;
        Integer num7;
        String str15;
        Integer num8;
        Double d5;
        int i2;
        Double d6;
        String str16;
        String str17;
        Double d7;
        Integer num9;
        Double d8;
        int i3;
        Object obj;
        Object obj2;
        String str18;
        Object obj3 = null;
        String str19 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i4 = 2 % 2;
            num6 = null;
        } else {
            num6 = num;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            l3 = null;
        } else {
            l3 = l;
        }
        Double d9 = (i & 8) != 0 ? null : d;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessage + 75;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str14 = null;
        } else {
            str14 = str2;
        }
        String str20 = (i & 32) != 0 ? null : str3;
        String str21 = (i & 64) != 0 ? null : str4;
        if ((i & 128) != 0) {
            int i9 = IsEnabledMessage + 61;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                obj3.hashCode();
                throw null;
            }
            num7 = null;
        } else {
            num7 = num2;
        }
        String str22 = (i & 256) != 0 ? null : str5;
        String str23 = (i & 512) != 0 ? null : str6;
        if ((i & 1024) != 0) {
            int i10 = ColorUtils + 79;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str15 = null;
        } else {
            str15 = str7;
        }
        Long l4 = (i & 2048) != 0 ? null : l2;
        Integer num10 = (i & 4096) != 0 ? null : num3;
        Integer num11 = (i & 8192) != 0 ? null : num4;
        Double d10 = (i & 16384) != 0 ? null : d2;
        if ((i & 32768) != 0) {
            d5 = d10;
            int i12 = IsEnabledMessage + 51;
            num8 = num11;
            ColorUtils = i12 % 128;
            i2 = 2;
            int i13 = i12 % 2;
            d6 = null;
        } else {
            num8 = num11;
            d5 = d10;
            i2 = 2;
            d6 = d3;
        }
        if ((i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            int i14 = i2 % i2;
            str16 = null;
        } else {
            str16 = str8;
        }
        String str24 = (i & 131072) != 0 ? null : str9;
        if ((i & 262144) != 0) {
            str17 = str16;
            int i15 = ColorUtils + 9;
            d7 = d6;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                throw null;
            }
            num9 = null;
            d8 = null;
        } else {
            str17 = str16;
            d7 = d6;
            num9 = null;
            d8 = d4;
        }
        Integer num12 = (i & 524288) != 0 ? num9 : num5;
        Object obj4 = (i & 1048576) != 0 ? num9 : str10;
        if ((i & 2097152) != 0) {
            i3 = 2;
            int i16 = 2 % 2;
            obj = num9;
        } else {
            i3 = 2;
            obj = str11;
        }
        if ((i & ErrorCode.YT_SDK_VERIFY_ERROR) != 0) {
            int i17 = i3 % i3;
            obj2 = num9;
        } else {
            obj2 = str12;
        }
        Object obj5 = (i & 8388608) != 0 ? num9 : bool;
        if ((i & 16777216) != 0) {
            int i18 = ColorUtils + 105;
            IsEnabledMessage = i18 % 128;
            if (i18 % 2 != 0) {
                int i19 = 1 / 0;
            }
            int i20 = 2 % 2;
            str18 = null;
        } else {
            str18 = str13;
        }
        this(str19, num6, l3, d9, str14, str20, str21, num7, str22, str23, str15, l4, num10, num8, d5, d7, str17, str24, d8, num12, obj4, obj, obj2, obj5, str18);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.offerCode;
        Integer num = this.termType;
        Long l = this.assetId;
        Double d = this.valueOrdered;
        String str2 = this.quantityOrdered;
        String str3 = this.orderDate;
        String str4 = this.modality;
        Integer num2 = this.channel;
        String str5 = this.reasonException;
        String str6 = this.requestingUser;
        String str7 = this.offeringId;
        Long l2 = this.customerCode;
        Integer num3 = this.modalityId;
        Integer num4 = this.requestedValue;
        Double d2 = this.reservedValue;
        Double d3 = this.requestedPrice;
        String str8 = this.operationType;
        String str9 = this.fundId;
        Double d4 = this.value;
        Integer num5 = this.redemptionAccountType;
        String str10 = this.redemptionValue;
        String str11 = this.isTotalRedemption;
        String str12 = this.accountSelected;
        Boolean bool = this.cpRiskAccepted;
        String str13 = this.agreementType;
        StringBuilder sb = new StringBuilder("AcquisitionOrderBodyResponse(offerCode=");
        sb.append(str);
        sb.append(", termType=");
        sb.append(num);
        sb.append(", assetId=");
        sb.append(l);
        sb.append(", valueOrdered=");
        sb.append(d);
        sb.append(", quantityOrdered=");
        sb.append(str2);
        sb.append(", orderDate=");
        sb.append(str3);
        sb.append(", modality=");
        sb.append(str4);
        sb.append(", channel=");
        sb.append(num2);
        sb.append(", reasonException=");
        sb.append(str5);
        sb.append(", requestingUser=");
        sb.append(str6);
        sb.append(", offeringId=");
        sb.append(str7);
        sb.append(", customerCode=");
        sb.append(l2);
        sb.append(", modalityId=");
        sb.append(num3);
        sb.append(", requestedValue=");
        sb.append(num4);
        sb.append(", reservedValue=");
        sb.append(d2);
        sb.append(", requestedPrice=");
        sb.append(d3);
        sb.append(", operationType=");
        sb.append(str8);
        sb.append(", fundId=");
        sb.append(str9);
        sb.append(", value=");
        sb.append(d4);
        sb.append(", redemptionAccountType=");
        sb.append(num5);
        sb.append(", redemptionValue=");
        sb.append(str10);
        sb.append(", isTotalRedemption=");
        sb.append(str11);
        sb.append(", accountSelected=");
        sb.append(str12);
        sb.append(", cpRiskAccepted=");
        sb.append(bool);
        sb.append(", agreementType=");
        sb.append(str13);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setRequestingUser(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.requestingUser = str;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setReasonException(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.reasonException = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setOfferingId(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.offeringId = str;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setChannel(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.channel = num;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String isTotalRedemption() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.isTotalRedemption;
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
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
        int iHashCode6;
        int i4;
        int iHashCode7;
        int i5;
        int iHashCode8;
        int i6 = 2 % 2;
        String str = this.offerCode;
        if (str == null) {
            int i7 = ColorUtils + 19;
            IsEnabledMessage = i7 % 128;
            iHashCode = i7 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        Integer num = this.termType;
        int iHashCode9 = num == null ? 0 : num.hashCode();
        Long l = this.assetId;
        int iHashCode10 = l == null ? 0 : l.hashCode();
        Double d = this.valueOrdered;
        int iHashCode11 = d == null ? 0 : d.hashCode();
        String str2 = this.quantityOrdered;
        int iHashCode12 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.orderDate;
        if (str3 == null) {
            int i8 = ColorUtils + 51;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.modality;
        int iHashCode13 = str4 == null ? 0 : str4.hashCode();
        Integer num2 = this.channel;
        int iHashCode14 = num2 == null ? 0 : num2.hashCode();
        String str5 = this.reasonException;
        int iHashCode15 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.requestingUser;
        int iHashCode16 = str6 == null ? 0 : str6.hashCode();
        String str7 = this.offeringId;
        int iHashCode17 = str7 == null ? 0 : str7.hashCode();
        Long l2 = this.customerCode;
        if (l2 == null) {
            int i10 = ColorUtils + 67;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = l2.hashCode();
        }
        Integer num3 = this.modalityId;
        int iHashCode18 = num3 == null ? 0 : num3.hashCode();
        Integer num4 = this.requestedValue;
        if (num4 == null) {
            int i12 = ColorUtils + 121;
            i = iHashCode18;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            iHashCode4 = 0;
        } else {
            i = iHashCode18;
            iHashCode4 = num4.hashCode();
        }
        Double d2 = this.reservedValue;
        if (d2 == null) {
            int i14 = IsEnabledMessage + 69;
            i2 = iHashCode4;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
            iHashCode5 = 0;
        } else {
            i2 = iHashCode4;
            iHashCode5 = d2.hashCode();
        }
        Double d3 = this.requestedPrice;
        if (d3 == null) {
            int i16 = IsEnabledMessage + 3;
            i3 = iHashCode5;
            ColorUtils = i16 % 128;
            int i17 = i16 % 2;
            iHashCode6 = 0;
        } else {
            i3 = iHashCode5;
            iHashCode6 = d3.hashCode();
        }
        String str8 = this.operationType;
        int iHashCode19 = str8 == null ? 0 : str8.hashCode();
        String str9 = this.fundId;
        if (str9 == null) {
            int i18 = ColorUtils + 65;
            i4 = iHashCode19;
            IsEnabledMessage = i18 % 128;
            iHashCode7 = i18 % 2 != 0 ? 1 : 0;
        } else {
            i4 = iHashCode19;
            iHashCode7 = str9.hashCode();
        }
        Double d4 = this.value;
        int iHashCode20 = d4 == null ? 0 : d4.hashCode();
        Integer num5 = this.redemptionAccountType;
        int iHashCode21 = num5 == null ? 0 : num5.hashCode();
        String str10 = this.redemptionValue;
        int iHashCode22 = str10 == null ? 0 : str10.hashCode();
        String str11 = this.isTotalRedemption;
        int iHashCode23 = str11 == null ? 0 : str11.hashCode();
        String str12 = this.accountSelected;
        if (str12 == null) {
            int i19 = ColorUtils + 89;
            i5 = iHashCode20;
            IsEnabledMessage = i19 % 128;
            int i20 = i19 % 2;
            iHashCode8 = 0;
        } else {
            i5 = iHashCode20;
            iHashCode8 = str12.hashCode();
        }
        Boolean bool = this.cpRiskAccepted;
        int iHashCode24 = bool == null ? 0 : bool.hashCode();
        String str13 = this.agreementType;
        return (((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode2) * 31) + iHashCode13) * 31) + iHashCode14) * 31) + iHashCode15) * 31) + iHashCode16) * 31) + iHashCode17) * 31) + iHashCode3) * 31) + i) * 31) + i2) * 31) + i3) * 31) + iHashCode6) * 31) + i4) * 31) + iHashCode7) * 31) + i5) * 31) + iHashCode21) * 31) + iHashCode22) * 31) + iHashCode23) * 31) + iHashCode8) * 31) + iHashCode24) * 31) + (str13 != null ? str13.hashCode() : 0);
    }

    public final Double getValueOrdered() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.valueOrdered;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return d;
    }

    public final Double getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.value;
        int i4 = i2 + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Integer getTermType() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            num = this.termType;
            int i4 = 81 / 0;
        } else {
            num = this.termType;
        }
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double getReservedValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reservedValue;
        }
        throw null;
    }

    public final String getRequestingUser() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.requestingUser;
        int i4 = i3 + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer getRequestedValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.requestedValue;
        int i4 = i2 + 123;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final Double getRequestedPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Double d = this.requestedPrice;
        int i5 = i3 + 83;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return d;
    }

    public final String getRedemptionValue() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.redemptionValue;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 51 / 0;
        }
        return str;
    }

    public final Integer getRedemptionAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.redemptionAccountType;
        }
        throw null;
    }

    public final String getReasonException() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.reasonException;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuantityOrdered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.quantityOrdered;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrderDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.orderDate;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOperationType() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.operationType;
            int i4 = 36 / 0;
        } else {
            str = this.operationType;
        }
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOfferingId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.offeringId;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOfferCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.offerCode;
        int i5 = i3 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Integer getModalityId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.modalityId;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        throw null;
    }

    public final String getModality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.modality;
        }
        throw null;
    }

    public final String getFundId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fundId;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Long getCustomerCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Long l = this.customerCode;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final Boolean getCpRiskAccepted() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        Boolean bool = this.cpRiskAccepted;
        int i4 = i3 + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final Integer getChannel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.channel;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Long getAssetId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Long l = this.assetId;
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return l;
    }

    public final String getAgreementType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.agreementType;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return str;
    }

    public final String getAccountSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.accountSelected;
        int i4 = i3 + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionOrderBodyResponse)) {
            int i2 = IsEnabledMessage + 125;
            ColorUtils = i2 % 128;
            return i2 % 2 == 0;
        }
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse = (AcquisitionOrderBodyResponse) other;
        if (!Intrinsics.areEqual(this.offerCode, acquisitionOrderBodyResponse.offerCode) || !Intrinsics.areEqual(this.termType, acquisitionOrderBodyResponse.termType) || !Intrinsics.areEqual(this.assetId, acquisitionOrderBodyResponse.assetId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object) this.valueOrdered, (Object) acquisitionOrderBodyResponse.valueOrdered)) {
            int i3 = ColorUtils + 25;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.quantityOrdered, acquisitionOrderBodyResponse.quantityOrdered) || !Intrinsics.areEqual(this.orderDate, acquisitionOrderBodyResponse.orderDate)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.modality, acquisitionOrderBodyResponse.modality)) {
            int i5 = IsEnabledMessage + 85;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.channel, acquisitionOrderBodyResponse.channel)) {
            int i7 = ColorUtils + 47;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.reasonException, acquisitionOrderBodyResponse.reasonException)) {
            int i9 = ColorUtils + 63;
            IsEnabledMessage = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.requestingUser, acquisitionOrderBodyResponse.requestingUser) || !Intrinsics.areEqual(this.offeringId, acquisitionOrderBodyResponse.offeringId) || !Intrinsics.areEqual(this.customerCode, acquisitionOrderBodyResponse.customerCode) || !Intrinsics.areEqual(this.modalityId, acquisitionOrderBodyResponse.modalityId) || !Intrinsics.areEqual(this.requestedValue, acquisitionOrderBodyResponse.requestedValue) || !Intrinsics.areEqual((Object) this.reservedValue, (Object) acquisitionOrderBodyResponse.reservedValue) || !Intrinsics.areEqual((Object) this.requestedPrice, (Object) acquisitionOrderBodyResponse.requestedPrice) || !Intrinsics.areEqual(this.operationType, acquisitionOrderBodyResponse.operationType) || !Intrinsics.areEqual(this.fundId, acquisitionOrderBodyResponse.fundId) || !Intrinsics.areEqual((Object) this.value, (Object) acquisitionOrderBodyResponse.value) || !Intrinsics.areEqual(this.redemptionAccountType, acquisitionOrderBodyResponse.redemptionAccountType) || !Intrinsics.areEqual(this.redemptionValue, acquisitionOrderBodyResponse.redemptionValue) || !Intrinsics.areEqual(this.isTotalRedemption, acquisitionOrderBodyResponse.isTotalRedemption) || !Intrinsics.areEqual(this.accountSelected, acquisitionOrderBodyResponse.accountSelected) || !Intrinsics.areEqual(this.cpRiskAccepted, acquisitionOrderBodyResponse.cpRiskAccepted)) {
            return false;
        }
        if (Intrinsics.areEqual(this.agreementType, acquisitionOrderBodyResponse.agreementType)) {
            return true;
        }
        int i10 = IsEnabledMessage + 35;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final AcquisitionOrderBodyResponse copy(String offerCode, Integer termType, Long assetId, Double valueOrdered, String quantityOrdered, String orderDate, String modality, Integer channel, String reasonException, String requestingUser, String offeringId, Long customerCode, Integer modalityId, Integer requestedValue, Double reservedValue, Double requestedPrice, String operationType, String fundId, Double value, Integer redemptionAccountType, String redemptionValue, String isTotalRedemption, String accountSelected, Boolean cpRiskAccepted, String agreementType) {
        int i = 2 % 2;
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse = new AcquisitionOrderBodyResponse(offerCode, termType, assetId, valueOrdered, quantityOrdered, orderDate, modality, channel, reasonException, requestingUser, offeringId, customerCode, modalityId, requestedValue, reservedValue, requestedPrice, operationType, fundId, value, redemptionAccountType, redemptionValue, isTotalRedemption, accountSelected, cpRiskAccepted, agreementType);
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 94 / 0;
        }
        return acquisitionOrderBodyResponse;
    }

    public final String component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.reasonException;
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.channel;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 27;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.modality;
        int i5 = i2 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.orderDate;
        int i4 = i2 + 115;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.quantityOrdered;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 25 / 0;
        }
        return str;
    }

    public final Double component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Double d = this.valueOrdered;
        int i4 = i3 + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final Long component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Long l = this.assetId;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return l;
        }
        throw null;
    }

    public final String component25() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.agreementType;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component24() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cpRiskAccepted;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component23() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountSelected;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component22() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.isTotalRedemption;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component21() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.redemptionValue;
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component20() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Integer num = this.redemptionAccountType;
        int i4 = i3 + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 6 / 0;
        }
        return num;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.termType;
        int i5 = i3 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component19() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.value;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return d;
        }
        throw null;
    }

    public final String component18() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fundId;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.operationType;
        int i5 = i3 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Double component16() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Double d = this.requestedPrice;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Double component15() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Double d = this.reservedValue;
        if (i3 != 0) {
            int i4 = 9 / 0;
        }
        return d;
    }

    public final Integer component14() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Integer num = this.requestedValue;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return num;
    }

    public final Integer component13() {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            num = this.modalityId;
            int i4 = 19 / 0;
        } else {
            num = this.modalityId;
        }
        int i5 = i2 + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Long component12() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Long l = this.customerCode;
        int i5 = i3 + 121;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return l;
        }
        throw null;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.offeringId;
        }
        throw null;
    }

    public final String component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestingUser;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.offerCode;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionOrderBodyResponse copy$default(AcquisitionOrderBodyResponse acquisitionOrderBodyResponse, String str, Integer num, Long l, Double d, String str2, String str3, String str4, Integer num2, String str5, String str6, String str7, Long l2, Integer num3, Integer num4, Double d2, Double d3, String str8, String str9, Double d4, Integer num5, String str10, String str11, String str12, Boolean bool, String str13, int i, Object obj) {
        Double d5;
        Long l3;
        Long l4;
        Integer num6;
        Double d6;
        Integer num7;
        String str14;
        String str15;
        Double d7;
        Integer num8;
        Integer num9;
        String str16;
        String str17;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 57;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        String str18 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : acquisitionOrderBodyResponse.offerCode;
        Integer num10 = (i & 2) != 0 ? acquisitionOrderBodyResponse.termType : num;
        Long l5 = (i & 4) != 0 ? acquisitionOrderBodyResponse.assetId : l;
        if ((i & 8) != 0) {
            int i5 = i4 + 61;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                d5 = acquisitionOrderBodyResponse.valueOrdered;
                int i6 = 80 / 0;
            } else {
                d5 = acquisitionOrderBodyResponse.valueOrdered;
            }
        } else {
            d5 = d;
        }
        String str19 = (i & 16) != 0 ? acquisitionOrderBodyResponse.quantityOrdered : str2;
        String str20 = (i & 32) != 0 ? acquisitionOrderBodyResponse.orderDate : str3;
        String str21 = (i & 64) != 0 ? acquisitionOrderBodyResponse.modality : str4;
        Integer num11 = (i & 128) != 0 ? acquisitionOrderBodyResponse.channel : num2;
        String str22 = (i & 256) != 0 ? acquisitionOrderBodyResponse.reasonException : str5;
        String str23 = (i & 512) != 0 ? acquisitionOrderBodyResponse.requestingUser : str6;
        String str24 = (i & 1024) != 0 ? acquisitionOrderBodyResponse.offeringId : str7;
        Object obj2 = null;
        if ((i & 2048) != 0) {
            int i7 = i4 + 73;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                Long l6 = acquisitionOrderBodyResponse.customerCode;
                obj2.hashCode();
                throw null;
            }
            l3 = acquisitionOrderBodyResponse.customerCode;
        } else {
            l3 = l2;
        }
        if ((i & 4096) != 0) {
            int i8 = ColorUtils + 21;
            l4 = l3;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                Integer num12 = acquisitionOrderBodyResponse.modalityId;
                throw null;
            }
            num6 = acquisitionOrderBodyResponse.modalityId;
        } else {
            l4 = l3;
            num6 = num3;
        }
        Integer num13 = (i & 8192) != 0 ? acquisitionOrderBodyResponse.requestedValue : num4;
        Double d8 = (i & 16384) != 0 ? acquisitionOrderBodyResponse.reservedValue : d2;
        Double d9 = (i & 32768) != 0 ? acquisitionOrderBodyResponse.requestedPrice : d3;
        if ((i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0) {
            d6 = d9;
            int i9 = ColorUtils + 85;
            num7 = num13;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            str14 = acquisitionOrderBodyResponse.operationType;
        } else {
            d6 = d9;
            num7 = num13;
            str14 = str8;
        }
        String str25 = (131072 & i) != 0 ? acquisitionOrderBodyResponse.fundId : str9;
        Double d10 = (i & 262144) != 0 ? acquisitionOrderBodyResponse.value : d4;
        if ((i & 524288) != 0) {
            d7 = d10;
            int i11 = IsEnabledMessage + 103;
            str15 = str14;
            ColorUtils = i11 % 128;
            if (i11 % 2 == 0) {
                Integer num14 = acquisitionOrderBodyResponse.redemptionAccountType;
                throw null;
            }
            num8 = acquisitionOrderBodyResponse.redemptionAccountType;
        } else {
            str15 = str14;
            d7 = d10;
            num8 = num5;
        }
        String str26 = (1048576 & i) != 0 ? acquisitionOrderBodyResponse.redemptionValue : str10;
        if ((i & 2097152) != 0) {
            str16 = str26;
            int i12 = IsEnabledMessage + 1;
            num9 = num8;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            str17 = acquisitionOrderBodyResponse.isTotalRedemption;
        } else {
            num9 = num8;
            str16 = str26;
            str17 = str11;
        }
        return acquisitionOrderBodyResponse.copy(str18, num10, l5, d5, str19, str20, str21, num11, str22, str23, str24, l4, num6, num7, d8, d6, str15, str25, d7, num9, str16, str17, (4194304 & i) != 0 ? acquisitionOrderBodyResponse.accountSelected : str12, (i & 8388608) != 0 ? acquisitionOrderBodyResponse.cpRiskAccepted : bool, (i & 16777216) != 0 ? acquisitionOrderBodyResponse.agreementType : str13);
    }

    public AcquisitionOrderBodyResponse() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 33554431, null);
    }
}
