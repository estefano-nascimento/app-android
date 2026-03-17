package br.com.xpinc.stock.exchange.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionStateResult;", "", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "typeChannel", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "state", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;)V", "component1", "()Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "component2", "()Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "copy", "(Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;)Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionStateResult;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "getTypeChannel", "Lbr/com/xpinc/stock/exchange/domain/model/ExchangeConnectionState;", "getState"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ExchangeConnectionStateResult {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final ExchangeConnectionState state;
    private final TypeChannel typeChannel;

    public ExchangeConnectionStateResult(TypeChannel typeChannel, ExchangeConnectionState exchangeConnectionState) {
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(exchangeConnectionState, "");
        this.typeChannel = typeChannel;
        this.state = exchangeConnectionState;
    }

    public final String toString() {
        int i = 2 % 2;
        TypeChannel typeChannel = this.typeChannel;
        ExchangeConnectionState exchangeConnectionState = this.state;
        StringBuilder sb = new StringBuilder("ExchangeConnectionStateResult(typeChannel=");
        sb.append(typeChannel);
        sb.append(", state=");
        sb.append(exchangeConnectionState);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.typeChannel.hashCode();
        return i3 == 0 ? (iHashCode >>> 67) >>> this.state.hashCode() : (iHashCode * 31) + this.state.hashCode();
    }

    public final TypeChannel getTypeChannel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TypeChannel typeChannel = this.typeChannel;
        int i5 = i2 + 113;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return typeChannel;
    }

    public final ExchangeConnectionState getState() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.state;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExchangeConnectionStateResult)) {
            int i4 = i2 + 1;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        ExchangeConnectionStateResult exchangeConnectionStateResult = (ExchangeConnectionStateResult) other;
        if (this.typeChannel == exchangeConnectionStateResult.typeChannel) {
            return Intrinsics.areEqual(this.state, exchangeConnectionStateResult.state);
        }
        int i6 = i2 + 75;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ExchangeConnectionStateResult copy(TypeChannel typeChannel, ExchangeConnectionState state) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(typeChannel, "");
        Intrinsics.checkNotNullParameter(state, "");
        ExchangeConnectionStateResult exchangeConnectionStateResult = new ExchangeConnectionStateResult(typeChannel, state);
        int i2 = IsEnabledMessage + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return exchangeConnectionStateResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ExchangeConnectionState component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ExchangeConnectionState exchangeConnectionState = this.state;
        int i5 = i2 + 111;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return exchangeConnectionState;
    }

    public final TypeChannel component1() {
        TypeChannel typeChannel;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            typeChannel = this.typeChannel;
            int i4 = 19 / 0;
        } else {
            typeChannel = this.typeChannel;
        }
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return typeChannel;
    }

    public static /* synthetic */ ExchangeConnectionStateResult copy$default(ExchangeConnectionStateResult exchangeConnectionStateResult, TypeChannel typeChannel, ExchangeConnectionState exchangeConnectionState, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 19;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            int i5 = i4 + 59;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            typeChannel = exchangeConnectionStateResult.typeChannel;
            if (i6 == 0) {
                int i7 = 93 / 0;
            }
        }
        if ((i & 2) != 0) {
            int i8 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                ExchangeConnectionState exchangeConnectionState2 = exchangeConnectionStateResult.state;
                throw null;
            }
            exchangeConnectionState = exchangeConnectionStateResult.state;
        }
        return exchangeConnectionStateResult.copy(typeChannel, exchangeConnectionState);
    }
}
