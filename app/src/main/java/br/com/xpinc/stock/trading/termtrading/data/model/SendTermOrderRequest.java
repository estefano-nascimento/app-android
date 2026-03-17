package br.com.xpinc.stock.trading.termtrading.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderRequest;", "", "", "funderConditionId", "", FirebaseAnalytics.Param.QUANTITY, "unitPrice", "", "platform", "<init>", "(JDDLjava/lang/String;)V", "component1", "()J", "component2", "()D", "component3", "component4", "()Ljava/lang/String;", "copy", "(JDDLjava/lang/String;)Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getFunderConditionId", "D", "getQuantity", "getUnitPrice", "Ljava/lang/String;", "getPlatform"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SendTermOrderRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final long funderConditionId;
    private final String platform;
    private final double quantity;
    private final double unitPrice;

    public SendTermOrderRequest(long j, double d, double d2, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.funderConditionId = j;
        this.quantity = d;
        this.unitPrice = d2;
        this.platform = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SendTermOrderRequest(long j, double d, double d2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str2;
        if ((i & 8) != 0) {
            int i2 = ColorUtils + 67;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 11;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            str2 = "AXA";
        } else {
            str2 = str;
        }
        this(j, d, d2, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.funderConditionId;
        double d = this.quantity;
        double d2 = this.unitPrice;
        String str = this.platform;
        StringBuilder sb = new StringBuilder("SendTermOrderRequest(funderConditionId=");
        sb.append(j);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", unitPrice=");
        sb.append(d2);
        sb.append(", platform=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((UByte$$ExternalSyntheticBackport0.m(this.funderConditionId) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.unitPrice)) * 31) + this.platform.hashCode();
        int i4 = ColorUtils + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final double getUnitPrice() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.unitPrice;
        int i5 = i2 + 9;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return d;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.quantity;
        int i4 = i3 + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String getPlatform() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.platform;
            int i4 = 13 / 0;
        } else {
            str = this.platform;
        }
        int i5 = i2 + 73;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long getFunderConditionId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.funderConditionId;
        if (i4 == 0) {
            int i5 = 34 / 0;
        }
        int i6 = i3 + 3;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 4 / 0;
        }
        return j;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils;
            int i3 = i2 + 17;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 97;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof SendTermOrderRequest)) {
            return false;
        }
        SendTermOrderRequest sendTermOrderRequest = (SendTermOrderRequest) other;
        if (this.funderConditionId != sendTermOrderRequest.funderConditionId) {
            return false;
        }
        if (Double.compare(this.quantity, sendTermOrderRequest.quantity) != 0) {
            int i7 = ColorUtils + 125;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        Object obj = null;
        if (Double.compare(this.unitPrice, sendTermOrderRequest.unitPrice) == 0) {
            if (!(!Intrinsics.areEqual(this.platform, sendTermOrderRequest.platform))) {
                return true;
            }
            int i9 = IsEnabledMessage + 65;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        int i10 = IsEnabledMessage + 83;
        int i11 = i10 % 128;
        ColorUtils = i11;
        int i12 = i10 % 2;
        int i13 = i11 + 115;
        IsEnabledMessage = i13 % 128;
        if (i13 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final SendTermOrderRequest copy(long funderConditionId, double quantity, double unitPrice, String platform) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(platform, "");
        SendTermOrderRequest sendTermOrderRequest = new SendTermOrderRequest(funderConditionId, quantity, unitPrice, platform);
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return sendTermOrderRequest;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.platform;
        int i5 = i2 + 45;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.unitPrice;
        }
        int i3 = 65 / 0;
        return this.unitPrice;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        double d = this.quantity;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        long j = this.funderConditionId;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 81 / 0;
        }
        return j;
    }

    public static /* synthetic */ SendTermOrderRequest copy$default(SendTermOrderRequest sendTermOrderRequest, long j, double d, double d2, String str, int i, Object obj) {
        double d3;
        String str2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        long j2 = (i & 1) != 0 ? sendTermOrderRequest.funderConditionId : j;
        double d4 = (i & 2) != 0 ? sendTermOrderRequest.quantity : d;
        if ((i & 4) != 0) {
            int i6 = i3 + 33;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            d3 = sendTermOrderRequest.unitPrice;
        } else {
            d3 = d2;
        }
        if ((i & 8) != 0) {
            int i8 = IsEnabledMessage + 63;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = sendTermOrderRequest.platform;
        } else {
            str2 = str;
        }
        return sendTermOrderRequest.copy(j2, d4, d3, str2);
    }
}
