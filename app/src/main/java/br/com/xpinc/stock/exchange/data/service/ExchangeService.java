package br.com.xpinc.stock.exchange.data.service;

import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.model.StockTypeChannel;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import rico.com.br.library.bull.socketsdk.data.model.SymbolSearch;
import rico.com.br.library.bull.socketsdk.data.model.TypeChannel;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bH&J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH&J&\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\bH&J\"\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH&J2\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u000eH&J*\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u000e0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e2\u0006\u0010\u0018\u001a\u00020\u0019H&J4\u0010\u001a\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r0\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u000eH&J\u001a\u0010\u001b\u001a\u00020\u00062\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u000eH&J\b\u0010\u001c\u001a\u00020\u0006H&J\b\u0010\u001d\u001a\u00020\u0006H&J$\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u000e0\u00112\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"H&J&\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u00032\u0006\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"H&J\u000e\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010)\u001a\u00020\u0006H&J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020,H&J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010.\u001a\u00020/H&J\u001c\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002010\u000e0\u00112\u0006\u00102\u001a\u00020\"H&J \u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\u00132\u0006\u00106\u001a\u000207H&J\u0010\u00108\u001a\u00020\u00062\u0006\u0010.\u001a\u000201H&J\u0010\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020;H&J\u0010\u0010<\u001a\u00020\u00062\u0006\u0010:\u001a\u00020=H&J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\bH&J0\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u000e0\u00032\u0006\u00104\u001a\u00020A2\u0006\u0010%\u001a\u00020\u00132\n\b\u0002\u0010B\u001a\u0004\u0018\u00010CH&J\u001c\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0\u000e0\u00112\u0006\u00104\u001a\u00020\"H&J\u000e\u0010F\u001a\b\u0012\u0004\u0012\u00020E0\bH&J\u000e\u0010G\u001a\b\u0012\u0004\u0012\u0002010\bH&J\u0016\u0010H\u001a\b\u0012\u0004\u0012\u00020J0I2\u0006\u0010+\u001a\u00020KH&J\u000e\u0010H\u001a\b\u0012\u0004\u0012\u00020L0IH&J\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020N0\u00112\u0006\u0010%\u001a\u00020\u0013H&J\u000e\u0010O\u001a\b\u0012\u0004\u0012\u00020N0\bH&J\u0018\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00192\u0006\u0010.\u001a\u000201H&J\u0016\u0010R\u001a\b\u0012\u0004\u0012\u00020S0\u00112\u0006\u0010T\u001a\u00020UH&J\u0010\u0010V\u001a\u00020L2\u0006\u0010W\u001a\u00020XH&J\u0010\u0010Y\u001a\u00020J2\u0006\u0010Z\u001a\u00020[H&J\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010W\u001a\b\u0012\u0004\u0012\u00020]0\u0003H&J\u0012\u0010^\u001a\u00020K2\b\u0010+\u001a\u0004\u0018\u00010,H&¨\u0006_"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/service/ExchangeService;", "", "connectQuote", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "disconnectQuote", "Lio/reactivex/Completable;", "registerTradesPublication", "Lio/reactivex/Flowable;", "Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "registerQuotePublication", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "registerBookingPublication", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "subscribeTrades", "Lio/reactivex/Maybe;", "list", "", "subscribeQuote", "securityListResponse", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "subscribeQuoteWithDetail", "subscribeQuotePosition", "", "subscribeBooking", "unsubscribe", "unsubscribeBooking", "unsubscribeQuoteAll", "searchStocks", "Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", FirebaseAnalytics.Param.TERM, PageLog.TYPE, "", "getGraphForPeriodicity", "Lrico/com/br/library/bull/socketsdk/data/model/Graph;", "stock", "periodicity", FirebaseAnalytics.Param.QUANTITY, "connectOrder", "disconnectOrder", "isConnected", "typeChannel", "Lrico/com/br/library/bull/socketsdk/data/model/TypeChannel;", "subscribeOrder", "order", "Lrico/com/br/library/bull/socketsdk/data/model/OrderRequest;", "getSubscribeOrder", "Lrico/com/br/library/bull/socketsdk/data/model/Order;", "customerCode", "cancelOrderRequest", "codUser", "orderId", "orderTicket", "Lrico/com/br/library/bull/socketsdk/data/model/OrderTicket;", "changeOrderRequest", "resetEverythingPosition", "operation", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reset;", "reversePosition", "Lrico/com/br/library/bull/socketsdk/data/model/OrderOperationRequest$Reverse;", "registerCustodyPublication", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "subscribeCustody", "", "typeTrade", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "subscribeLimits", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "registerPublicationLimits", "registrationOrderPublication", "listenConnectionEvents", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionState;", "Lbr/com/xpinc/stock/exchange/data/model/StockTypeChannel;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "subscribeRequiredWarranty", "Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "registerPublicationRequiredWarranty", "subscribePushConfirmation", "hasAcceptOrder", "subscribeGenioSimulate", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateResponse;", "genioSimulateRequest", "Lrico/com/br/library/bull/socketsdk/data/model/GenioSimulateRequest;", "parseToStockConnectionStateResult", "result", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionStateResult;", "parseConnectionState", "connectionState", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionState;", "parseToStockConnectionResult", "Lrico/com/br/library/bull/socketsdk/data/model/ConnectionResult;", "parseToStockTypeChannel", "exchange_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeService {
    Completable ColorUtils();

    boolean ColorUtils(TypeChannel typeChannel);

    Completable ColorUtilsCompanion();

    Maybe<List<Quote>> ColorUtilsCompanion(List<String> list, List<SecurityListResponse> list2);

    Observable<StockConnectionState> ColorUtilsCompanion(StockTypeChannel stockTypeChannel);

    Maybe<List<SymbolSearch>> FlutterError(String str, int i);

    Maybe<List<Quote>> FlutterError(List<String> list, boolean z);

    Single<StockConnectionResult> FlutterError();

    Single<List<Custody>> FlutterError(long j, String str, TradeModule tradeModule);

    Completable IsEnabledMessage(List<String> list);

    Observable<StockConnectionStateResult> IsEnabledMessage();

    Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> IsEnabledMessageCompanion(List<String> list);

    Single<StockConnectionResult> IsEnabledMessageCompanion();

    Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> Messages_gKt();

    Completable ToggleMessage();

    Flowable<Quote> ToggleMessageCompanion();

    Completable WakelockPlusApi();

    Flowable<Custody> WakelockPlusApiCompanion();

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        public static /* synthetic */ Single IsEnabledMessageCompanion(ExchangeService exchangeService, long j, String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 13;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Single<List<Custody>> singleFlutterError = exchangeService.FlutterError(j, str, null);
            if (i3 != 0) {
                int i4 = 14 / 0;
            }
            int i5 = ColorUtils + 47;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return singleFlutterError;
        }
    }
}
