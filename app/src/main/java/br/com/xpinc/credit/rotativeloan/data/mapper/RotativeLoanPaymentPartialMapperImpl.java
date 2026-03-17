package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanPaymentPartialResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanPaymentPartialModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000b\u0010\u000f"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanPaymentPartialMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$BalanceResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Balance;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanPaymentPartialResponse$DetailResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanPaymentPartialModel$Detail;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanPaymentPartialMapperImpl implements RotativeLoanPaymentPartialMapper {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public RotativeLoanPaymentPartialMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanPaymentPartialMapper
    public final RotativeLoanPaymentPartialModel IsEnabledMessageCompanion(RotativeLoanPaymentPartialResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanPaymentPartialModel rotativeLoanPaymentPartialModel = new RotativeLoanPaymentPartialModel(p0.getNavigationTitle(), ColorUtils(p0.getDebitBalance()), ColorUtils(p0.getCustomerBalance()), ColorUtils(p0.getDetail()), p0.getButtonTitle());
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanPaymentPartialModel;
    }

    private static RotativeLoanPaymentPartialModel.Balance ColorUtils(RotativeLoanPaymentPartialResponse.BalanceResponse p0) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialModel.Balance balance = new RotativeLoanPaymentPartialModel.Balance(p0.getValue(), p0.getErrorMessage());
        int i2 = IsEnabledMessage + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return balance;
    }

    private static RotativeLoanPaymentPartialModel.Detail ColorUtils(RotativeLoanPaymentPartialResponse.DetailResponse p0) {
        int i = 2 % 2;
        RotativeLoanPaymentPartialModel.Detail detail = new RotativeLoanPaymentPartialModel.Detail(p0.getLabel(), p0.getValue());
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return detail;
    }
}
