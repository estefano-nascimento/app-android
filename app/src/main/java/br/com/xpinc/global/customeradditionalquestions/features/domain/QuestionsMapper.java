package br.com.xpinc.global.customeradditionalquestions.features.domain;

import br.com.xpinc.global.customeradditionalquestions.features.data.model.CustomerQuestionsDTO;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.FormGroup;
import br.com.xpinc.global.customeradditionalquestions.features.domain.model.QuestionForm;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nj\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0001`\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\u0006\u0010\r"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/domain/QuestionsMapper;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "p0", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/QuestionForm;", "FlutterError", "(Lio/reactivex/Single;)Lio/reactivex/Single;", "", "Lbr/com/xpinc/global/customeradditionalquestions/features/domain/model/FormGroup;", "Ljava/util/HashMap;", "", "Lkotlin/collections/IsEnabledMessage;", "(Ljava/util/List;)Ljava/util/HashMap;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuestionsMapper {
    Single<QuestionForm> FlutterError(Single<CustomerQuestionsDTO> p0);

    HashMap<String, Object> FlutterError(List<FormGroup> p0);
}
