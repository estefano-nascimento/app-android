package br.com.xpinc.stock.exchange.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "toTypeChannel", "(Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;)Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class StockTypeChannelKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static final TypeChannel toTypeChannel(StockTypeChannel stockTypeChannel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTypeChannel, "");
        if (stockTypeChannel.getCode() != 0) {
            return TypeChannel.ORDER;
        }
        TypeChannel typeChannel = TypeChannel.QUOTE;
        int i4 = IsEnabledMessageCompanion + 35;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return typeChannel;
        }
        int i5 = 5 % 4;
        return typeChannel;
    }
}
