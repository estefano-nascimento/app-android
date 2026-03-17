package br.com.xpinc.stock.services.survey.domain;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.survey.data.SurveyRepository;
import br.com.xpinc.stock.services.survey.domain.model.QuestionAnswers;
import io.reactivex.Single;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0003\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractorImpl;", "Lbr/com/xpinc/stock/services/survey/domain/SurveyInteractor;", "Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;)V", "", "", "Lbr/com/xpinc/stock/services/survey/domain/model/QuestionAnswers;", "p1", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtils", "(ILjava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/data/SurveyRepository;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SurveyInteractorImpl implements SurveyInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SurveyRepository FlutterError;

    @Inject
    public SurveyInteractorImpl(SurveyRepository surveyRepository) {
        Intrinsics.checkNotNullParameter(surveyRepository, "");
        this.FlutterError = surveyRepository;
    }

    @Override // br.com.xpinc.stock.services.survey.domain.SurveyInteractor
    public final Single<Feedback> ColorUtils(int p0, List<QuestionAnswers> p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Single<Feedback> singleColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion(p0, p1);
        int i4 = FlutterError + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleColorUtilsCompanion;
        }
        throw null;
    }
}
