package br.com.xpinc.stock.home.investment.data;

import br.com.xpinc.stock.home.investment.data.model.InvestmentListsResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/home/investment/data/InvestmentService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/investment/data/model/InvestmentListsResponse;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface InvestmentService {
    @GET(ColorUtilsCompanion = "/analysis/v2/home/external/homeWatchlist")
    Single<InvestmentListsResponse> IsEnabledMessage(@Query(ColorUtils = "watchlistCode") String p0);
}
