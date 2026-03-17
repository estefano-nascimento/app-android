package br.com.xpinc.stock.trading.order.data;

import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderResponse;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderSseAuthResponse;
import br.com.xpinc.stock.trading.order.data.model.StockTradingOrderTermCountResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eJ\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004H'¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u00042\b\b\u0003\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderTermCountResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/trading/order/data/model/StockTradingOrderSseAuthResponse;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtilsCompanion;
    public static final String PLATFORM_ANDROID = "AXA";

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-trading-history-bff/v1/OrdersIntraday/external/sseauth")
    Single<Response<StockTradingOrderSseAuthResponse>> FlutterError(@Query(ColorUtils = "platform") String p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-trading-history-bff/v1/TermContracts/external/count")
    Single<StockTradingOrderTermCountResponse> IsEnabledMessage();

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-trading-history-bff/v1/OrdersIntraday/external/orders")
    Single<StockTradingOrderResponse> IsEnabledMessageCompanion(@Query(ColorUtils = "platform") String p0);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        public static /* synthetic */ Single IsEnabledMessageCompanion$default(StockTradingOrderService stockTradingOrderService, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOrders");
            }
            int i5 = i3 + 87;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            if ((i & 1) != 0) {
                str = "AXA";
                int i8 = i6 + 93;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 2 % 4;
                }
            }
            return stockTradingOrderService.IsEnabledMessageCompanion(str);
        }

        public static /* synthetic */ Single FlutterError$default(StockTradingOrderService stockTradingOrderService, String str, int i, Object obj) {
            int i2 = 2 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sseAuth");
            }
            int i3 = FlutterError + 103;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i4 + 53;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                str = "AXA";
            }
            return stockTradingOrderService.FlutterError(str);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/order/data/StockTradingOrderService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        static {
            int i = IsEnabledMessage + 19;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }
}
