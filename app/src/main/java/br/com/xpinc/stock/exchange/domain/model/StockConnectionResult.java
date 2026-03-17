package br.com.xpinc.stock.exchange.domain.model;

import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "typeChannel", "", "connected", "", "serverName", "<init>", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;ZLjava/lang/String;)V", "component1", "()Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "component2", "()Z", "component3", "()Ljava/lang/String;", "copy", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;ZLjava/lang/String;)Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "getTypeChannel", "Z", "getConnected", "Ljava/lang/String;", "getServerName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockConnectionResult {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final boolean connected;
    private final String serverName;
    private final StockTypeChannel typeChannel;

    public StockConnectionResult(StockTypeChannel stockTypeChannel, boolean z, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.typeChannel = stockTypeChannel;
        this.connected = z;
        this.serverName = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockConnectionResult(StockTypeChannel stockTypeChannel, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            stockTypeChannel = null;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 87;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str = "";
            int i4 = 2 % 2;
        }
        this(stockTypeChannel, z, str);
    }

    public final String toString() {
        int i = 2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        boolean z = this.connected;
        String str = this.serverName;
        StringBuilder sb = new StringBuilder("StockConnectionResult(typeChannel=");
        sb.append(stockTypeChannel);
        sb.append(", connected=");
        sb.append(z);
        sb.append(", serverName=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        StockTypeChannel stockTypeChannel = this.typeChannel;
        if (stockTypeChannel == null) {
            int i5 = i3 + 109;
            ColorUtils = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = stockTypeChannel.hashCode();
        }
        return (((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.connected)) * 31) + this.serverName.hashCode();
    }

    public final StockTypeChannel getTypeChannel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.typeChannel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getServerName() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.serverName;
            int i4 = 20 / 0;
        } else {
            str = this.serverName;
        }
        int i5 = i2 + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return str;
    }

    public final boolean getConnected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.connected;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockConnectionResult)) {
            int i7 = i2 + 123;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        StockConnectionResult stockConnectionResult = (StockConnectionResult) other;
        if (this.typeChannel != stockConnectionResult.typeChannel) {
            int i9 = i2 + 47;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                int i10 = 38 / 0;
            }
            return false;
        }
        if (this.connected != stockConnectionResult.connected) {
            return false;
        }
        if (Intrinsics.areEqual(this.serverName, stockConnectionResult.serverName)) {
            return true;
        }
        int i11 = IsEnabledMessage + 99;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final StockConnectionResult copy(StockTypeChannel typeChannel, boolean connected, String serverName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(serverName, "");
        StockConnectionResult stockConnectionResult = new StockConnectionResult(typeChannel, connected, serverName);
        int i2 = ColorUtils + 33;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockConnectionResult;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.serverName;
        int i4 = i2 + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.connected;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final StockTypeChannel component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        StockTypeChannel stockTypeChannel = this.typeChannel;
        int i4 = i3 + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return stockTypeChannel;
        }
        throw null;
    }

    public static /* synthetic */ StockConnectionResult copy$default(StockConnectionResult stockConnectionResult, StockTypeChannel stockTypeChannel, boolean z, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 61;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 57;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            stockTypeChannel = stockConnectionResult.typeChannel;
        }
        if ((i & 2) != 0) {
            z = stockConnectionResult.connected;
        }
        if ((i & 4) != 0) {
            str = stockConnectionResult.serverName;
        }
        return stockConnectionResult.copy(stockTypeChannel, z, str);
    }
}
