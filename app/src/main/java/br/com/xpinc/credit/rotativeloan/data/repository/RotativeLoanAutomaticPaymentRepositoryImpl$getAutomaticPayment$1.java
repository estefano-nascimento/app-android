package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1 extends FunctionReferenceImpl implements Function1<RotativeLoanAutomaticPaymentResponse, RotativeLoanAutomaticPaymentModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final RotativeLoanAutomaticPaymentModel IsEnabledMessage(RotativeLoanAutomaticPaymentResponse rotativeLoanAutomaticPaymentResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentResponse, "");
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModelColorUtils = ((RotativeLoanAutomaticPaymentMapper) this.receiver).ColorUtils(rotativeLoanAutomaticPaymentResponse);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 43 / 0;
        }
        return rotativeLoanAutomaticPaymentModelColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanAutomaticPaymentModel invoke(RotativeLoanAutomaticPaymentResponse rotativeLoanAutomaticPaymentResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentModel rotativeLoanAutomaticPaymentModelIsEnabledMessage = IsEnabledMessage(rotativeLoanAutomaticPaymentResponse);
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return rotativeLoanAutomaticPaymentModelIsEnabledMessage;
    }

    RotativeLoanAutomaticPaymentRepositoryImpl$getAutomaticPayment$1(Object obj) {
        super(1, obj, RotativeLoanAutomaticPaymentMapper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentModel;", 0);
    }
}
