package br.com.xp.productoperations.acquisition.domain.model;

import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;", "", "", "fundID", "orderID", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/CreateOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFundID", "getOrderID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateOrderResponse {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String fundID;
    private final String orderID;

    public CreateOrderResponse(@Json(name = "id") String str, @Json(name = "orderID") String str2) {
        this.fundID = str;
        this.orderID = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.fundID;
        String str2 = this.orderID;
        StringBuilder sb = new StringBuilder("CreateOrderResponse(fundID=");
        sb.append(str);
        sb.append(", orderID=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0 ? (str = this.fundID) != null : (str = this.fundID) != null) {
            iHashCode = str.hashCode();
        } else {
            int i4 = i3 + 61;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        }
        String str2 = this.orderID;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getOrderID() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.orderID;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getFundID() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.fundID;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrderResponse)) {
            int i5 = i2 + 61;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        CreateOrderResponse createOrderResponse = (CreateOrderResponse) other;
        if (!Intrinsics.areEqual(this.fundID, createOrderResponse.fundID)) {
            int i7 = FlutterError + 103;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.orderID, createOrderResponse.orderID)) {
            return true;
        }
        int i9 = FlutterError + 63;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final CreateOrderResponse copy(@Json(name = "id") String fundID, @Json(name = "orderID") String orderID) {
        int i = 2 % 2;
        CreateOrderResponse createOrderResponse = new CreateOrderResponse(fundID, orderID);
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 48 / 0;
        }
        return createOrderResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.orderID;
        int i4 = i3 + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fundID;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ CreateOrderResponse copy$default(CreateOrderResponse createOrderResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 35;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            str = createOrderResponse.fundID;
            int i6 = i4 + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i8 = FlutterError + 95;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                String str3 = createOrderResponse.orderID;
                obj2.hashCode();
                throw null;
            }
            str2 = createOrderResponse.orderID;
        }
        CreateOrderResponse createOrderResponseCopy = createOrderResponse.copy(str, str2);
        int i9 = FlutterError + 85;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return createOrderResponseCopy;
        }
        throw null;
    }
}
