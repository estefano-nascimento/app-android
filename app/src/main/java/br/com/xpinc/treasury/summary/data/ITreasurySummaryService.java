package br.com.xpinc.treasury.summary.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J5\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0002H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/treasury/summary/data/ITreasurySummaryService;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "IsEnabledMessage", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasurySummaryService {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @GET
    Single<AcquisitionConfigResponse> IsEnabledMessage(@Url String p0, @Query(ColorUtils = FirebaseAnalytics.Param.QUANTITY) double p1, @Query(ColorUtils = "scheduleDate") String p2);
}
