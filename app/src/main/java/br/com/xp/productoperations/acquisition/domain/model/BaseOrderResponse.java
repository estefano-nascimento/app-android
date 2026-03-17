package br.com.xp.productoperations.acquisition.domain.model;

import br.com.xp.base.ResponseStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderResponse;", "data", "Lbr/com/xp/base/ResponseStatus;", "responseStatus", "<init>", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderResponse;Lbr/com/xp/base/ResponseStatus;)V", "component1", "()Lbr/com/xp/productoperations/acquisition/domain/model/OrderResponse;", "component2", "()Lbr/com/xp/base/ResponseStatus;", "copy", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderResponse;Lbr/com/xp/base/ResponseStatus;)Lbr/com/xp/productoperations/acquisition/domain/model/BaseOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderResponse;", "getData", "Lbr/com/xp/base/ResponseStatus;", "getResponseStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BaseOrderResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final OrderResponse data;
    private final ResponseStatus responseStatus;

    public BaseOrderResponse(OrderResponse orderResponse, ResponseStatus responseStatus) {
        this.data = orderResponse;
        this.responseStatus = responseStatus;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BaseOrderResponse(OrderResponse orderResponse, ResponseStatus responseStatus, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            orderResponse = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 37;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            responseStatus = null;
        }
        this(orderResponse, responseStatus);
    }

    public final String toString() {
        int i = 2 % 2;
        OrderResponse orderResponse = this.data;
        ResponseStatus responseStatus = this.responseStatus;
        StringBuilder sb = new StringBuilder("BaseOrderResponse(data=");
        sb.append(orderResponse);
        sb.append(", responseStatus=");
        sb.append(responseStatus);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        OrderResponse orderResponse = this.data;
        int iHashCode2 = 0;
        if (orderResponse == null) {
            int i2 = ColorUtils + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = orderResponse.hashCode();
        }
        ResponseStatus responseStatus = this.responseStatus;
        if (responseStatus != null) {
            iHashCode2 = responseStatus.hashCode();
            int i4 = IsEnabledMessage + 49;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final ResponseStatus getResponseStatus() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ResponseStatus responseStatus = this.responseStatus;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 65 / 0;
        }
        return responseStatus;
    }

    public final OrderResponse getData() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseOrderResponse)) {
            return false;
        }
        BaseOrderResponse baseOrderResponse = (BaseOrderResponse) other;
        if (!Intrinsics.areEqual(this.data, baseOrderResponse.data)) {
            return false;
        }
        if (Intrinsics.areEqual(this.responseStatus, baseOrderResponse.responseStatus)) {
            int i4 = IsEnabledMessage + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        int i6 = IsEnabledMessage;
        int i7 = i6 + 105;
        ColorUtils = i7 % 128;
        boolean z = i7 % 2 != 0;
        int i8 = i6 + 103;
        ColorUtils = i8 % 128;
        if (i8 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BaseOrderResponse copy(OrderResponse data, ResponseStatus responseStatus) {
        int i = 2 % 2;
        BaseOrderResponse baseOrderResponse = new BaseOrderResponse(data, responseStatus);
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return baseOrderResponse;
        }
        throw null;
    }

    public final ResponseStatus component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ResponseStatus responseStatus = this.responseStatus;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return responseStatus;
    }

    public final OrderResponse component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        OrderResponse orderResponse = this.data;
        if (i3 == 0) {
            int i4 = 33 / 0;
        }
        return orderResponse;
    }

    public static /* synthetic */ BaseOrderResponse copy$default(BaseOrderResponse baseOrderResponse, OrderResponse orderResponse, ResponseStatus responseStatus, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 69;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                OrderResponse orderResponse2 = baseOrderResponse.data;
                throw null;
            }
            orderResponse = baseOrderResponse.data;
        }
        if ((i & 2) != 0) {
            responseStatus = baseOrderResponse.responseStatus;
        }
        return baseOrderResponse.copy(orderResponse, responseStatus);
    }

    public BaseOrderResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
