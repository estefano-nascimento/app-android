package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationReasonResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1 extends FunctionReferenceImpl implements Function1<RotativeLoanDeactivationReasonResponse, RotativeLoanDeactivationReasonModel> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final RotativeLoanDeactivationReasonModel IsEnabledMessageCompanion(RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanDeactivationReasonResponse, "");
        RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModelIsEnabledMessage = ((RotativeLoanDeactivationReasonMapper) this.receiver).IsEnabledMessage(rotativeLoanDeactivationReasonResponse);
        int i4 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanDeactivationReasonModelIsEnabledMessage;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanDeactivationReasonModel invoke(RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        IsEnabledMessageCompanion = i2 % 128;
        RotativeLoanDeactivationReasonResponse rotativeLoanDeactivationReasonResponse2 = rotativeLoanDeactivationReasonResponse;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(rotativeLoanDeactivationReasonResponse2);
            throw null;
        }
        RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanDeactivationReasonResponse2);
        int i3 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanDeactivationReasonModelIsEnabledMessageCompanion;
    }

    RotativeLoanDeactivationReasonRepositoryImpl$getDeactivationReason$1(Object obj) {
        super(1, obj, RotativeLoanDeactivationReasonMapper.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", 0);
    }
}
