package br.com.xpinc.treasury.confirmation.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderBody;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;", "", "", "p0", "", "p1", "p2", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "ColorUtils", "(Ljava/lang/String;DLjava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ITreasuryConfirmationService {
    @GET
    Single<AcquisitionConfigResponse> ColorUtils(@Url String p0, @Query(ColorUtils = FirebaseAnalytics.Param.QUANTITY) double p1, @Query(ColorUtils = "orderDate") String p2);

    @POST
    Single<AcquisitionOrderResultResponse> IsEnabledMessageCompanion(@Url String p0, @Header(IsEnabledMessageCompanion = "X-Signature") String p1, @Body AcquisitionOrderBody p2);
}
