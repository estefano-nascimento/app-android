package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockPositionAveragePriceResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Custody;
import br.com.xpinc.stock.exchange.domain.model.TradeModule;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00150\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0014H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u00150\u0014H&¢\u0006\u0004\b\u0016\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeOrderDataSource;", "", "", "FlutterError", "()Z", "Lio/reactivex/Completable;", "ColorUtilsCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "IsEnabledMessageCompanion", "()Lio/reactivex/Observable;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Custody;", "WakelockPlusApiCompanion", "()Lio/reactivex/Flowable;", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;", "p1", "Lio/reactivex/Single;", "", "IsEnabledMessage", "(Ljava/lang/String;Lbr/com/xpinc/stock/exchange/domain/model/TradeModule;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/StockPositionAveragePriceResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeOrderDataSource {
    Single<ConnectionResult> ColorUtils();

    Completable ColorUtilsCompanion();

    boolean FlutterError();

    Single<List<StockPositionAveragePriceResponse>> IsEnabledMessage();

    Single<List<Custody>> IsEnabledMessage(String p0, TradeModule p1);

    Observable<StockExchangeConnectionState> IsEnabledMessageCompanion();

    Flowable<Custody> WakelockPlusApiCompanion();
}
