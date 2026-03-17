package br.com.xpinc.stock.analysis.watchlist.rename.data.service;

import br.com.xpinc.stock.analysis.watchlist.rename.data.model.RenameWatchlistRequest;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/rename/data/service/RenameWatchlistService;", "", "", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/model/RenameWatchlistRequest;", "p1", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "IsEnabledMessage", "(Ljava/lang/String;Lbr/com/xpinc/stock/analysis/watchlist/rename/data/model/RenameWatchlistRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface RenameWatchlistService {
    @PUT(FlutterError = "mobile-center/v1/watchlists/{watchlistCode}")
    Single<Response<Watchlist>> IsEnabledMessage(@Path(IsEnabledMessageCompanion = "watchlistCode") String p0, @Body RenameWatchlistRequest p1);
}
