package br.com.xpinc.stock.services.cancellation.data;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonsResponse;
import br.com.xpinc.stock.services.cancellation.data.model.ServiceCancellationRequest;
import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0007\u0010\bJS\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\t2\b\b\u0001\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;", "", "", "p0", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonsResponse;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "", "p1", "p2", "p3", "Lbr/com/xpinc/stock/services/cancellation/data/model/ServiceCancellationRequest;", "p4", "Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackResponse;", "IsEnabledMessageCompanion", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/stock/services/cancellation/data/model/ServiceCancellationRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface CancellationService {
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/reasons")
    Single<Response<CancellationReasonsResponse>> IsEnabledMessage(@Header(IsEnabledMessageCompanion = "serviceId") int p0);

    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/cancel")
    Single<Response<FeedbackResponse>> IsEnabledMessageCompanion(@Header(IsEnabledMessageCompanion = "serviceId") int p0, @Header(IsEnabledMessageCompanion = "otpCode") String p1, @Header(IsEnabledMessageCompanion = "antifraudId") String p2, @Header(IsEnabledMessageCompanion = "productAggregateId") String p3, @Body ServiceCancellationRequest p4);
}
