package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentResumeMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentResumeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentResumeModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1 extends FunctionReferenceImpl implements Function1<RotativeLoanPaymentResumeResponse, RotativeLoanPaymentResumeModel> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final RotativeLoanPaymentResumeModel IsEnabledMessage(RotativeLoanPaymentResumeResponse rotativeLoanPaymentResumeResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentResumeResponse, "");
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModelColorUtilsCompanion = ((RotativeLoanPaymentResumeMapper) this.receiver).ColorUtilsCompanion(rotativeLoanPaymentResumeResponse);
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return rotativeLoanPaymentResumeModelColorUtilsCompanion;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanPaymentResumeModel invoke(RotativeLoanPaymentResumeResponse rotativeLoanPaymentResumeResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeModel rotativeLoanPaymentResumeModelIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentResumeResponse);
        if (i3 == 0) {
            int i4 = 82 / 0;
        }
        int i5 = FlutterError + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return rotativeLoanPaymentResumeModelIsEnabledMessage;
    }

    RotativeLoanPaymentResumeRepositoryImpl$getPaymentResume$1(Object obj) {
        super(1, obj, RotativeLoanPaymentResumeMapper.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentResumeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentResumeModel;", 0);
    }
}
