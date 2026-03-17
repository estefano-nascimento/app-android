package br.com.xpinc.stock.exchange.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "typeChannel", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "state", "<init>", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;)V", "component1", "()Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "component2", "()Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "copy", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;)Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "getTypeChannel", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockConnectionStateResult {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final StockConnectionState state;
    private final StockTypeChannel typeChannel;

    public StockConnectionStateResult(StockTypeChannel stockTypeChannel, StockConnectionState stockConnectionState) {
        Intrinsics.checkNotNullParameter(stockTypeChannel, "");
        Intrinsics.checkNotNullParameter(stockConnectionState, "");
        this.typeChannel = stockTypeChannel;
        this.state = stockConnectionState;
    }

    public final String toString() {
        int i = 2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        StockConnectionState stockConnectionState = this.state;
        StringBuilder sb = new StringBuilder("StockConnectionStateResult(typeChannel=");
        sb.append(stockTypeChannel);
        sb.append(", state=");
        sb.append(stockConnectionState);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.typeChannel.hashCode();
        return i3 != 0 ? (iHashCode >>> 125) % this.state.hashCode() : (iHashCode * 31) + this.state.hashCode();
    }

    public final StockTypeChannel getTypeChannel() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return stockTypeChannel;
    }

    public final StockConnectionState getState() {
        StockConnectionState stockConnectionState;
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            stockConnectionState = this.state;
            int i4 = 84 / 0;
        } else {
            stockConnectionState = this.state;
        }
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return stockConnectionState;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockConnectionStateResult)) {
            return false;
        }
        StockConnectionStateResult stockConnectionStateResult = (StockConnectionStateResult) other;
        if (this.typeChannel != stockConnectionStateResult.typeChannel) {
            return false;
        }
        if (Intrinsics.areEqual(this.state, stockConnectionStateResult.state)) {
            return true;
        }
        int i4 = FlutterError + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final StockConnectionStateResult copy(StockTypeChannel typeChannel, StockConnectionState state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(state, "");
        StockConnectionStateResult stockConnectionStateResult = new StockConnectionStateResult(typeChannel, state);
        int i2 = ColorUtils + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return stockConnectionStateResult;
    }

    public final StockConnectionState component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockConnectionState stockConnectionState = this.state;
        int i5 = i3 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockConnectionState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTypeChannel component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        int i5 = i3 + 83;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return stockTypeChannel;
    }

    public static /* synthetic */ StockConnectionStateResult copy$default(StockConnectionStateResult stockConnectionStateResult, StockTypeChannel stockTypeChannel, StockConnectionState stockConnectionState, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            stockTypeChannel = stockConnectionStateResult.typeChannel;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 7;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            stockConnectionState = stockConnectionStateResult.state;
        }
        StockConnectionStateResult stockConnectionStateResultCopy = stockConnectionStateResult.copy(stockTypeChannel, stockConnectionState);
        int i5 = ColorUtils + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 62 / 0;
        }
        return stockConnectionStateResultCopy;
    }
}
