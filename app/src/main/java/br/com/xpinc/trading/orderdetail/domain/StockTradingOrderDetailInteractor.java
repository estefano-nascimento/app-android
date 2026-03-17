package br.com.xpinc.trading.orderdetail.domain;

import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailCancelDialog;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00022\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0004\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u0018J'\u0010\n\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\fH&¢\u0006\u0004\b\n\u0010\u001dJG\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\n\u0010\"JW\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\f2\u0006\u0010!\u001a\u00020#2\u0006\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0004\u0010&Ja\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010!\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020\f2\b\u0010'\u001a\u0004\u0018\u00010\fH&¢\u0006\u0004\b\u0004\u0010("}, d2 = {"Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "", "ColorUtils", "()Z", "", "p0", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Maybe;", "IsEnabledMessage", "()Lio/reactivex/Maybe;", "Lio/reactivex/Flowable;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;", "", "FlutterError", "()V", "WakelockPlusApiCompanion", "p1", "p2", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailCancelDialog;", "", "p3", "p4", "p5", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "", "p6", "p7", "(ILjava/lang/String;IILjava/lang/String;DLjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "p8", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;DILjava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockTradingOrderDetailInteractor {
    StockTradingOrderDetailCancelDialog ColorUtils(String p0, String p1, String p2);

    Single<Boolean> ColorUtils(String p0, String p1, int p2, int p3, String p4, String p5);

    boolean ColorUtils();

    Single<ConnectionResult> ColorUtilsCompanion();

    Single<Boolean> ColorUtilsCompanion(int p0, String p1, int p2, int p3, String p4, double p5, String p6, String p7);

    Single<Quote> ColorUtilsCompanion(String p0);

    Single<Boolean> ColorUtilsCompanion(String p0, String p1, int p2, int p3, String p4, double p5, int p6, String p7, String p8);

    void FlutterError();

    Maybe<Quote> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();

    Flowable<Quote> ToggleMessageCompanion();

    void WakelockPlusApiCompanion();
}
