package br.com.xpinc.stock.exchange.data.service;

import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.data.model.SymbolsSearch;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import io.reactivex.Maybe;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00030\f2\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\u000eJ+\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00030\u000f0\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;", "FlutterError", "()Lio/reactivex/Single;", "", "p0", "p1", "ColorUtilsCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/data/model/SymbolsSearch;", "(Ljava/lang/String;)Lio/reactivex/Maybe;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeBffService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-management-bff/v1/api/v1/rv/Positions/custody")
    Single<Response<List<StockCustodyResponse>>> ColorUtils(@Query(ColorUtils = "brand") String p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-management-bff/v1/api/v1/rv/Positions/symbol")
    Single<StockPositionAveragePriceResponse> ColorUtilsCompanion(@Query(ColorUtils = "symbol") String p0, @Query(ColorUtils = "brand") String p1);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "/analysis/v1/assets")
    Maybe<List<SymbolsSearch>> FlutterError(@Query(ColorUtils = "contains") String p0);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "rv/positions/yield")
    Single<List<StockPositionAveragePriceResponse>> FlutterError();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/service/ExchangeBffService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        static final /* synthetic */ Companion FlutterError = new Companion();

        private Companion() {
        }

        static {
            int i = ColorUtils + 125;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
