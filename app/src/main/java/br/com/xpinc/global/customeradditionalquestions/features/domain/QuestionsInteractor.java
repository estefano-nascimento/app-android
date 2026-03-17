package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.HierarchyState;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.Question;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJQ\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\f2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H&¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u0016\u001a\u00020\u001a2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H&¢\u0006\u0004\b\u0016\u0010\u001bJ'\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006H&¢\u0006\u0004\b\u001c\u0010\u0019J\u001f\u0010\u001d\u001a\u0004\u0018\u00010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH&¢\u0006\u0004\b\u001d\u0010\u001eJ=\u0010\n\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\r0\u00062\u0018\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000fH&¢\u0006\u0004\b\n\u0010\u001fJ\u000f\u0010\n\u001a\u00020\u001aH&¢\u0006\u0004\b\n\u0010 J)\u0010\u0004\u001a\u00020\t2\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u00100\u000fH&¢\u0006\u0004\b\u0004\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsInteractor;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "IsEnabledMessage", "()Lio/reactivex/Single;", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/Question;", "p1", "", "Lkotlin/Pair;", "", "p2", "p3", "p4", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "FlutterError", "(ZLjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/HierarchyState;", "ColorUtils", "(Ljava/util/List;)Ljava/util/List;", "", "(Ljava/util/List;)I", "WakelockPlusApiCompanion", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/lang/Boolean;", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuestionsInteractor {
    List<Question> ColorUtils(List<Question> p0);

    Boolean ColorUtilsCompanion(List<Boolean> p0);

    int FlutterError(List<Question> p0);

    HierarchyState FlutterError(boolean p0, List<Question> p1, List<Pair<String, String>> p2, String p3, String p4);

    Single<QuestionForm> IsEnabledMessage();

    void IsEnabledMessage(List<Pair<String, String>> p0);

    int IsEnabledMessageCompanion();

    List<Question> IsEnabledMessageCompanion(List<Question> p0, List<Pair<String, String>> p1);

    void IsEnabledMessageCompanion(List<FormGroup> p0);

    List<Question> WakelockPlusApiCompanion(List<Question> p0);
}
