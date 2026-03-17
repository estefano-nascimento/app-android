package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationTermsRepositoryImpl$postTerms$1 extends FunctionReferenceImpl implements Function1<RotativeLoanActivationFeedbackResponse, RotativeLoanFeedbackModel> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final RotativeLoanFeedbackModel IsEnabledMessage(RotativeLoanActivationFeedbackResponse rotativeLoanActivationFeedbackResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanActivationFeedbackResponse, "");
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelIsEnabledMessageCompanion = ((RotativeLoanActivationFeedbackMapper) this.receiver).IsEnabledMessageCompanion(rotativeLoanActivationFeedbackResponse);
        int i4 = ColorUtilsCompanion + 111;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackModelIsEnabledMessageCompanion;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanFeedbackModel invoke(RotativeLoanActivationFeedbackResponse rotativeLoanActivationFeedbackResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelIsEnabledMessage = IsEnabledMessage(rotativeLoanActivationFeedbackResponse);
        int i4 = FlutterError + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanFeedbackModelIsEnabledMessage;
    }

    RotativeLoanActivationTermsRepositoryImpl$postTerms$1(Object obj) {
        super(1, obj, RotativeLoanActivationFeedbackMapper.class, "map", "map(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationFeedbackResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", 0);
    }
}
