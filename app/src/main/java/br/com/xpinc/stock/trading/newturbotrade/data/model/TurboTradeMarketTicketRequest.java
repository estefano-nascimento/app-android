package br.com.xpinc.stock.trading.newturbotrade.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeMarketTicketRequest;", "", "", "symbol", "platformId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeMarketTicketRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSymbol", "getPlatformId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TurboTradeMarketTicketRequest {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String platformId;
    private final String symbol;

    public TurboTradeMarketTicketRequest(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.symbol = str;
        this.platformId = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        String str2 = this.platformId;
        StringBuilder sb = new StringBuilder("TurboTradeMarketTicketRequest(symbol=");
        sb.append(str);
        sb.append(", platformId=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.symbol.hashCode();
        return i3 == 0 ? (iHashCode / 65) >> this.platformId.hashCode() : (iHashCode * 31) + this.platformId.hashCode();
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbol;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPlatformId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.platformId;
        int i5 = i2 + 37;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 9;
            FlutterError = i2 % 128;
            return i2 % 2 == 0;
        }
        if (!(other instanceof TurboTradeMarketTicketRequest)) {
            int i3 = ColorUtilsCompanion + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        TurboTradeMarketTicketRequest turboTradeMarketTicketRequest = (TurboTradeMarketTicketRequest) other;
        if (!Intrinsics.areEqual(this.symbol, turboTradeMarketTicketRequest.symbol)) {
            return false;
        }
        if (Intrinsics.areEqual(this.platformId, turboTradeMarketTicketRequest.platformId)) {
            return true;
        }
        int i5 = FlutterError + 109;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final TurboTradeMarketTicketRequest copy(String symbol, String platformId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(platformId, "");
        TurboTradeMarketTicketRequest turboTradeMarketTicketRequest = new TurboTradeMarketTicketRequest(symbol, platformId);
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return turboTradeMarketTicketRequest;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.platformId;
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.symbol;
            int i4 = 6 / 0;
        } else {
            str = this.symbol;
        }
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TurboTradeMarketTicketRequest copy$default(TurboTradeMarketTicketRequest turboTradeMarketTicketRequest, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 119;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            str = turboTradeMarketTicketRequest.symbol;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 45;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str3 = turboTradeMarketTicketRequest.platformId;
                throw null;
            }
            str2 = turboTradeMarketTicketRequest.platformId;
        }
        return turboTradeMarketTicketRequest.copy(str, str2);
    }
}
