package br.com.xpinc.stock.analysis.assetlist.data;

import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J)\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/data/StockAssetsListRepository;", "", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/QuoteSnapshotResponse;", "FlutterError", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockAssetsListRepository {
    Single<List<QuoteSnapshotResponse>> FlutterError(List<String> p0);

    Single<List<SecurityListResponse>> IsEnabledMessage(List<String> p0);
}
