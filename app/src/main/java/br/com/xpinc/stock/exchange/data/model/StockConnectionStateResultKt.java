package br.com.xpinc.stock.exchange.data.model;

import br.com.xpinc.stock.exchange.domain.mapper.ConnectStateMapperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.ConnectionStateResult;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "toConnectionStateResult", "(Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;)Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockConnectionStateResultKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final ConnectionStateResult toConnectionStateResult(StockConnectionStateResult stockConnectionStateResult) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockConnectionStateResult, "");
        ConnectionStateResult connectionStateResult = new ConnectionStateResult(StockTypeChannelKt.toTypeChannel(stockConnectionStateResult.getTypeChannel()), ConnectStateMapperKt.FlutterError(stockConnectionStateResult.getState()));
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return connectionStateResult;
    }
}
