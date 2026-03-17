package br.com.xpinc.stock.trading.order.data.sse;

import br.com.xpinc.commons.shared.sse.model.ConnectionInfoResponse;
import br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderItemResponse;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderPushItemResponse;
import br.com.xpinc.stock.trading.order.data.sse.model.StockTradingOrdersSse;
import com.squareup.moshi.Moshi;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u0006\u0010\u0003\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/SseMoshiMessageProcessor;", "Lbr/com/xpinc/mobile/commons/network/sse/processor/SSEMessageProcessor;", "Lcom/squareup/moshi/Moshi;", "p0", "<init>", "(Lcom/squareup/moshi/Moshi;)V", "T", "", "p1", "Ljava/lang/reflect/Type;", "p2", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "Lcom/squareup/moshi/Moshi;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SseMoshiMessageProcessor implements SSEMessageProcessor {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Moshi IsEnabledMessage;

    public SseMoshiMessageProcessor(Moshi moshi) {
        Intrinsics.checkNotNullParameter(moshi, "");
        this.IsEnabledMessage = moshi;
    }

    @Override // br.com.xpinc.mobile.commons.network.sse.processor.SSEMessageProcessor
    public final <T> T IsEnabledMessage(String p0, String p1, Type p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        int iHashCode = p1.hashCode();
        if (iHashCode != -1924903163) {
            int i2 = FlutterError;
            int i3 = i2 + 113;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (iHashCode != 2499386) {
                if (iHashCode == 267879628) {
                    int i4 = i2 + 71;
                    ColorUtilsCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    if (p1.equals(ConnectionInfoResponse.RESPONSE_SSE_KEY)) {
                        return (T) new StockTradingOrdersSse(p1, this.IsEnabledMessage.adapter((Class) ConnectionInfoResponse.class).fromJson(p0), 0L, 4, null);
                    }
                }
            } else if (p1.equals(StockTradingOrderPushItemResponse.RESPONSE_SSE_KEY)) {
                T t = (T) new StockTradingOrdersSse(p1, this.IsEnabledMessage.adapter((Class) StockTradingOrderPushItemResponse.class).fromJson(p0), 0L, 4, null);
                int i6 = ColorUtilsCompanion + 51;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                return t;
            }
        } else if (p1.equals(StockTradingOrderItemResponse.RESPONSE_SSE_KEY)) {
            return (T) new StockTradingOrdersSse(p1, this.IsEnabledMessage.adapter((Class) StockTradingOrderItemResponse.class).fromJson(p0), 0L, 4, null);
        }
        return (T) new StockTradingOrdersSse(p1, p0, 0L, 4, null);
    }
}
