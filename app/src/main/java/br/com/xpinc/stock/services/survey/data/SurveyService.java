package br.com.xpinc.stock.services.survey.data;

import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import br.com.xpinc.stock.services.survey.data.model.SurveyRequest;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/SurveyService;", "", "", "p0", "Lbr/com/xpinc/stock/services/survey/data/model/SurveyRequest;", "p1", "Lio/reactivex/Single;", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/services/feedback/data/model/FeedbackResponse;", "FlutterError", "(ILbr/com/xpinc/stock/services/survey/data/model/SurveyRequest;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SurveyService {
    @POST(ColorUtilsCompanion = "xpinc-mobile-rv-services-bff/v1/services/form")
    Single<Response<FeedbackResponse>> FlutterError(@Header(IsEnabledMessageCompanion = "serviceId") int p0, @Body SurveyRequest p1);
}
