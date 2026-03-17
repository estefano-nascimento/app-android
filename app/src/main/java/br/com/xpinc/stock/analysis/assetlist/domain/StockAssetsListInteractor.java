package br.com.xpinc.stock.analysis.assetlist.domain;

import br.com.xpinc.stock.analysis.assetlist.domain.model.StockAssetItemVO;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\f\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u00060\t0\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H&¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\f\u001a\u00020\u0012H&¢\u0006\u0004\b\f\u0010\u0013"}, d2 = {"Lbr/com/xpinc/stock/analysis/assetlist/domain/StockAssetsListInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "ColorUtils", "()Lio/reactivex/Single;", "", "", "p0", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Single;", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/analysis/assetlist/domain/model/StockAssetItemVO;", "IsEnabledMessage", "(Ljava/util/List;)Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "()Lio/reactivex/Completable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface StockAssetsListInteractor {
    Single<ConnectionResult> ColorUtils();

    Completable ColorUtilsCompanion();

    Single<Pair<List<Quote>, List<SecurityListResponse>>> ColorUtilsCompanion(List<String> p0);

    Flowable<StockAssetItemVO> IsEnabledMessage(List<SecurityListResponse> p0);
}
