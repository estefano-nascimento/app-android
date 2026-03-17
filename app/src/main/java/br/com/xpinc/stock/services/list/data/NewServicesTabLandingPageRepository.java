package br.com.xpinc.stock.services.list.data;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\u0007JA\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "", "", "serviceId", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "getLandingPage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "getTermsContent", "", "otpCode", "antifraudId", "productAggregateId", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "postAcceptance", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "getSurvey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NewServicesTabLandingPageRepository {
    Single<NewServicesTabLandingPageResponse> getLandingPage(int serviceId);

    Single<Survey> getSurvey(int serviceId);

    Single<NewServicesTermsContentResponse> getTermsContent(int serviceId);

    Single<Feedback> postAcceptance(int serviceId, String otpCode, String antifraudId, String productAggregateId);

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        public static /* synthetic */ Single postAcceptance$default(NewServicesTabLandingPageRepository newServicesTabLandingPageRepository, int i, String str, String str2, String str3, int i2, Object obj) {
            int i3 = 2 % 2;
            int i4 = IsEnabledMessage;
            int i5 = i4 + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postAcceptance");
            }
            int i7 = i4 + 73;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0 ? (i2 & 2) != 0 : (i2 & 3) != 0) {
                str = null;
            }
            if ((i2 & 4) != 0) {
                str2 = null;
            }
            if ((i2 & 8) != 0) {
                str3 = null;
            }
            Single<Feedback> singlePostAcceptance = newServicesTabLandingPageRepository.postAcceptance(i, str, str2, str3);
            int i8 = ColorUtils + 99;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                return singlePostAcceptance;
            }
            throw null;
        }
    }
}
