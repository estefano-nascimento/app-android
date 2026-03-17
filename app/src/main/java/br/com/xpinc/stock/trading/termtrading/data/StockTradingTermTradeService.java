package br.com.xpinc.stock.trading.termtrading.data;

import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderRequest;
import br.com.xpinc.stock.trading.termtrading.data.model.SendTermOrderResponse;
import br.com.xpinc.stock.trading.termtrading.data.model.StockTradingTermTradeListResponse;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012JI\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\u0007\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService;", "", "", "p0", "", "p1", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xpinc/stock/trading/termtrading/data/model/StockTradingTermTradeListResponse;", "FlutterError", "(Ljava/lang/String;DDLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderRequest;", "Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderResponse;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/termtrading/data/model/SendTermOrderRequest;)Lio/reactivex/Single;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingTermTradeService {
    public static final String API_VERSION_HEADER = "X-Api-Version: v1";

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.FlutterError;
    public static final String PLATAFORM_ID = "AXA";

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/TermTicket/external/assetTerms")
    Single<Response<List<StockTradingTermTradeListResponse>>> FlutterError(@Query(ColorUtils = "symbol") String p0, @Query(ColorUtils = "unitPrice") double p1, @Query(ColorUtils = FirebaseAnalytics.Param.QUANTITY) double p2, @Query(ColorUtils = "platform") String p3);

    @Headers(FlutterError = {"X-Api-Version: v1"})
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/TermTicket/external/send")
    Single<Response<SendTermOrderResponse>> IsEnabledMessage(@Body SendTermOrderRequest p0);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if ((r14 & 17) == 0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
        
            if ((r14 & 8) == 0) goto L16;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        
            r13 = "AXA";
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0034, code lost:
        
            return r7.FlutterError(r8, r9, r11, r13);
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
        
            throw new java.lang.UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTerms");
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
        
            if (r15 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
        
            if (r15 == null) goto L8;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        
            r2 = r2 + 59;
            br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService.DefaultImpls.FlutterError = r2 % 128;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001e, code lost:
        
            if ((r2 % 2) != 0) goto L13;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static /* synthetic */ io.reactivex.Single FlutterError$default(br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService r7, java.lang.String r8, double r9, double r11, java.lang.String r13, int r14, java.lang.Object r15) {
            /*
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService.DefaultImpls.FlutterError
                int r1 = r1 + 5
                int r2 = r1 % 128
                br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService.DefaultImpls.ColorUtilsCompanion = r2
                int r1 = r1 % r0
                if (r1 == 0) goto L15
                r1 = 67
                int r1 = r1 / 0
                if (r15 != 0) goto L35
                goto L17
            L15:
                if (r15 != 0) goto L35
            L17:
                int r2 = r2 + 59
                int r15 = r2 % 128
                br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService.DefaultImpls.FlutterError = r15
                int r2 = r2 % r0
                if (r2 != 0) goto L25
                r14 = r14 & 17
                if (r14 == 0) goto L2b
                goto L29
            L25:
                r14 = r14 & 8
                if (r14 == 0) goto L2b
            L29:
                java.lang.String r13 = "AXA"
            L2b:
                r6 = r13
                r0 = r7
                r1 = r8
                r2 = r9
                r4 = r11
                io.reactivex.Single r7 = r0.FlutterError(r1, r2, r4, r6)
                return r7
            L35:
                java.lang.UnsupportedOperationException r7 = new java.lang.UnsupportedOperationException
                java.lang.String r8 = "Super calls with default arguments not supported in this target, function: getTerms"
                r7.<init>(r8)
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService.DefaultImpls.FlutterError$default(br.com.xpinc.stock.trading.termtrading.data.StockTradingTermTradeService, java.lang.String, double, double, java.lang.String, int, java.lang.Object):io.reactivex.Single");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/data/StockTradingTermTradeService$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        static final /* synthetic */ Companion FlutterError = new Companion();
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 105;
            ColorUtilsCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
