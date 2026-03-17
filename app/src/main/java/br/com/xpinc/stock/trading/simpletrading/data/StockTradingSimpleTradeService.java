package br.com.xpinc.stock.trading.simpletrading.data;

import br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderRequest;
import br.com.xpinc.stock.trading.simpletrading.data.model.SendOrderResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \t2\u00020\u0001:\u0001\tJ%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService;", "", "Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderResponse;", "FlutterError", "(Lbr/com/xpinc/stock/trading/simpletrading/data/model/SendOrderRequest;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingSimpleTradeService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/LimitTicket/external/SendLimitTicket")
    Single<Response<SendOrderResponse>> FlutterError(@Body SendOrderRequest p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/data/StockTradingSimpleTradeService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static int IsEnabledMessage;

        private Companion() {
        }

        static {
            int i = IsEnabledMessage + 103;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }
}
