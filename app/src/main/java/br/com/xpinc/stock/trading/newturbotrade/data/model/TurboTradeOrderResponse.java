package br.com.xpinc.stock.trading.newturbotrade.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderResponse;", "", "", "clOrderId", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getClOrderId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TurboTradeOrderResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String clOrderId;

    public TurboTradeOrderResponse(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.clOrderId = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.clOrderId;
        StringBuilder sb = new StringBuilder("TurboTradeOrderResponse(clOrderId=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.clOrderId.hashCode();
        int i4 = FlutterError + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getClOrderId() {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.clOrderId;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse) == true) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 67;
        br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.clOrderId, ((br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse) r6).clOrderId) == true) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse.IsEnabledMessageCompanion
            int r1 = r1 + 105
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse.FlutterError = r2
            int r1 = r1 % r0
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L16
            r1 = 11
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r4
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse
            if (r1 == r4) goto L25
            int r2 = r2 + 67
            int r6 = r2 % 128
            br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r3
        L25:
            br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse r6 = (br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse) r6
            java.lang.String r0 = r5.clOrderId
            java.lang.String r6 = r6.clOrderId
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == r4) goto L32
            return r3
        L32:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse.equals(java.lang.Object):boolean");
    }

    public final TurboTradeOrderResponse copy(String clOrderId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(clOrderId, "");
        TurboTradeOrderResponse turboTradeOrderResponse = new TurboTradeOrderResponse(clOrderId);
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return turboTradeOrderResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.clOrderId;
        int i5 = i3 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TurboTradeOrderResponse copy$default(TurboTradeOrderResponse turboTradeOrderResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 61;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = turboTradeOrderResponse.clOrderId;
        }
        TurboTradeOrderResponse turboTradeOrderResponseCopy = turboTradeOrderResponse.copy(str);
        int i5 = IsEnabledMessageCompanion + 125;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return turboTradeOrderResponseCopy;
    }
}
