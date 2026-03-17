package br.com.xpinc.stock.analysis.watchlistdetail.data.service;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006JW\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000e\u001a\u00020\fH'¢\u0006\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/service/WatchlistDetailService;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "p0", "p1", "p2", "p3", "", "p4", "p5", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistDetailService {
    @GET(ColorUtilsCompanion = "mobile-center/v1/watchlists/filters")
    Single<List<WatchlistDetailPeriodicityResponse>> IsEnabledMessage();

    @GET
    Single<Response<CandleHistoryResponse>> IsEnabledMessageCompanion(@Url String p0, @Query(ColorUtils = "Stock") String p1, @Query(ColorUtils = "StartDate") String p2, @Query(ColorUtils = "EndDate") String p3, @Query(ColorUtils = "Interval") int p4, @Query(ColorUtils = "Periodicity") int p5);
}
