package br.com.xpinc.stock.trading.trade.domain;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.trading.settings.domain.model.StockTradingSettings;
import br.com.xpinc.stock.trading.trade.domain.model.StockTrade;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002H&¢\u0006\u0004\b\n\u0010\u0005J\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0002H&¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J#\u0010\u0018\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH&¢\u0006\u0004\b\u0018\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/trading/trade/domain/StockTradingInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/trade/domain/model/StockTrade;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Messages_gKt", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "ToggleMessage", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/trading/settings/domain/model/StockTradingSettings;", "ColorUtilsCompanion", "", "FlutterError", "()V", "WakelockPlusApi", "", "p0", "", "p1", "(Ljava/lang/Double;Ljava/lang/Integer;)D"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingInteractor {
    Single<ConnectionResult> ColorUtils();

    Single<StockTradingSettings> ColorUtilsCompanion();

    double FlutterError(Double p0, Integer p1);

    void FlutterError();

    Single<StockTrade> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();

    Flowable<StockTrade> Messages_gKt();

    boolean ToggleMessage();

    void WakelockPlusApi();

    Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion();
}
