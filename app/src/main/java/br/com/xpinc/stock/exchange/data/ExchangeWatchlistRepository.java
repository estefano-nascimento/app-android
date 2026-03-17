package br.com.xpinc.stock.exchange.data;

import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J/\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u000b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/ExchangeWatchlistRepository;", "", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ExchangeWatchlistRepository {
    Single<Response<List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0);

    Single<Response<List<QuoteSnapshotResponse>>> IsEnabledMessageCompanion(List<String> p0);
}
