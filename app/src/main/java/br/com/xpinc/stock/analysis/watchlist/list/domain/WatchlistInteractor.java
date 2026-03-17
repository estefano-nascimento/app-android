package br.com.xpinc.stock.analysis.watchlist.list.domain;

import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistModel;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.commonsui.onboarding.presentation.model.StockOnboardingItems;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionState;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H&¢\u0006\u0004\b\f\u0010\u0013J\u000f\u0010\u0006\u001a\u00020\u0014H&¢\u0006\u0004\b\u0006\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0014H&¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0014H&¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\t\u001a\u00020\u0019H&¢\u0006\u0004\b\t\u0010\u001aJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00140\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\nJ\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\t\u0010\u001eJ)\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&¢\u0006\u0004\b\t\u0010!J)\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&¢\u0006\u0004\b\u001c\u0010!J#\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00042\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\u0016\u0010\"J%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u000b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001fH&¢\u0006\u0004\b\u0006\u0010$J#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u001f0\b2\u0006\u0010\u0003\u001a\u00020\u000bH&¢\u0006\u0004\b\u0006\u0010&J)\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020%0\u001fH&¢\u0006\u0004\b\u0006\u0010'J+\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u00042\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001fH&¢\u0006\u0004\b\f\u0010!J\u000f\u0010(\u001a\u00020\u0014H&¢\u0006\u0004\b(\u0010\u0015J\u000f\u0010\u001c\u001a\u00020)H&¢\u0006\u0004\b\u001c\u0010*J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0004H&¢\u0006\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "p0", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Flowable;", "Lio/reactivex/Single;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lio/reactivex/Completable;", "Messages_gKt", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionState;", "()Lio/reactivex/Observable;", "", "()Z", "IsEnabledMessage", "WakelockPlusApiCompanion", "WakelockPlusApi", "", "()V", "Lio/reactivex/Maybe;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;)Lio/reactivex/Maybe;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "(Ljava/util/List;)Lio/reactivex/Flowable;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lio/reactivex/Flowable;", "p1", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistModel;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "(Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;)Lio/reactivex/Single;", "(Ljava/util/List;)Lio/reactivex/Single;", "ToggleMessage", "Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "()Lbr/com/xpinc/stock/commonsui/onboarding/presentation/model/StockOnboardingItems;", "ToggleMessageCompanion", "()Lio/reactivex/Flowable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistInteractor {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    StockOnboardingItems ColorUtils();

    Flowable<List<Quote>> ColorUtils(List<Quote> p0);

    Maybe<Watchlist> ColorUtils(WatchlistVO p0);

    WatchlistModel ColorUtilsCompanion(Watchlist p0);

    Flowable<List<Quote>> ColorUtilsCompanion(List<Quote> p0);

    Single<WatchlistVO> ColorUtilsCompanion(WatchlistVO p0);

    void ColorUtilsCompanion();

    WatchlistVO FlutterError(Watchlist p0);

    Flowable<List<Quote>> FlutterError(List<SecurityListResponse> p0);

    Observable<StockExchangeConnectionState> FlutterError();

    Single<Boolean> FlutterError(WatchlistVO p0);

    Flowable<List<Quote>> IsEnabledMessage(Watchlist p0);

    boolean IsEnabledMessage();

    WatchlistModel IsEnabledMessageCompanion(Watchlist p0, List<Quote> p1);

    Flowable<WatchlistModel> IsEnabledMessageCompanion(WatchlistVO p0);

    Single<List<SecurityListResponse>> IsEnabledMessageCompanion(Watchlist p0);

    Single<List<Quote>> IsEnabledMessageCompanion(List<SecurityListResponse> p0);

    boolean IsEnabledMessageCompanion();

    Completable Messages_gKt();

    boolean ToggleMessage();

    Flowable<Completable> ToggleMessageCompanion();

    boolean WakelockPlusApi();

    boolean WakelockPlusApiCompanion();
}
