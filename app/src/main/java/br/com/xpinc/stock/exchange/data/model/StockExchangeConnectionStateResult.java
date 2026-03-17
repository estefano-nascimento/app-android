package br.com.xpinc.stock.exchange.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "typeChannel", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "state", "<init>", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;)V", "component1", "()Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "component2", "()Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "copy", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;)Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "getTypeChannel", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockExchangeConnectionStateResult {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final StockExchangeConnectionState state;
    private final StockTypeChannel typeChannel;

    public StockExchangeConnectionStateResult(StockTypeChannel stockTypeChannel, StockExchangeConnectionState stockExchangeConnectionState) {
        Intrinsics.checkNotNullParameter(stockTypeChannel, "");
        Intrinsics.checkNotNullParameter(stockExchangeConnectionState, "");
        this.typeChannel = stockTypeChannel;
        this.state = stockExchangeConnectionState;
    }

    public final String toString() {
        int i = 2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        StockExchangeConnectionState stockExchangeConnectionState = this.state;
        StringBuilder sb = new StringBuilder("StockExchangeConnectionStateResult(typeChannel=");
        sb.append(stockTypeChannel);
        sb.append(", state=");
        sb.append(stockExchangeConnectionState);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.typeChannel.hashCode() * 31) + this.state.hashCode();
        int i4 = ColorUtils + 117;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final StockTypeChannel getTypeChannel() {
        StockTypeChannel stockTypeChannel;
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            stockTypeChannel = this.typeChannel;
            int i4 = 69 / 0;
        } else {
            stockTypeChannel = this.typeChannel;
        }
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTypeChannel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockExchangeConnectionState getState() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        StockExchangeConnectionState stockExchangeConnectionState = this.state;
        int i4 = i3 + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return stockExchangeConnectionState;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockExchangeConnectionStateResult)) {
            return false;
        }
        StockExchangeConnectionStateResult stockExchangeConnectionStateResult = (StockExchangeConnectionStateResult) other;
        if (this.typeChannel != stockExchangeConnectionStateResult.typeChannel) {
            return false;
        }
        if (!Intrinsics.areEqual(this.state, stockExchangeConnectionStateResult.state)) {
            int i4 = IsEnabledMessage + 91;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final StockExchangeConnectionStateResult copy(StockTypeChannel typeChannel, StockExchangeConnectionState state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(state, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResult = new StockExchangeConnectionStateResult(typeChannel, state);
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return stockExchangeConnectionStateResult;
    }

    public final StockExchangeConnectionState component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockExchangeConnectionState stockExchangeConnectionState = this.state;
        int i5 = i3 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return stockExchangeConnectionState;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTypeChannel component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return stockTypeChannel;
    }

    public static /* synthetic */ StockExchangeConnectionStateResult copy$default(StockExchangeConnectionStateResult stockExchangeConnectionStateResult, StockTypeChannel stockTypeChannel, StockExchangeConnectionState stockExchangeConnectionState, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 69;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                StockTypeChannel stockTypeChannel2 = stockExchangeConnectionStateResult.typeChannel;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            stockTypeChannel = stockExchangeConnectionStateResult.typeChannel;
        }
        if ((i & 2) != 0) {
            stockExchangeConnectionState = stockExchangeConnectionStateResult.state;
            int i4 = IsEnabledMessage + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return stockExchangeConnectionStateResult.copy(stockTypeChannel, stockExchangeConnectionState);
    }
}
