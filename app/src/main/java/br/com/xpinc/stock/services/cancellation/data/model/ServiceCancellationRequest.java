package br.com.xpinc.stock.services.cancellation.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/ServiceCancellationRequest;", "", "", "reasonId", "", "description", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lbr/com/xpinc/stock/services/cancellation/data/model/ServiceCancellationRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getReasonId", "Ljava/lang/String;", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ServiceCancellationRequest {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final int reasonId;

    public ServiceCancellationRequest(int i, String str) {
        this.reasonId = i;
        this.description = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ServiceCancellationRequest(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 13;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 44 / 0;
            }
            int i5 = 2 % 2;
            str = null;
        }
        this(i, str);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.reasonId;
        String str = this.description;
        StringBuilder sb = new StringBuilder("ServiceCancellationRequest(reasonId=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = this.reasonId;
        String str = this.description;
        if (str == null) {
            int i3 = ColorUtilsCompanion + 67;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            int i6 = i4 + 29;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (i2 * 31) + iHashCode;
    }

    public final int getReasonId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.reasonId;
        if (i3 != 0) {
            int i5 = 50 / 0;
        }
        return i4;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 123;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ServiceCancellationRequest)) {
            return false;
        }
        ServiceCancellationRequest serviceCancellationRequest = (ServiceCancellationRequest) other;
        if (this.reasonId != serviceCancellationRequest.reasonId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, serviceCancellationRequest.description)) {
            int i4 = ColorUtilsCompanion + 5;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 != 0;
        }
        int i5 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 70 / 0;
        }
        return true;
    }

    public final ServiceCancellationRequest copy(int reasonId, String description) {
        int i = 2 % 2;
        ServiceCancellationRequest serviceCancellationRequest = new ServiceCancellationRequest(reasonId, description);
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return serviceCancellationRequest;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.reasonId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ServiceCancellationRequest copy$default(ServiceCancellationRequest serviceCancellationRequest, int i, String str, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = ColorUtilsCompanion + 125;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = serviceCancellationRequest.reasonId;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessage + 125;
            int i7 = i6 % 128;
            ColorUtilsCompanion = i7;
            int i8 = i6 % 2;
            str = serviceCancellationRequest.description;
            int i9 = i7 + 101;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
        }
        return serviceCancellationRequest.copy(i, str);
    }
}
