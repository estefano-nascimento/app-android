package br.com.xpinc.stock.trading.data.model;

import com.adobe.marketing.mobile.internal.migration.MigrationConstants;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u001b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/trading/data/model/ChangeStatusRequest;", "", "", "orderId", "", "status", "applicationId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xpinc/stock/trading/data/model/ChangeStatusRequest;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOrderId", "Z", "getStatus", "getApplicationId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ChangeStatusRequest {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String applicationId;
    private final String orderId;
    private final boolean status;

    public ChangeStatusRequest(@Json(name = "Id") String str, @Json(name = "Response") boolean z, @Json(name = MigrationConstants.V5.Lifecycle.APPLICATION_ID) String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.orderId = str;
        this.status = z;
        this.applicationId = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ChangeStatusRequest(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = FlutterError + 79;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 73;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str2 = "AXA";
        }
        this(str, z, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        boolean z = this.status;
        String str2 = this.applicationId;
        StringBuilder sb = new StringBuilder("ChangeStatusRequest(orderId=");
        sb.append(str);
        sb.append(", status=");
        sb.append(z);
        sb.append(", applicationId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.orderId.hashCode();
        return i3 == 0 ? (((iHashCode - 28) % UByte$$ExternalSyntheticBackport0.m(this.status)) % 59) / this.applicationId.hashCode() : (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.status)) * 31) + this.applicationId.hashCode();
    }

    public final boolean getStatus() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.status;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getApplicationId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.applicationId;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ChangeStatusRequest)) {
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ChangeStatusRequest changeStatusRequest = (ChangeStatusRequest) other;
        if (Intrinsics.areEqual(this.orderId, changeStatusRequest.orderId)) {
            return this.status == changeStatusRequest.status && Intrinsics.areEqual(this.applicationId, changeStatusRequest.applicationId);
        }
        int i6 = IsEnabledMessage + 119;
        FlutterError = i6 % 128;
        return i6 % 2 == 0;
    }

    public final ChangeStatusRequest copy(@Json(name = "Id") String orderId, @Json(name = "Response") boolean status, @Json(name = MigrationConstants.V5.Lifecycle.APPLICATION_ID) String applicationId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(applicationId, "");
        ChangeStatusRequest changeStatusRequest = new ChangeStatusRequest(orderId, status, applicationId);
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return changeStatusRequest;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.applicationId;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.status;
        if (i3 != 0) {
            int i4 = 84 / 0;
        }
        return z;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.orderId;
        int i4 = i2 + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return str;
    }

    public static /* synthetic */ ChangeStatusRequest copy$default(ChangeStatusRequest changeStatusRequest, String str, boolean z, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 19;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = changeStatusRequest.orderId;
                obj2.hashCode();
                throw null;
            }
            str = changeStatusRequest.orderId;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                boolean z2 = changeStatusRequest.status;
                obj2.hashCode();
                throw null;
            }
            z = changeStatusRequest.status;
        }
        if ((i & 4) != 0) {
            str2 = changeStatusRequest.applicationId;
        }
        ChangeStatusRequest changeStatusRequestCopy = changeStatusRequest.copy(str, z, str2);
        int i5 = IsEnabledMessage + 35;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return changeStatusRequestCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
