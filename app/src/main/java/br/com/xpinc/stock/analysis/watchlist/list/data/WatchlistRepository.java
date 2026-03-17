package br.com.xpinc.stock.analysis.watchlist.list.data;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J$\u0010\u0002\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH&J$\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00040\u00032\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH&J\u001a\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u0003H&J\"\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00040\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\u001e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH&J\b\u0010\u0013\u001a\u00020\u0010H&J\b\u0010\u0014\u001a\u00020\u0015H&¨\u0006\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "", "getWatchlist", "Lio/reactivex/Single;", "Lretrofit2/Response;", "", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "code", "", "deleteSymbol", "Lokhttp3/ResponseBody;", "id", "symbol", "getWatchListFilter", "deleteWatchlist", "putWatchlist", "", "name", "description", "showTutorial", "hideTutorial", "", "Companion", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistRepository {
    public static final Companion ColorUtils = Companion.FlutterError;

    Single<Response<List<Watchlist>>> ColorUtilsCompanion(String str);

    boolean ColorUtilsCompanion();

    void FlutterError();

    Single<Response<List<Watchlist>>> IsEnabledMessage(String str);

    Single<Boolean> IsEnabledMessageCompanion(String str, String str2);

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ Single IsEnabledMessageCompanion(WatchlistRepository watchlistRepository) {
            int i = 2 % 2;
            int i2 = FlutterError + 65;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Single<Response<List<Watchlist>>> singleColorUtilsCompanion = watchlistRepository.ColorUtilsCompanion("");
            int i4 = IsEnabledMessage + 11;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return singleColorUtilsCompanion;
            }
            throw null;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion FlutterError = new Companion();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        static {
            int i = IsEnabledMessageCompanion + 79;
            IsEnabledMessage = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
