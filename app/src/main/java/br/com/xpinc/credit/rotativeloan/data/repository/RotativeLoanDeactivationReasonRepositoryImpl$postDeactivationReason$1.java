package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1 extends FunctionReferenceImpl implements Function1<RotativeLoanDeactivationFeedbackResponse, RotativeLoanFeedbackModel> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final RotativeLoanFeedbackModel IsEnabledMessage(RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationFeedbackResponse, "");
        RotativeLoanFeedbackModel rotativeLoanFeedbackModelFlutterError = ((RotativeLoanDeactivationFeedbackMapper) this.receiver).FlutterError(rotativeLoanDeactivationFeedbackResponse);
        int i4 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanFeedbackModelFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanFeedbackModel invoke(RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i2 % 128;
        RotativeLoanDeactivationFeedbackResponse rotativeLoanDeactivationFeedbackResponse2 = rotativeLoanDeactivationFeedbackResponse;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(rotativeLoanDeactivationFeedbackResponse2);
        }
        IsEnabledMessage(rotativeLoanDeactivationFeedbackResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    RotativeLoanDeactivationReasonRepositoryImpl$postDeactivationReason$1(Object obj) {
        super(1, obj, RotativeLoanDeactivationFeedbackMapper.class, "FlutterError", "FlutterError(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", 0);
    }
}
