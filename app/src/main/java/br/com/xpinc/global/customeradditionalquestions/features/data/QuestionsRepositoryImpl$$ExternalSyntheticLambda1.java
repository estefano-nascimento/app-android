package br.com.xpinc.global.customeradditionalquestions.features.data;

import br.com.xpinc.global.customeradditionalquestions.features.data.model.AdditionalQuestionsAnswersResponse;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class QuestionsRepositoryImpl$$ExternalSyntheticLambda1 implements Function {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AdditionalQuestionsAnswersResponse additionalQuestionsAnswersResponseIsEnabledMessage = QuestionsRepositoryImpl.IsEnabledMessage(this.IsEnabledMessage, obj);
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        return additionalQuestionsAnswersResponseIsEnabledMessage;
    }
}
