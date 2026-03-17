package br.com.xpinc.stock.analysis.watchlist.list.data.service;

import br.com.xpinc.stock.analysis.watchlist.rename.data.model.RenameWatchlistRequest;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ+\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\n\u0010\tJ/\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\n\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/analysis/watchlist/rename/data/model/RenameWatchlistRequest;", "p1", "(Ljava/lang/String;Lbr/com/xpinc/stock/analysis/watchlist/rename/data/model/RenameWatchlistRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistService {
    @DELETE(ColorUtilsCompanion = "mobile-center/v1/watchlists/{code}")
    Single<Response<List<Watchlist>>> ColorUtils(@Path(IsEnabledMessageCompanion = "code") String p0);

    @PUT(FlutterError = "mobile-center/v1/watchlists/{watchlistCode}")
    Single<Response<Watchlist>> ColorUtils(@Path(IsEnabledMessageCompanion = "watchlistCode") String p0, @Body RenameWatchlistRequest p1);

    @GET(ColorUtilsCompanion = "mobile-center/v1/watchlists/{code}")
    Single<Response<List<Watchlist>>> IsEnabledMessageCompanion(@Path(IsEnabledMessageCompanion = "code") String p0);
}
