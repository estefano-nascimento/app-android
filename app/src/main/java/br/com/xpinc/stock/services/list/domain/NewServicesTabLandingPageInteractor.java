package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007J%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0010\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "FlutterError", "", "p1", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "IsEnabledMessageCompanion", "(IZ)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NewServicesTabLandingPageInteractor {
    Single<Survey> ColorUtilsCompanion(int p0);

    Single<NewServicesTermsContentResponse> FlutterError(int p0);

    Single<NewServicesTabLandingPageResponse> IsEnabledMessage(int p0);

    Single<Feedback> IsEnabledMessageCompanion(int p0, boolean p1);
}
