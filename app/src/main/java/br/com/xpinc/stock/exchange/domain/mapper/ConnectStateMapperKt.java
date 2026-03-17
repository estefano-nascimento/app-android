package br.com.xpinc.stock.exchange.domain.mapper;

import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "ColorUtils", "(Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;)Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;)Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;)Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ConnectStateMapperKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public static final StockExchangeConnectionState ColorUtils(StockConnectionState stockConnectionState) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionState, "");
        if (stockConnectionState instanceof StockConnectionState.CONNECTED) {
            return new StockExchangeConnectionState.CONNECTED(((StockConnectionState.CONNECTED) stockConnectionState).getServerName());
        }
        if (stockConnectionState instanceof StockConnectionState.CONNECTING) {
            return StockExchangeConnectionState.CONNECTING.INSTANCE;
        }
        if (!(stockConnectionState instanceof StockConnectionState.DISCONNECTED)) {
            throw new NoWhenBranchMatchedException();
        }
        StockExchangeConnectionState.DISCONNECTED disconnected = StockExchangeConnectionState.DISCONNECTED.INSTANCE;
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return disconnected;
    }

    public static final StockExchangeConnectionStateResult IsEnabledMessage(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
        StockExchangeConnectionStateResult stockExchangeConnectionStateResult = new StockExchangeConnectionStateResult(stockConnectionStateResult.getTypeChannel(), ColorUtils(stockConnectionStateResult.getState()));
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 1 / 0;
        }
        return stockExchangeConnectionStateResult;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0031, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0034, code lost:
    
        if ((r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTING) == false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0036, code lost:
    
        r3 = br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.ColorUtils + 29;
        br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.IsEnabledMessageCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if ((r3 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0047, code lost:
    
        r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.CONNECTING.INSTANCE;
        r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if ((r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.DISCONNECTED) == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        r3 = br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.IsEnabledMessageCompanion + 61;
        br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.ColorUtils = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if ((r3 % 2) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0063, code lost:
    
        return rico.com.br.library.bull.socketsdk.data.model.ConnectionState.DISCONNECTED.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0064, code lost:
    
        r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.DISCONNECTED.INSTANCE;
        r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return new rico.com.br.library.bull.socketsdk.data.model.ConnectionState.CONNECTED(((br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED) r3).getServerName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return rico.com.br.library.bull.socketsdk.data.model.ConnectionState.CONNECTING.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if ((r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED) != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if ((r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final rico.com.br.library.bull.socketsdk.data.model.ConnectionState FlutterError(br.com.xpinc.stock.exchange.data.model.StockConnectionState r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.IsEnabledMessageCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED
            r2 = 19
            int r2 = r2 / 0
            if (r1 == 0) goto L31
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r1 = r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED
            if (r1 == 0) goto L31
        L23:
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState$CONNECTED r0 = new rico.com.br.library.bull.socketsdk.data.model.ConnectionState$CONNECTED
            br.com.xpinc.stock.exchange.data.model.StockConnectionState$CONNECTED r3 = (br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTED) r3
            java.lang.String r3 = r3.getServerName()
            r0.<init>(r3)
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState r0 = (rico.com.br.library.bull.socketsdk.data.model.ConnectionState) r0
            goto L63
        L31:
            boolean r1 = r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.CONNECTING
            r2 = 0
            if (r1 == 0) goto L4f
            int r3 = br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.ColorUtils
            int r3 = r3 + 29
            int r1 = r3 % 128
            br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.IsEnabledMessageCompanion = r1
            int r3 = r3 % r0
            if (r3 != 0) goto L47
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState$CONNECTING r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.CONNECTING.INSTANCE
            r0 = r3
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState r0 = (rico.com.br.library.bull.socketsdk.data.model.ConnectionState) r0
            goto L63
        L47:
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState$CONNECTING r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.CONNECTING.INSTANCE
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState r3 = (rico.com.br.library.bull.socketsdk.data.model.ConnectionState) r3
            r2.hashCode()
            throw r2
        L4f:
            boolean r3 = r3 instanceof br.com.xpinc.stock.exchange.data.model.StockConnectionState.DISCONNECTED
            if (r3 == 0) goto L6c
            int r3 = br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.IsEnabledMessageCompanion
            int r3 = r3 + 61
            int r1 = r3 % 128
            br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.ColorUtils = r1
            int r3 = r3 % r0
            if (r3 == 0) goto L64
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState$DISCONNECTED r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.DISCONNECTED.INSTANCE
            r0 = r3
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState r0 = (rico.com.br.library.bull.socketsdk.data.model.ConnectionState) r0
        L63:
            return r0
        L64:
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState$DISCONNECTED r3 = rico.com.br.library.bull.socketsdk.data.model.ConnectionState.DISCONNECTED.INSTANCE
            rico.com.br.library.bull.socketsdk.data.model.ConnectionState r3 = (rico.com.br.library.bull.socketsdk.data.model.ConnectionState) r3
            r2.hashCode()
            throw r2
        L6c:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt.FlutterError(br.com.xpinc.stock.exchange.data.model.StockConnectionState):rico.com.br.library.bull.socketsdk.data.model.ConnectionState");
    }
}
