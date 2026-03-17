package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.global.customeradditionalquestions.features.data.model.CustomerQuestionsDTO;
import io.reactivex.Single;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/QuestionsRepository;", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/CustomerQuestionsDTO;", "ColorUtils", "()Lio/reactivex/Single;", "Ljava/util/HashMap;", "", "p0", "", "IsEnabledMessageCompanion", "(Ljava/util/HashMap;)V", "", "ColorUtilsCompanion", "()I"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface QuestionsRepository {
    Single<CustomerQuestionsDTO> ColorUtils();

    int ColorUtilsCompanion();

    void IsEnabledMessageCompanion(HashMap<String, Object> p0);
}
