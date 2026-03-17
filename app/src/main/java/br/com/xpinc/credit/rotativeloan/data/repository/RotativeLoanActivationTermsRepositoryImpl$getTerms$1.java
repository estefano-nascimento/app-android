package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanActivationTermsMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanActivationTermsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanActivationTermsModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationTermsRepositoryImpl$getTerms$1 extends FunctionReferenceImpl implements Function1<RotativeLoanActivationTermsResponse, RotativeLoanActivationTermsModel> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final RotativeLoanActivationTermsModel ColorUtilsCompanion(RotativeLoanActivationTermsResponse rotativeLoanActivationTermsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsResponse, "");
            ((RotativeLoanActivationTermsMapper) this.receiver).IsEnabledMessage(rotativeLoanActivationTermsResponse);
            throw null;
        }
        Intrinsics.checkNotNullParameter(rotativeLoanActivationTermsResponse, "");
        RotativeLoanActivationTermsModel rotativeLoanActivationTermsModelIsEnabledMessage = ((RotativeLoanActivationTermsMapper) this.receiver).IsEnabledMessage(rotativeLoanActivationTermsResponse);
        int i3 = IsEnabledMessage + 23;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 51 / 0;
        }
        return rotativeLoanActivationTermsModelIsEnabledMessage;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanActivationTermsModel invoke(RotativeLoanActivationTermsResponse rotativeLoanActivationTermsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanActivationTermsModel rotativeLoanActivationTermsModelColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanActivationTermsResponse);
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        return rotativeLoanActivationTermsModelColorUtilsCompanion;
    }

    RotativeLoanActivationTermsRepositoryImpl$getTerms$1(Object obj) {
        super(1, obj, RotativeLoanActivationTermsMapper.class, "IsEnabledMessage", "IsEnabledMessage(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanActivationTermsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanActivationTermsModel;", 0);
    }
}
