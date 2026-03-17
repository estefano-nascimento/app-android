package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1 extends FunctionReferenceImpl implements Function1<RotativeLoanFeedbackResponse, RotativeLoanFeedbackModel> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final RotativeLoanFeedbackModel IsEnabledMessageCompanion(RotativeLoanFeedbackResponse rotativeLoanFeedbackResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanFeedbackResponse, "");
            return ((RotativeLoanPaymentFeedbackMapper) this.receiver).IsEnabledMessageCompanion(rotativeLoanFeedbackResponse);
        }
        Intrinsics.checkNotNullParameter(rotativeLoanFeedbackResponse, "");
        ((RotativeLoanPaymentFeedbackMapper) this.receiver).IsEnabledMessageCompanion(rotativeLoanFeedbackResponse);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanFeedbackModel invoke(RotativeLoanFeedbackResponse rotativeLoanFeedbackResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanFeedbackResponse);
        int i4 = FlutterError + 59;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanFeedbackModelIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    RotativeLoanPaymentResumeRepositoryImpl$postPaymentResume$1(Object obj) {
        super(1, obj, RotativeLoanPaymentFeedbackMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanFeedbackResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", 0);
    }
}
