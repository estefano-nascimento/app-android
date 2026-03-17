package br.com.xpinc.stock.services.survey.data;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.survey.domain.model.QuestionAnswers;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J+\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "", "", "p0", "", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtilsCompanion", "(ILjava/util/List;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SurveyRepository {
    Single<Feedback> ColorUtilsCompanion(int p0, List<QuestionAnswers> p1);
}
