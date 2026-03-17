package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanContractsHomeMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanContractsHomeResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsHomeModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanContractsHomeRepositoryImpl$getContracts$1 extends FunctionReferenceImpl implements Function1<RotativeLoanContractsHomeResponse, RotativeLoanContractsHomeModel> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    public final RotativeLoanContractsHomeModel ColorUtilsCompanion(RotativeLoanContractsHomeResponse rotativeLoanContractsHomeResponse) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanContractsHomeResponse, "");
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModelFlutterError = ((RotativeLoanContractsHomeMapper) this.receiver).FlutterError(rotativeLoanContractsHomeResponse);
        int i4 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsHomeModelFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanContractsHomeModel invoke(RotativeLoanContractsHomeResponse rotativeLoanContractsHomeResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsHomeModel rotativeLoanContractsHomeModelColorUtilsCompanion = ColorUtilsCompanion(rotativeLoanContractsHomeResponse);
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        int i5 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return rotativeLoanContractsHomeModelColorUtilsCompanion;
    }

    RotativeLoanContractsHomeRepositoryImpl$getContracts$1(Object obj) {
        super(1, obj, RotativeLoanContractsHomeMapper.class, "FlutterError", "FlutterError(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanContractsHomeResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsHomeModel;", 0);
    }
}
