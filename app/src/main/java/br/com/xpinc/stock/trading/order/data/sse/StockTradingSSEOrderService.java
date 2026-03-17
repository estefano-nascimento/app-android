package br.com.xpinc.stock.trading.order.data.sse;

import br.com.xpinc.stock.trading.order.data.sse.model.StockTradingOrdersSse;
import io.reactivex.Flowable;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Streaming;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ%\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService;", "", "", "p0", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/data/sse/model/StockTradingOrdersSse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Flowable;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingSSEOrderService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;

    @Streaming
    @GET
    Flowable<StockTradingOrdersSse<Object>> IsEnabledMessageCompanion(@Url String p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/sse/StockTradingSSEOrderService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion FlutterError = new Companion();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 57;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }
}
