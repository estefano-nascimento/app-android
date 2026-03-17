package br.com.xpinc.stock.analysis.watchlistdetail.domain;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.ChartItem;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.InsightContent;
import br.com.xpinc.stock.analysis.watchlistdetail.domain.model.WatchlistDetail;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Observable;
import io.reactivex.Single;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J1\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u0006\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H&¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u0017J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H&¢\u0006\u0004\b\b\u0010\u0019J\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH&¢\u0006\u0004\b\u000e\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0004H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b \u0010!J\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00022\u0006\u0010\u0006\u001a\u00020\nH&¢\u0006\u0004\b\"\u0010#J#\u0010\"\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00030\u0002H&¢\u0006\u0004\b\"\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/WatchlistDetailInteractor;", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/InsightContent;", "p0", "Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;", "FlutterError", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "", "p1", "p2", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/ChartItem;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Messages_gKt", "()Lio/reactivex/Flowable;", "", "ColorUtilsCompanion", "()V", "ToggleMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetail;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "()Lio/reactivex/Single;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "()Lio/reactivex/Observable;", "ColorUtils", "()Z", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistDetailInteractor {
    boolean ColorUtils();

    void ColorUtilsCompanion();

    Single<ConnectionResult> FlutterError();

    Single<WatchlistDetail> FlutterError(Single<Pair<Boolean, InsightContent>> p0);

    Single<Pair<Boolean, InsightContent>> IsEnabledMessage();

    Single<String> IsEnabledMessage(String p0);

    Observable<StockExchangeConnectionState> IsEnabledMessageCompanion();

    Single<WatchlistDetail> IsEnabledMessageCompanion(WatchlistDetail p0);

    Single<ChartItem> IsEnabledMessageCompanion(String p0, String p1, String p2);

    Flowable<WatchlistDetail> Messages_gKt();

    Completable ToggleMessage();

    void ToggleMessageCompanion();
}
