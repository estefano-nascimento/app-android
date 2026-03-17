package br.com.xpinc.global.customeradditionalquestions.features.data;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class QuestionsRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final /* synthetic */ QuestionsRepositoryImpl FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        QuestionsRepositoryImpl questionsRepositoryImpl = this.FlutterError;
        Response response = (Response) obj;
        if (i3 != 0) {
            return QuestionsRepositoryImpl.IsEnabledMessage(questionsRepositoryImpl, response);
        }
        QuestionsRepositoryImpl.IsEnabledMessage(questionsRepositoryImpl, response);
        throw null;
    }
}
