package br.com.xpinc.global.quickaccess.data.service;

import br.com.xpinc.global.quickaccess.data.service.model.QuickAccessVO;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J9\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/global/quickaccess/data/service/model/QuickAccessVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;II)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuickAccessService {
    @GET
    Single<Response<QuickAccessVO>> IsEnabledMessageCompanion(@Url String p0, @Query(ColorUtils = "officeType") int p1, @Query(ColorUtils = "profileType") int p2);
}
