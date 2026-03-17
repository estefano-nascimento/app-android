package br.com.xpinc.acquisition.base.model.order;

import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b;\b\u0086\b\u0018\u00002\u00020\u0001BÍ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001aJ\u0012\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b!\u0010\u001aJ\u0012\u0010\"\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b$\u0010\u001cJ\u0012\u0010%\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u001aJ\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010\u001aJ\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0012\u0010*\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b*\u0010\u001aJ\u0012\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b+\u0010&J\u0012\u0010,\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010\u001aJÜ\u0001\u0010.\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00101\u001a\u00020\u000e2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b3\u00104J\u0010\u00105\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b5\u0010\u001aR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00106\u001a\u0004\b7\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00108\u001a\u0004\b9\u0010\u001cR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00106\u001a\u0004\b:\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b;\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00106\u001a\u0004\b<\u0010\u001aR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b=\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b>\u0010\u001aR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\b@\u0010#R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\bA\u0010\u001cR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bC\u0010&R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00106\u001a\u0004\bD\u0010\u001aR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00106\u001a\u0004\bE\u0010\u001aR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00106\u001a\u0004\b\u0012\u0010\u001aR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00106\u001a\u0004\bF\u0010\u001aR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010B\u001a\u0004\bG\u0010&R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010B\u001a\u0004\bH\u0010&R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\bI\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;", "", "", "offerCode", "", "termType", "quantityOrdered", "orderDate", "modality", "fundId", "operationType", "", "value", "redemptionAccountType", "", "automaticInvestmentEnabled", "automaticInvestmentVersion", "accountSelected", "isTotalRedemption", "redemptionValue", "genioTerm", "cpRiskAccepted", "agreementType", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "component6", "component7", "component8", "()Ljava/lang/Double;", "component9", "component10", "()Ljava/lang/Boolean;", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOfferCode", "Ljava/lang/Integer;", "getTermType", "getQuantityOrdered", "getOrderDate", "getModality", "getFundId", "getOperationType", "Ljava/lang/Double;", "getValue", "getRedemptionAccountType", "Ljava/lang/Boolean;", "getAutomaticInvestmentEnabled", "getAutomaticInvestmentVersion", "getAccountSelected", "getRedemptionValue", "getGenioTerm", "getCpRiskAccepted", "getAgreementType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionOrderBody {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String accountSelected;
    private final String agreementType;
    private final Boolean automaticInvestmentEnabled;
    private final String automaticInvestmentVersion;
    private final Boolean cpRiskAccepted;
    private final String fundId;
    private final Boolean genioTerm;
    private final String isTotalRedemption;
    private final String modality;
    private final String offerCode;
    private final String operationType;
    private final String orderDate;
    private final String quantityOrdered;
    private final Integer redemptionAccountType;
    private final String redemptionValue;
    private final Integer termType;
    private final Double value;

    public AcquisitionOrderBody(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Double d, Integer num2, Boolean bool, String str7, String str8, String str9, String str10, Boolean bool2, Boolean bool3, String str11) {
        this.offerCode = str;
        this.termType = num;
        this.quantityOrdered = str2;
        this.orderDate = str3;
        this.modality = str4;
        this.fundId = str5;
        this.operationType = str6;
        this.value = d;
        this.redemptionAccountType = num2;
        this.automaticInvestmentEnabled = bool;
        this.automaticInvestmentVersion = str7;
        this.accountSelected = str8;
        this.isTotalRedemption = str9;
        this.redemptionValue = str10;
        this.genioTerm = bool2;
        this.cpRiskAccepted = bool3;
        this.agreementType = str11;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionOrderBody(String str, Integer num, String str2, String str3, String str4, String str5, String str6, Double d, Integer num2, Boolean bool, String str7, String str8, String str9, String str10, Boolean bool2, Boolean bool3, String str11, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str12;
        String str13;
        String str14;
        String str15;
        Double d2;
        String str16;
        String str17;
        Boolean bool4;
        Object obj = null;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str12 = null;
        } else {
            str12 = str3;
        }
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessageCompanion + 5;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str13 = null;
        } else {
            str13 = str4;
        }
        if ((i & 32) != 0) {
            int i7 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 2;
            } else {
                int i9 = 2 % 2;
            }
            str14 = null;
        } else {
            str14 = str5;
        }
        if ((i & 64) != 0) {
            int i10 = IsEnabledMessage + 53;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            int i12 = 2 % 2;
            str15 = null;
        } else {
            str15 = str6;
        }
        if ((i & 128) != 0) {
            int i13 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 83 / 0;
            }
            d2 = null;
        } else {
            d2 = d;
        }
        Integer num3 = (i & 256) != 0 ? null : num2;
        Boolean bool5 = (i & 512) != 0 ? null : bool;
        if ((i & 1024) != 0) {
            int i15 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i15 % 128;
            if (i15 % 2 != 0) {
                int i16 = 9 / 0;
            }
            str16 = null;
        } else {
            str16 = str7;
        }
        String str18 = (i & 2048) != 0 ? null : str8;
        String str19 = (i & 4096) != 0 ? null : str9;
        if ((i & 8192) != 0) {
            int i17 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i17 % 128;
            if (i17 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str17 = null;
        } else {
            str17 = str10;
        }
        if ((i & 16384) != 0) {
            int i18 = IsEnabledMessageCompanion + 37;
            IsEnabledMessage = i18 % 128;
            if (i18 % 2 != 0) {
                int i19 = 88 / 0;
            }
            int i20 = 2 % 2;
            bool4 = null;
        } else {
            bool4 = bool2;
        }
        this(str, num, str2, str12, str13, str14, str15, d2, num3, bool5, str16, str18, str19, str17, bool4, (32768 & i) != 0 ? null : bool3, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? null : str11);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.offerCode;
        Integer num = this.termType;
        String str2 = this.quantityOrdered;
        String str3 = this.orderDate;
        String str4 = this.modality;
        String str5 = this.fundId;
        String str6 = this.operationType;
        Double d = this.value;
        Integer num2 = this.redemptionAccountType;
        Boolean bool = this.automaticInvestmentEnabled;
        String str7 = this.automaticInvestmentVersion;
        String str8 = this.accountSelected;
        String str9 = this.isTotalRedemption;
        String str10 = this.redemptionValue;
        Boolean bool2 = this.genioTerm;
        Boolean bool3 = this.cpRiskAccepted;
        String str11 = this.agreementType;
        StringBuilder sb = new StringBuilder("AcquisitionOrderBody(offerCode=");
        sb.append(str);
        sb.append(", termType=");
        sb.append(num);
        sb.append(", quantityOrdered=");
        sb.append(str2);
        sb.append(", orderDate=");
        sb.append(str3);
        sb.append(", modality=");
        sb.append(str4);
        sb.append(", fundId=");
        sb.append(str5);
        sb.append(", operationType=");
        sb.append(str6);
        sb.append(", value=");
        sb.append(d);
        sb.append(", redemptionAccountType=");
        sb.append(num2);
        sb.append(", automaticInvestmentEnabled=");
        sb.append(bool);
        sb.append(", automaticInvestmentVersion=");
        sb.append(str7);
        sb.append(", accountSelected=");
        sb.append(str8);
        sb.append(", isTotalRedemption=");
        sb.append(str9);
        sb.append(", redemptionValue=");
        sb.append(str10);
        sb.append(", genioTerm=");
        sb.append(bool2);
        sb.append(", cpRiskAccepted=");
        sb.append(bool3);
        sb.append(", agreementType=");
        sb.append(str11);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String isTotalRedemption() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.isTotalRedemption;
            int i4 = 68 / 0;
        } else {
            str = this.isTotalRedemption;
        }
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i;
        int iHashCode6;
        int i2;
        int i3;
        int i4 = 2 % 2;
        String str = this.offerCode;
        int iHashCode7 = str == null ? 0 : str.hashCode();
        Integer num = this.termType;
        if (num == null) {
            int i5 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        String str2 = this.quantityOrdered;
        if (str2 == null) {
            int i7 = IsEnabledMessage + 75;
            IsEnabledMessageCompanion = i7 % 128;
            iHashCode2 = i7 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        String str3 = this.orderDate;
        int iHashCode8 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.modality;
        if (str4 == null) {
            int i8 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        String str5 = this.fundId;
        int iHashCode9 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.operationType;
        int iHashCode10 = str6 == null ? 0 : str6.hashCode();
        Double d = this.value;
        int iHashCode11 = d == null ? 0 : d.hashCode();
        Integer num2 = this.redemptionAccountType;
        int iHashCode12 = num2 == null ? 0 : num2.hashCode();
        Boolean bool = this.automaticInvestmentEnabled;
        int iHashCode13 = bool == null ? 0 : bool.hashCode();
        String str7 = this.automaticInvestmentVersion;
        if (str7 == null) {
            int i10 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str7.hashCode();
        }
        String str8 = this.accountSelected;
        int iHashCode14 = str8 == null ? 0 : str8.hashCode();
        String str9 = this.isTotalRedemption;
        if (str9 == null) {
            int i12 = IsEnabledMessage + 7;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str9.hashCode();
        }
        String str10 = this.redemptionValue;
        int iHashCode15 = str10 == null ? 0 : str10.hashCode();
        Boolean bool2 = this.genioTerm;
        if (bool2 == null) {
            int i14 = IsEnabledMessage + 109;
            i = iHashCode15;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
            iHashCode6 = 0;
        } else {
            i = iHashCode15;
            iHashCode6 = bool2.hashCode();
        }
        Boolean bool3 = this.cpRiskAccepted;
        int iHashCode16 = bool3 == null ? 0 : bool3.hashCode();
        String str11 = this.agreementType;
        if (str11 != null) {
            int i16 = IsEnabledMessage + 79;
            i2 = iHashCode6;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            int iHashCode17 = str11.hashCode();
            int i18 = IsEnabledMessageCompanion + 93;
            i3 = iHashCode17;
            IsEnabledMessage = i18 % 128;
            int i19 = i18 % 2;
        } else {
            i2 = iHashCode6;
            i3 = 0;
        }
        return (((((((((((((((((((((((((((((((iHashCode7 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode8) * 31) + iHashCode3) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode11) * 31) + iHashCode12) * 31) + iHashCode13) * 31) + iHashCode4) * 31) + iHashCode14) * 31) + iHashCode5) * 31) + i) * 31) + i2) * 31) + iHashCode16) * 31) + i3;
    }

    public final Double getValue() {
        Double d;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            d = this.value;
            int i4 = 30 / 0;
        } else {
            d = this.value;
        }
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Integer getTermType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.termType;
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 68 / 0;
        }
        return num;
    }

    public final String getRedemptionValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.redemptionValue;
        int i5 = i2 + 85;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getRedemptionAccountType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.redemptionAccountType;
        int i4 = i2 + 19;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String getQuantityOrdered() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.quantityOrdered;
        int i5 = i2 + 75;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOrderDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderDate;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOperationType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.operationType;
        int i5 = i3 + 89;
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
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.offerCode;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return str;
    }

    public final String getModality() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.modality;
        int i4 = i3 + 67;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return str;
    }

    public final Boolean getGenioTerm() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = this.genioTerm;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return bool;
    }

    public final String getFundId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.fundId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getCpRiskAccepted() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.cpRiskAccepted;
        }
        throw null;
    }

    public final String getAutomaticInvestmentVersion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.automaticInvestmentVersion;
        int i4 = i3 + 97;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Boolean getAutomaticInvestmentEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.automaticInvestmentEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAgreementType() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.agreementType;
            int i4 = 74 / 0;
        } else {
            str = this.agreementType;
        }
        int i5 = i2 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountSelected;
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionOrderBody)) {
            int i2 = IsEnabledMessage + 83;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        AcquisitionOrderBody acquisitionOrderBody = (AcquisitionOrderBody) other;
        if (!Intrinsics.areEqual(this.offerCode, acquisitionOrderBody.offerCode)) {
            int i3 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.termType, acquisitionOrderBody.termType)) {
            int i4 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.quantityOrdered, acquisitionOrderBody.quantityOrdered)) {
            int i6 = IsEnabledMessage + 65;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.orderDate, acquisitionOrderBody.orderDate)) {
            int i8 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.modality, acquisitionOrderBody.modality) || !Intrinsics.areEqual(this.fundId, acquisitionOrderBody.fundId) || !Intrinsics.areEqual(this.operationType, acquisitionOrderBody.operationType) || !Intrinsics.areEqual((Object) this.value, (Object) acquisitionOrderBody.value)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.redemptionAccountType, acquisitionOrderBody.redemptionAccountType)) {
            int i9 = IsEnabledMessageCompanion + 41;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.automaticInvestmentEnabled, acquisitionOrderBody.automaticInvestmentEnabled)) {
            int i11 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.automaticInvestmentVersion, acquisitionOrderBody.automaticInvestmentVersion)) {
            int i13 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountSelected, acquisitionOrderBody.accountSelected) || !Intrinsics.areEqual(this.isTotalRedemption, acquisitionOrderBody.isTotalRedemption) || !Intrinsics.areEqual(this.redemptionValue, acquisitionOrderBody.redemptionValue)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.genioTerm, acquisitionOrderBody.genioTerm)) {
            int i15 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i15 % 128;
            if (i15 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.cpRiskAccepted, acquisitionOrderBody.cpRiskAccepted)) {
            return false;
        }
        if (Intrinsics.areEqual(this.agreementType, acquisitionOrderBody.agreementType)) {
            return true;
        }
        int i16 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i16 % 128;
        int i17 = i16 % 2;
        return false;
    }

    public final AcquisitionOrderBody copy(String offerCode, Integer termType, String quantityOrdered, String orderDate, String modality, String fundId, String operationType, Double value, Integer redemptionAccountType, Boolean automaticInvestmentEnabled, String automaticInvestmentVersion, String accountSelected, String isTotalRedemption, String redemptionValue, Boolean genioTerm, Boolean cpRiskAccepted, String agreementType) {
        int i = 2 % 2;
        AcquisitionOrderBody acquisitionOrderBody = new AcquisitionOrderBody(offerCode, termType, quantityOrdered, orderDate, modality, fundId, operationType, value, redemptionAccountType, automaticInvestmentEnabled, automaticInvestmentVersion, accountSelected, isTotalRedemption, redemptionValue, genioTerm, cpRiskAccepted, agreementType);
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionOrderBody;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.redemptionAccountType;
        int i5 = i2 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Double component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Double d = this.value;
        int i5 = i3 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.operationType;
        int i5 = i2 + 53;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 11 / 0;
        }
        return str;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 17;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.fundId;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.modality;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.orderDate;
        int i4 = i3 + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.quantityOrdered;
        if (i3 == 0) {
            int i4 = 24 / 0;
        }
        return str;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.termType;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String component17() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.agreementType;
        int i4 = i3 + 43;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Boolean component16() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Boolean bool = this.cpRiskAccepted;
        int i5 = i3 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final Boolean component15() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.genioTerm;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String component14() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.redemptionValue;
        int i5 = i3 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component13() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.isTotalRedemption;
        int i4 = i2 + 63;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component12() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.accountSelected;
        int i5 = i3 + 69;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.automaticInvestmentVersion;
        int i4 = i3 + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component10() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.automaticInvestmentEnabled;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return bool;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.offerCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionOrderBody copy$default(AcquisitionOrderBody acquisitionOrderBody, String str, Integer num, String str2, String str3, String str4, String str5, String str6, Double d, Integer num2, Boolean bool, String str7, String str8, String str9, String str10, Boolean bool2, Boolean bool3, String str11, int i, Object obj) {
        String str12;
        String str13;
        String str14;
        Double d2;
        Boolean bool4;
        Boolean bool5;
        String str15;
        Boolean bool6;
        int i2 = 2 % 2;
        String str16 = (i & 1) != 0 ? acquisitionOrderBody.offerCode : str;
        Integer num3 = (i & 2) != 0 ? acquisitionOrderBody.termType : num;
        if ((i & 4) != 0) {
            str12 = acquisitionOrderBody.quantityOrdered;
            int i3 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            str12 = str2;
        }
        String str17 = (i & 8) != 0 ? acquisitionOrderBody.orderDate : str3;
        String str18 = (i & 16) != 0 ? acquisitionOrderBody.modality : str4;
        if ((i & 32) != 0) {
            str13 = acquisitionOrderBody.fundId;
            int i5 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str13 = str5;
        }
        if ((i & 64) != 0) {
            int i7 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str14 = acquisitionOrderBody.operationType;
        } else {
            str14 = str6;
        }
        if ((i & 128) != 0) {
            int i9 = IsEnabledMessage + 79;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            d2 = acquisitionOrderBody.value;
        } else {
            d2 = d;
        }
        Integer num4 = (i & 256) != 0 ? acquisitionOrderBody.redemptionAccountType : num2;
        if ((i & 512) != 0) {
            int i11 = IsEnabledMessage + 95;
            IsEnabledMessageCompanion = i11 % 128;
            if (i11 % 2 == 0) {
                bool4 = acquisitionOrderBody.automaticInvestmentEnabled;
                int i12 = 60 / 0;
            } else {
                bool4 = acquisitionOrderBody.automaticInvestmentEnabled;
            }
        } else {
            bool4 = bool;
        }
        String str19 = (i & 1024) != 0 ? acquisitionOrderBody.automaticInvestmentVersion : str7;
        String str20 = (i & 2048) != 0 ? acquisitionOrderBody.accountSelected : str8;
        String str21 = (i & 4096) != 0 ? acquisitionOrderBody.isTotalRedemption : str9;
        String str22 = (i & 8192) != 0 ? acquisitionOrderBody.redemptionValue : str10;
        Boolean bool7 = (i & 16384) != 0 ? acquisitionOrderBody.genioTerm : bool2;
        if ((i & 32768) != 0) {
            bool5 = bool7;
            int i13 = IsEnabledMessageCompanion + 59;
            str15 = str21;
            IsEnabledMessage = i13 % 128;
            if (i13 % 2 != 0) {
                Boolean bool8 = acquisitionOrderBody.cpRiskAccepted;
                throw null;
            }
            bool6 = acquisitionOrderBody.cpRiskAccepted;
        } else {
            bool5 = bool7;
            str15 = str21;
            bool6 = bool3;
        }
        return acquisitionOrderBody.copy(str16, num3, str12, str17, str18, str13, str14, d2, num4, bool4, str19, str20, str15, str22, bool5, bool6, (i & C.DEFAULT_BUFFER_SEGMENT_SIZE) != 0 ? acquisitionOrderBody.agreementType : str11);
    }
}
