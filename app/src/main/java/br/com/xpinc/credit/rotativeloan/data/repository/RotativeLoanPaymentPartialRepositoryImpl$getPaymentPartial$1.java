package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentPartialResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentPartialModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1 extends FunctionReferenceImpl implements Function1<RotativeLoanPaymentPartialResponse, RotativeLoanPaymentPartialModel> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    public final RotativeLoanPaymentPartialModel ColorUtilsCompanion(RotativeLoanPaymentPartialResponse rotativeLoanPaymentPartialResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialResponse, "");
            return ((RotativeLoanPaymentPartialMapper) this.receiver).IsEnabledMessageCompanion(rotativeLoanPaymentPartialResponse);
        }
        Intrinsics.checkNotNullParameter(rotativeLoanPaymentPartialResponse, "");
        ((RotativeLoanPaymentPartialMapper) this.receiver).IsEnabledMessageCompanion(rotativeLoanPaymentPartialResponse);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanPaymentPartialModel invoke(RotativeLoanPaymentPartialResponse rotativeLoanPaymentPartialResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModelColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanPaymentPartialResponse);
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanPaymentPartialModelColorUtilsCompanion;
        }
        throw null;
    }

    RotativeLoanPaymentPartialRepositoryImpl$getPaymentPartial$1(Object obj) {
        super(1, obj, RotativeLoanPaymentPartialMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", 0);
    }
}
