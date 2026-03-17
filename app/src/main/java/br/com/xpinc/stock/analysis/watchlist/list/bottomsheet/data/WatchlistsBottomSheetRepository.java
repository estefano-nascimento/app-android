package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data;

import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "", "", "p0", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "FlutterError", "(Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistsBottomSheetRepository {
    Single<List<WatchlistVO>> FlutterError(String p0);
}
