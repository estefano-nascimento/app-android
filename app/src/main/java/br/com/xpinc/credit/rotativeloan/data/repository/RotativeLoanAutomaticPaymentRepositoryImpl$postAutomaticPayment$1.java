package br.com.xpinc.credit.rotativeloan.data.repository;

import br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapper;
import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentEnablementResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1 extends FunctionReferenceImpl implements Function1<RotativeLoanAutomaticPaymentEnablementResponse, RotativeLoanAutomaticPaymentEnablementModel> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public final RotativeLoanAutomaticPaymentEnablementModel IsEnabledMessageCompanion(RotativeLoanAutomaticPaymentEnablementResponse rotativeLoanAutomaticPaymentEnablementResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(rotativeLoanAutomaticPaymentEnablementResponse, "");
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModelFlutterError = ((RotativeLoanAutomaticPaymentEnablementMapper) this.receiver).FlutterError(rotativeLoanAutomaticPaymentEnablementResponse);
        int i4 = ColorUtils + 53;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanAutomaticPaymentEnablementModelFlutterError;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ RotativeLoanAutomaticPaymentEnablementModel invoke(RotativeLoanAutomaticPaymentEnablementResponse rotativeLoanAutomaticPaymentEnablementResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanAutomaticPaymentEnablementResponse);
        int i4 = ColorUtils + 37;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanAutomaticPaymentEnablementModelIsEnabledMessageCompanion;
    }

    RotativeLoanAutomaticPaymentRepositoryImpl$postAutomaticPayment$1(Object obj) {
        super(1, obj, RotativeLoanAutomaticPaymentEnablementMapper.class, "FlutterError", "FlutterError(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", 0);
    }
}
