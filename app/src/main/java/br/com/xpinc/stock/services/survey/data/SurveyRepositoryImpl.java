package br.com.xpinc.stock.services.survey.data;

import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.survey.data.model.AnswerRequest;
import br.com.xpinc.stock.services.survey.data.model.SurveyRequest;
import br.com.xpinc.stock.services.survey.domain.model.QuestionAnswers;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/SurveyRepositoryImpl;", "Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "Lbr/com/xpinc/stock/services/survey/data/SurveyService;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/data/SurveyService;)V", "", "", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(ILjava/util/List;)Lio/reactivex/Single;", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/survey/data/SurveyService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyRepositoryImpl implements SurveyRepository {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SurveyService ColorUtilsCompanion;

    @Inject
    public SurveyRepositoryImpl(SurveyService surveyService) {
        Intrinsics.checkNotNullParameter(surveyService, "");
        this.ColorUtilsCompanion = surveyService;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.services.survey.data.SurveyRepository
    public final Single<Feedback> ColorUtilsCompanion(int p0, List<QuestionAnswers> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        List<QuestionAnswers> list = p1;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        for (QuestionAnswers questionAnswers : list) {
            String questionId = questionAnswers.getQuestionId();
            List<String> answersIds = questionAnswers.getAnswersIds();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(answersIds, 10));
            Iterator<T> it = answersIds.iterator();
            int i4 = IsEnabledMessageCompanion + 79;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            while (!(!it.hasNext())) {
                arrayList2.add((String) it.next());
            }
            arrayList.add(new AnswerRequest(questionId, arrayList2));
        }
        Single<Response<FeedbackResponse>> singleFlutterError = this.ColorUtilsCompanion.FlutterError(p0, new SurveyRequest(arrayList));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.survey.data.SurveyRepositoryImpl$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessage + 103;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = SurveyRepositoryImpl.IsEnabledMessageCompanion((Response) obj);
                int i9 = IsEnabledMessage + 105;
                FlutterError = i9 % 128;
                if (i9 % 2 != 0) {
                    int i10 = 43 / 0;
                }
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleFlatMap = singleFlutterError.flatMap(new Function() { // from class: br.com.xpinc.stock.services.survey.data.SurveyRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i6 = 2 % 2;
                int i7 = FlutterError + 79;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                SingleSource singleSourceColorUtilsCompanion = SurveyRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i9 = FlutterError + 9;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource ColorUtils(Response response) {
        Single singleError;
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            response.rawResponse.isSuccessful();
            feedback.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(response, "");
        if (response.rawResponse.isSuccessful()) {
            FeedbackResponse feedbackResponse = (FeedbackResponse) response.body;
            singleError = Single.just(feedbackResponse != null ? FeedbackResponse.toDomain$default(feedbackResponse, null, 1, null) : null);
            Intrinsics.checkNotNull(singleError);
            int i3 = IsEnabledMessageCompanion + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        } else {
            singleError = Single.error(new ServicesException(null, null, 3, null));
            Intrinsics.checkNotNull(singleError);
        }
        Single single = singleError;
        int i5 = IsEnabledMessageCompanion + 15;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return single;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(function1, obj);
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        int i5 = ColorUtils + 83;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceColorUtils;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceColorUtils = ColorUtils(response);
        if (i3 == 0) {
            int i4 = 26 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 7;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return singleSourceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
