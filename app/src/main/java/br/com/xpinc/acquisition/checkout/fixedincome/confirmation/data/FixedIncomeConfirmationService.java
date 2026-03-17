package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data;

import br.com.xpinc.acquisition.base.model.AcquisitionConfigResponse;
import br.com.xpinc.acquisition.base.model.AcquisitionOrderResultResponse;
import br.com.xpinc.acquisition.base.model.order.AcquisitionOrderBody;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Url;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/acquisition/base/model/AcquisitionConfigResponse;", "ColorUtils", "(Ljava/lang/String;)Lio/reactivex/Single;", "p1", "Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;", "p2", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderResultResponse;", "IsEnabledMessage", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/order/AcquisitionOrderBody;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FixedIncomeConfirmationService {
    @GET
    Single<AcquisitionConfigResponse> ColorUtils(@Url String p0);

    @POST
    Single<AcquisitionOrderResultResponse> IsEnabledMessage(@Url String p0, @Header(IsEnabledMessageCompanion = "X-Signature") String p1, @Body AcquisitionOrderBody p2);
}
