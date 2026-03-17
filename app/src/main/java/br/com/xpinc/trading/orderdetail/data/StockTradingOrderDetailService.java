package br.com.xpinc.trading.orderdetail.data;

import br.com.xpinc.trading.orderdetail.data.model.QuoteDetailResponse;
import br.com.xpinc.trading.orderdetail.data.model.QuoteInfoResponse;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailCancelOrderRequest;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailEditOrderRequest;
import br.com.xpinc.trading.orderdetail.data.model.StockTradingOrderDetailResendOrderRequest;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import okhttp3.ResponseBody;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00042\u000e\b\u0001\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH'¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00110\u00042\u000e\b\u0001\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH'¢\u0006\u0004\b\n\u0010\u0014"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;", "", "Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailCancelOrderRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "ColorUtils", "(Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailCancelOrderRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailResendOrderRequest;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailResendOrderRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailEditOrderRequest;", "IsEnabledMessage", "(Lbr/com/xpinc/trading/orderdetail/data/model/StockTradingOrderDetailEditOrderRequest;)Lio/reactivex/Single;", "", "", "", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteDetailResponse;", "ColorUtilsCompanion", "([Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/trading/orderdetail/data/model/QuoteInfoResponse;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderDetailService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.IsEnabledMessageCompanion;

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/Trading/external/orders/cancel")
    Single<Response<ResponseBody>> ColorUtils(@Body StockTradingOrderDetailCancelOrderRequest p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "/analysis/v1/api/securitylist/symbols")
    Single<List<QuoteDetailResponse>> ColorUtilsCompanion(@Query(ColorUtils = "Symbol") String[] p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @PUT(FlutterError = "xpinc-mobile-rv-trading-bff/v1/LimitTicket/external/ReplaceLimitTicket")
    Single<Response<ResponseBody>> IsEnabledMessage(@Body StockTradingOrderDetailEditOrderRequest p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/LimitTicket/external/ResendLimitTicket")
    Single<Response<ResponseBody>> IsEnabledMessageCompanion(@Body StockTradingOrderDetailResendOrderRequest p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "/analysis/v1/api/quote/symbols")
    Single<List<QuoteInfoResponse>> IsEnabledMessageCompanion(@Query(ColorUtils = "Symbol") String[] p0);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        static final /* synthetic */ Companion IsEnabledMessageCompanion = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtilsCompanion + 47;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }
}
