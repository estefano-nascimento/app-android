package br.com.xp.productoperations.acquisition.domain.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\fJ@\u0010\u0013\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;", "data", "", "coeOrder", "orderId", "", "message", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "component1", "()Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "copy", "(Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderGenericResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;", "getData", "Ljava/lang/Integer;", "getCoeOrder", "getOrderId", "Ljava/lang/String;", "getMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateOrderGenericResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Integer coeOrder;
    private final CreateOrderResponse data;
    private final String message;
    private final Integer orderId;

    public CreateOrderGenericResponse(@JsonProperty("data") CreateOrderResponse createOrderResponse, @JsonProperty("OrderId") Integer num, @JsonProperty("orderId") Integer num2, @JsonProperty("message") String str) {
        this.data = createOrderResponse;
        this.coeOrder = num;
        this.orderId = num2;
        this.message = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CreateOrderGenericResponse(CreateOrderResponse createOrderResponse, Integer num, Integer num2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            createOrderResponse = null;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            num = null;
        }
        if ((i & 4) != 0) {
            int i6 = ColorUtils + 99;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                throw null;
            }
            int i7 = 2 % 2;
            num2 = null;
        }
        this(createOrderResponse, num, num2, (i & 8) != 0 ? null : str);
    }

    public final String getId() {
        String orderID;
        String fundID;
        int i = 2 % 2;
        CreateOrderResponse createOrderResponse = this.data;
        if (createOrderResponse != null && (fundID = createOrderResponse.getFundID()) != null) {
            return fundID;
        }
        Integer num = this.coeOrder;
        if (num != null) {
            String string = num.toString();
            int i2 = ColorUtils + 45;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }
        CreateOrderResponse createOrderResponse2 = this.data;
        if (createOrderResponse2 != null) {
            int i4 = ColorUtils + 69;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                orderID = createOrderResponse2.getOrderID();
                int i5 = 44 / 0;
            } else {
                orderID = createOrderResponse2.getOrderID();
            }
        } else {
            orderID = null;
        }
        String str = orderID;
        if (str != null) {
            return str;
        }
        String strValueOf = String.valueOf(this.orderId);
        return strValueOf == null ? "" : strValueOf;
    }

    public final String toString() {
        int i = 2 % 2;
        CreateOrderResponse createOrderResponse = this.data;
        Integer num = this.coeOrder;
        Integer num2 = this.orderId;
        String str = this.message;
        StringBuilder sb = new StringBuilder("CreateOrderGenericResponse(data=");
        sb.append(createOrderResponse);
        sb.append(", coeOrder=");
        sb.append(num);
        sb.append(", orderId=");
        sb.append(num2);
        sb.append(", message=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        CreateOrderResponse createOrderResponse;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (createOrderResponse = this.data) != null : (createOrderResponse = this.data) != null) ? createOrderResponse.hashCode() : 0;
        Integer num = this.coeOrder;
        if (num == null) {
            int i3 = IsEnabledMessageCompanion + 41;
            ColorUtils = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = num.hashCode();
        }
        Integer num2 = this.orderId;
        int iHashCode4 = num2 == null ? 0 : num2.hashCode();
        String str = this.message;
        if (str != null) {
            int i4 = IsEnabledMessageCompanion + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str.hashCode();
        }
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode2;
    }

    public final Integer getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.orderId;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i3 + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final CreateOrderResponse getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        CreateOrderResponse createOrderResponse = this.data;
        int i4 = i3 + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return createOrderResponse;
    }

    public final Integer getCoeOrder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.coeOrder;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrderGenericResponse)) {
            return false;
        }
        CreateOrderGenericResponse createOrderGenericResponse = (CreateOrderGenericResponse) other;
        if (!Intrinsics.areEqual(this.data, createOrderGenericResponse.data)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.coeOrder, createOrderGenericResponse.coeOrder)) {
            int i4 = IsEnabledMessageCompanion + 109;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.orderId, createOrderGenericResponse.orderId)) {
            return false;
        }
        if (Intrinsics.areEqual(this.message, createOrderGenericResponse.message)) {
            return true;
        }
        int i6 = IsEnabledMessageCompanion + 93;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final CreateOrderGenericResponse copy(@JsonProperty("data") CreateOrderResponse data, @JsonProperty("OrderId") Integer coeOrder, @JsonProperty("orderId") Integer orderId, @JsonProperty("message") String message) {
        int i = 2 % 2;
        CreateOrderGenericResponse createOrderGenericResponse = new CreateOrderGenericResponse(data, coeOrder, orderId, message);
        int i2 = IsEnabledMessageCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return createOrderGenericResponse;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Integer num = this.orderId;
        int i5 = i3 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.coeOrder;
        int i5 = i2 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return num;
    }

    public final CreateOrderResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        CreateOrderResponse createOrderResponse = this.data;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return createOrderResponse;
    }

    public static /* synthetic */ CreateOrderGenericResponse copy$default(CreateOrderGenericResponse createOrderGenericResponse, CreateOrderResponse createOrderResponse, Integer num, Integer num2, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            createOrderResponse = createOrderGenericResponse.data;
        }
        if ((i & 2) != 0) {
            num = createOrderGenericResponse.coeOrder;
        }
        if ((i & 4) != 0) {
            num2 = createOrderGenericResponse.orderId;
            int i5 = i3 + 117;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 8) != 0) {
            int i7 = i3 + 77;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str = createOrderGenericResponse.message;
            if (i8 == 0) {
                int i9 = 34 / 0;
            }
        }
        return createOrderGenericResponse.copy(createOrderResponse, num, num2, str);
    }

    public CreateOrderGenericResponse() {
        this(null, null, null, null, 15, null);
    }
}
