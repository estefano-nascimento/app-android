package br.com.xp.productoperations.acquisition.data.service.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJt\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010\u0013R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010,R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010)\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010,R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u0017\"\u0004\b3\u00104R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010)\u001a\u0004\b5\u0010\u0013\"\u0004\b6\u0010,R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010)\u001a\u0004\b7\u0010\u0013\"\u0004\b8\u0010,R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u00109\u001a\u0004\b:\u0010\u001b\"\u0004\b;\u0010<"}, d2 = {"Lbr/com/xp/productoperations/acquisition/data/service/model/CreateOrderRequest;", "", "", "brokerageHouse", "", "fundId", "operationType", "productType", "", "value", "scheduledDate", "requesterLogin", "", "signatureKeys", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/lang/Double;", "component6", "component7", "component8", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xp/productoperations/acquisition/data/service/model/CreateOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/Integer;", "getBrokerageHouse", "setBrokerageHouse", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "getFundId", "setFundId", "(Ljava/lang/String;)V", "getOperationType", "setOperationType", "getProductType", "setProductType", "Ljava/lang/Double;", "getValue", "setValue", "(Ljava/lang/Double;)V", "getScheduledDate", "setScheduledDate", "getRequesterLogin", "setRequesterLogin", "Ljava/util/List;", "getSignatureKeys", "setSignatureKeys", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateOrderRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private Integer brokerageHouse;
    private String fundId;
    private String operationType;
    private Integer productType;
    private String requesterLogin;
    private String scheduledDate;
    private List<String> signatureKeys;
    private Double value;

    public CreateOrderRequest(Integer num, String str, String str2, Integer num2, Double d, String str3, String str4, @Json(name = "SignatureKeys") List<String> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.brokerageHouse = num;
        this.fundId = str;
        this.operationType = str2;
        this.productType = num2;
        this.value = d;
        this.scheduledDate = str3;
        this.requesterLogin = str4;
        this.signatureKeys = list;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CreateOrderRequest(Integer num, String str, String str2, Integer num2, Double d, String str3, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num3;
        String str5;
        String str6;
        String str7;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 17;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            num3 = null;
        } else {
            num3 = num;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str5 = null;
        } else {
            str5 = str;
        }
        String str8 = (i & 4) != 0 ? null : str2;
        Integer num4 = (i & 8) != 0 ? null : num2;
        Double d2 = (i & 16) != 0 ? null : d;
        if ((i & 32) != 0) {
            int i6 = IsEnabledMessage + 71;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 4 / 5;
            } else {
                int i8 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i & 64) != 0) {
            int i9 = ColorUtils + 123;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str7 = null;
        } else {
            str7 = str4;
        }
        this(num3, str5, str8, num4, d2, str6, str7, list);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.brokerageHouse;
        String str = this.fundId;
        String str2 = this.operationType;
        Integer num2 = this.productType;
        Double d = this.value;
        String str3 = this.scheduledDate;
        String str4 = this.requesterLogin;
        List<String> list = this.signatureKeys;
        StringBuilder sb = new StringBuilder("CreateOrderRequest(brokerageHouse=");
        sb.append(num);
        sb.append(", fundId=");
        sb.append(str);
        sb.append(", operationType=");
        sb.append(str2);
        sb.append(", productType=");
        sb.append(num2);
        sb.append(", value=");
        sb.append(d);
        sb.append(", scheduledDate=");
        sb.append(str3);
        sb.append(", requesterLogin=");
        sb.append(str4);
        sb.append(", signatureKeys=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setValue(Double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.value = d;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setSignatureKeys(List<String> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.signatureKeys = list;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 67;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setScheduledDate(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.scheduledDate = str;
        int i5 = i3 + 79;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setRequesterLogin(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.requesterLogin = str;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 16 / 0;
        }
    }

    public final void setProductType(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.productType = num;
        if (i4 != 0) {
            int i5 = 4 / 0;
        }
        int i6 = i3 + 19;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setOperationType(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.operationType = str;
        if (i4 != 0) {
            int i5 = 16 / 0;
        }
        int i6 = i2 + 113;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFundId(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.fundId = str;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 12 / 0;
        }
    }

    public final void setBrokerageHouse(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.brokerageHouse = num;
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        Integer num = this.brokerageHouse;
        int iHashCode3 = 1;
        if (num == null) {
            int i2 = IsEnabledMessage + 107;
            ColorUtils = i2 % 128;
            iHashCode = i2 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = num.hashCode();
        }
        String str = this.fundId;
        if (str == null) {
            int i3 = ColorUtils + 89;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                iHashCode3 = 0;
            }
        } else {
            iHashCode3 = str.hashCode();
        }
        String str2 = this.operationType;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        Integer num2 = this.productType;
        int iHashCode5 = num2 == null ? 0 : num2.hashCode();
        Double d = this.value;
        int iHashCode6 = d == null ? 0 : d.hashCode();
        String str3 = this.scheduledDate;
        if (str3 == null) {
            int i4 = ColorUtils + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.requesterLogin;
        return (((((((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + (str4 != null ? str4.hashCode() : 0)) * 31) + this.signatureKeys.hashCode();
    }

    public final Double getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Double d = this.value;
        int i4 = i3 + 69;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final List<String> getSignatureKeys() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getScheduledDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.scheduledDate;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getRequesterLogin() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.requesterLogin;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getProductType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.productType;
        }
        throw null;
    }

    public final String getOperationType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.operationType;
        if (i3 != 0) {
            int i4 = 1 / 0;
        }
        return str;
    }

    public final String getFundId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.fundId;
        int i4 = i3 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final Integer getBrokerageHouse() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.brokerageHouse;
        int i5 = i2 + 15;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CreateOrderRequest)) {
            int i4 = IsEnabledMessage + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        CreateOrderRequest createOrderRequest = (CreateOrderRequest) other;
        if (!Intrinsics.areEqual(this.brokerageHouse, createOrderRequest.brokerageHouse) || !Intrinsics.areEqual(this.fundId, createOrderRequest.fundId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.operationType, createOrderRequest.operationType)) {
            int i6 = IsEnabledMessage + 11;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.productType, createOrderRequest.productType) || !Intrinsics.areEqual((Object) this.value, (Object) createOrderRequest.value)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.scheduledDate, createOrderRequest.scheduledDate)) {
            int i8 = IsEnabledMessage + 15;
            ColorUtils = i8 % 128;
            return i8 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.requesterLogin, createOrderRequest.requesterLogin)) {
            int i9 = IsEnabledMessage + 125;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.signatureKeys, createOrderRequest.signatureKeys)) {
            return true;
        }
        int i11 = IsEnabledMessage + 47;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final CreateOrderRequest copy(Integer brokerageHouse, String fundId, String operationType, Integer productType, Double value, String scheduledDate, String requesterLogin, @Json(name = "SignatureKeys") List<String> signatureKeys) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(signatureKeys, "");
        CreateOrderRequest createOrderRequest = new CreateOrderRequest(brokerageHouse, fundId, operationType, productType, value, scheduledDate, requesterLogin, signatureKeys);
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return createOrderRequest;
    }

    public final List<String> component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.signatureKeys;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 35 / 0;
        }
        return list;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.requesterLogin;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.scheduledDate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Double component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Double d = this.value;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public final Integer component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.productType;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.operationType;
        int i4 = i2 + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fundId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer component1() {
        Integer num;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            num = this.brokerageHouse;
            int i4 = 56 / 0;
        } else {
            num = this.brokerageHouse;
        }
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateOrderRequest copy$default(CreateOrderRequest createOrderRequest, Integer num, String str, String str2, Integer num2, Double d, String str3, String str4, List list, int i, Object obj) {
        String str5;
        String str6;
        Integer num3;
        String str7;
        List list2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 125;
        IsEnabledMessage = i4 % 128;
        Integer num4 = (i4 % 2 != 0 ? (i & 1) == 0 : (i & 1) == 0) ? num : createOrderRequest.brokerageHouse;
        if ((i & 2) != 0) {
            int i5 = i3 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str5 = createOrderRequest.fundId;
        } else {
            str5 = str;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 41;
            int i8 = i7 % 128;
            ColorUtils = i8;
            if (i7 % 2 != 0) {
                str6 = createOrderRequest.operationType;
                int i9 = 93 / 0;
            } else {
                str6 = createOrderRequest.operationType;
            }
            int i10 = i8 + 31;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        } else {
            str6 = str2;
        }
        if ((i & 8) != 0) {
            int i12 = ColorUtils + 65;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
            num3 = createOrderRequest.productType;
        } else {
            num3 = num2;
        }
        Double d2 = (i & 16) != 0 ? createOrderRequest.value : d;
        String str8 = (i & 32) != 0 ? createOrderRequest.scheduledDate : str3;
        if ((i & 64) != 0) {
            int i14 = ColorUtils + 13;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            str7 = createOrderRequest.requesterLogin;
        } else {
            str7 = str4;
        }
        if ((i & 128) != 0) {
            list2 = createOrderRequest.signatureKeys;
            int i16 = ColorUtils + 83;
            IsEnabledMessage = i16 % 128;
            int i17 = i16 % 2;
        } else {
            list2 = list;
        }
        return createOrderRequest.copy(num4, str5, str6, num3, d2, str8, str7, list2);
    }
}
