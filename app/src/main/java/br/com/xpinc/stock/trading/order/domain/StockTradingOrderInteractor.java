package br.com.xpinc.stock.trading.order.domain;

import br.com.xpinc.stock.trading.order.domain.model.StockTradingOrder;
import br.com.xpinc.stock.trading.order.presentation.model.OrderStateConnectionUIModel;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0002H&¢\u0006\u0004\b\r\u0010\u0005J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\t\u0010\u0010J\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/trading/order/domain/StockTradingOrderInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/trading/order/domain/model/StockTradingOrder;", "IsEnabledMessageCompanion", "()Lio/reactivex/Single;", "", "p0", "Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Completable;", "ColorUtils", "", "FlutterError", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/trading/order/presentation/model/OrderStateConnectionUIModel;", "()Lio/reactivex/Flowable;", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderInteractor {
    Completable ColorUtils();

    Completable ColorUtils(String p0);

    Single<Integer> FlutterError();

    Completable IsEnabledMessage(String p0);

    Flowable<OrderStateConnectionUIModel> IsEnabledMessage();

    Single<StockTradingOrder> IsEnabledMessageCompanion();
}
