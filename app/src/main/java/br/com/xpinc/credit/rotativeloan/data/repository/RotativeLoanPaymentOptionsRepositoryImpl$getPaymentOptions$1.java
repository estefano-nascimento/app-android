package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentOptionsMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentOptionsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentOptionsModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1 extends FunctionReferenceImpl implements Function1<RotativeLoanPaymentOptionsResponse, RotativeLoanPaymentOptionsModel> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final RotativeLoanPaymentOptionsModel IsEnabledMessage(RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsResponse, "");
            return ((RotativeLoanPaymentOptionsMapper) this.receiver).ColorUtilsCompanion(rotativeLoanPaymentOptionsResponse);
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentOptionsResponse, "");
        ((RotativeLoanPaymentOptionsMapper) this.receiver).ColorUtilsCompanion(rotativeLoanPaymentOptionsResponse);
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanPaymentOptionsModel invoke(RotativeLoanPaymentOptionsResponse rotativeLoanPaymentOptionsResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentOptionsModel rotativeLoanPaymentOptionsModelIsEnabledMessage = IsEnabledMessage(rotativeLoanPaymentOptionsResponse);
        int i4 = IsEnabledMessage + 75;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentOptionsModelIsEnabledMessage;
    }

    RotativeLoanPaymentOptionsRepositoryImpl$getPaymentOptions$1(Object obj) {
        super(1, obj, RotativeLoanPaymentOptionsMapper.class, "map", "map(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentOptionsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentOptionsModel;", 0);
    }
}
