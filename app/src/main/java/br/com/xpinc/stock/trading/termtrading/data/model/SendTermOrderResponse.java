package br.com.xpinc.stock.trading.termtrading.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderResponse;", "", "", "requestId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getRequestId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SendTermOrderResponse {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String requestId;

    public SendTermOrderResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.requestId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.requestId;
        StringBuilder sb = new StringBuilder("SendTermOrderResponse(requestId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.requestId.hashCode();
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return iHashCode;
    }

    public final String getRequestId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.requestId;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof SendTermOrderResponse)) {
            return false;
        }
        if (Intrinsics.areEqual(this.requestId, ((SendTermOrderResponse) other).requestId)) {
            return true;
        }
        int i6 = ColorUtils + 23;
        int i7 = i6 % 128;
        IsEnabledMessage = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 89;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final SendTermOrderResponse copy(String requestId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(requestId, "");
        SendTermOrderResponse sendTermOrderResponse = new SendTermOrderResponse(requestId);
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 27 / 0;
        }
        return sendTermOrderResponse;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 103;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.requestId;
            int i4 = 25 / 0;
        } else {
            str = this.requestId;
        }
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SendTermOrderResponse copy$default(SendTermOrderResponse sendTermOrderResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = sendTermOrderResponse.requestId;
            int i6 = i3 + 35;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        return sendTermOrderResponse.copy(str);
    }
}
