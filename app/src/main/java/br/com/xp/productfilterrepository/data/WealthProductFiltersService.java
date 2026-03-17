package br.com.xp.productfilterrepository.data;

import br.com.xp.dynamic.data.model.SimpleVO;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JI\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\n\u0010\u000bJ=\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\n\u0010\f"}, d2 = {"Lbr/com/xp/productfilterrepository/data/WealthProductFiltersService;", "", "", "p0", "p1", "p2", "p3", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "ColorUtils", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WealthProductFiltersService {
    @GET(ColorUtilsCompanion = "mobile-center/v3/wallet/portfolio-details/wealth-patrimony")
    Single<Response<SimpleVO>> ColorUtils(@Query(ColorUtils = "productType") String p0, @Query(ColorUtils = "assetId") String p1, @Query(ColorUtils = "year") String p2);

    @GET(ColorUtilsCompanion = "mobile-center/v3/wallet/portfolio-details/wealth-profitability")
    Single<Response<SimpleVO>> ColorUtils(@Query(ColorUtils = "productType") String p0, @Query(ColorUtils = "assetId") String p1, @Query(ColorUtils = "periodType") String p2, @Query(ColorUtils = "indexers") String p3);
}
