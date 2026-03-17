package br.com.xpinc.stock.services.list.data;

import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.survey.data.model.SurveyResponse;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000bJI\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u00072\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00030\u00022\b\b\u0001\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0016\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;", "", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabResponse;", "getServices", "()Lio/reactivex/Single;", "", "serviceId", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "getLandingPage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "getTermsContent", "", "otpCode", "antifraudId", "productAggregateId", "Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackResponse;", "postAcceptance", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/data/model/SurveyResponse;", "getSurvey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NewServicesTabService {
    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v2/services/landing-page-content")
    Single<Response<NewServicesTabLandingPageResponse>> getLandingPage(@Header(IsEnabledMessageCompanion = "serviceId") int serviceId);

    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v3/services")
    Single<Response<NewServicesTabResponse>> getServices();

    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/form")
    Single<Response<SurveyResponse>> getSurvey(@Header(IsEnabledMessageCompanion = "serviceId") int serviceId);

    @GET(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/terms-content")
    Single<Response<NewServicesTermsContentResponse>> getTermsContent(@Header(IsEnabledMessageCompanion = "serviceId") int serviceId);

    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/acceptance")
    Single<Response<FeedbackResponse>> postAcceptance(@Header(IsEnabledMessageCompanion = "serviceId") int serviceId, @Header(IsEnabledMessageCompanion = "otpCode") String otpCode, @Header(IsEnabledMessageCompanion = "antifraudId") String antifraudId, @Header(IsEnabledMessageCompanion = "productAggregateId") String productAggregateId);
}
