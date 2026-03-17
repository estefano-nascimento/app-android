package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsDetailsMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsDetailsResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsDetailsModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1 extends FunctionReferenceImpl implements Function1<RotativeLoanContractsDetailsResponse, RotativeLoanContractsDetailsModel> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final RotativeLoanContractsDetailsModel IsEnabledMessageCompanion(RotativeLoanContractsDetailsResponse rotativeLoanContractsDetailsResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsDetailsResponse, "");
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModelColorUtils = ((RotativeLoanContractsDetailsMapper) this.receiver).ColorUtils(rotativeLoanContractsDetailsResponse);
        int i4 = ColorUtils + 105;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsModelColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanContractsDetailsModel invoke(RotativeLoanContractsDetailsResponse rotativeLoanContractsDetailsResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsModel rotativeLoanContractsDetailsModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanContractsDetailsResponse);
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return rotativeLoanContractsDetailsModelIsEnabledMessageCompanion;
    }

    RotativeLoanContractsDetailsRepositoryImpl$getContractDetails$1(Object obj) {
        super(1, obj, RotativeLoanContractsDetailsMapper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsDetailsResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsDetailsModel;", 0);
    }
}
