package br.com.xpinc.stock.analysis.watchlistdetail.data;

import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryRequest;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.CandleHistoryResponse;
import br.com.xpinc.stock.analysis.watchlistdetail.data.model.WatchlistDetailPeriodicityResponse;
import br.com.xpinc.stock.commons.remoteConfig.model.SharingData;
import io.reactivex.Completable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u000e\u001a\u00020\u0013H&¢\u0006\u0004\b\u000e\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H&¢\u0006\u0004\b\u0018\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/WatchlistDetailRepository;", "", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/WatchlistDetailPeriodicityResponse;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "ToggleMessage", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;", "p0", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryResponse;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "ColorUtils", "()Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingData;", "", "()I", "", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WatchlistDetailRepository {
    SharingData ColorUtils();

    String ColorUtilsCompanion();

    String FlutterError();

    Single<List<WatchlistDetailPeriodicityResponse>> IsEnabledMessage();

    int IsEnabledMessageCompanion();

    Single<Response<CandleHistoryResponse>> IsEnabledMessageCompanion(CandleHistoryRequest p0);

    Completable ToggleMessage();
}
