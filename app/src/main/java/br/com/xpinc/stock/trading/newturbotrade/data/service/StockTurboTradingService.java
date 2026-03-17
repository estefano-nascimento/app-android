package br.com.xpinc.stock.trading.newturbotrade.data.service;

import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeMarketTicketRequest;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderRequest;
import br.com.xpinc.stock.trading.newturbotrade.data.model.TurboTradeOrderResponse;
import io.reactivex.Completable;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u0007\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/newturbotrade/data/service/StockTurboTradingService;", "", "Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderResponse;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeOrderRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeMarketTicketRequest;", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/newturbotrade/data/model/TurboTradeMarketTicketRequest;)Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTurboTradingService {
    @POST(ColorUtilsCompanion = "XPInc-Mobile-RV-Trading-BFF/v1/MarketTicket/external/CloseMarketTicket")
    Completable ColorUtilsCompanion(@Body TurboTradeMarketTicketRequest p0);

    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-trading-bff/v1/LimitTicket/external/TurboLimitTicket")
    Single<Response<TurboTradeOrderResponse>> ColorUtilsCompanion(@Body TurboTradeOrderRequest p0);

    @POST(ColorUtilsCompanion = "XPInc-Mobile-RV-Trading-BFF/v1/MarketTicket/external/InvertMarketTicket")
    Completable IsEnabledMessage(@Body TurboTradeMarketTicketRequest p0);
}
