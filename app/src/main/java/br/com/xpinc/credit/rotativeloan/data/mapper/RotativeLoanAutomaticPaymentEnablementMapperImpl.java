package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanAutomaticPaymentEnablementResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanAutomaticPaymentEnablementModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanAutomaticPaymentEnablementMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanAutomaticPaymentEnablementResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanAutomaticPaymentEnablementModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanAutomaticPaymentEnablementMapperImpl implements RotativeLoanAutomaticPaymentEnablementMapper {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Inject
    public RotativeLoanAutomaticPaymentEnablementMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanAutomaticPaymentEnablementMapper
    public final RotativeLoanAutomaticPaymentEnablementModel FlutterError(RotativeLoanAutomaticPaymentEnablementResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanAutomaticPaymentEnablementModel rotativeLoanAutomaticPaymentEnablementModel = new RotativeLoanAutomaticPaymentEnablementModel(p0.isEnabled(), p0.getMessage(), p0.getStatus());
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
        }
        return rotativeLoanAutomaticPaymentEnablementModel;
    }
}
