package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.domain.ExchangeListeners;
import br.com.xpinc.stock.exchange.domain.model.Booking;
import br.com.xpinc.stock.exchange.domain.model.BookingTopPriceBuySell;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0003H&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H&¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u000e\u001a\u00020\u0014H&¢\u0006\u0004\b\u000e\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeBookingDataSource;", "Lbr/com/xpinc/stock/exchange/domain/ExchangeListeners;", "Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Booking;", "ColorUtils", "()Lio/reactivex/Flowable;", "", "p0", "Lio/reactivex/Maybe;", "IsEnabledMessageCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Single;", "", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/subjects/BehaviorSubject;", "Lbr/com/xpinc/stock/exchange/domain/model/BookingTopPriceBuySell;", "IsEnabledMessage", "()Lio/reactivex/subjects/BehaviorSubject;", "Lio/reactivex/Completable;", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeBookingDataSource extends ExchangeListeners {
    Flowable<List<Booking>> ColorUtils();

    Completable FlutterError();

    Single<Double> FlutterError(String p0);

    BehaviorSubject<BookingTopPriceBuySell> IsEnabledMessage();

    Maybe<List<Booking>> IsEnabledMessageCompanion(List<String> p0);
}
