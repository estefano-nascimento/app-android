package br.com.xpinc.stock.exchange.domain;

import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH&¢\u0006\u0004\b\u000e\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/Exchange;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeListeners;", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "Messages_gKt", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "ToggleMessageCompanion", "()Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Exchange extends ExchangeListeners {
    Single<ConnectionResult> Messages_gKt();

    Completable ToggleMessage();

    Observable<StockExchangeConnectionState> ToggleMessageCompanion();

    Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanion();
}
