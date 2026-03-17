package br.com.xpinc.stock.analysis.watchlist.create.data;

import br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateRequest;
import br.com.xpinc.stock.analysis.watchlist.create.data.model.WatchlistCreateResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;", "", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateRequest;", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateResponse;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockAnalysisWatchlistCreateService {
    @POST(ColorUtilsCompanion = "analysis/v1/watchlists")
    Single<Response<WatchlistCreateResponse>> ColorUtils(@Body WatchlistCreateRequest p0);
}
