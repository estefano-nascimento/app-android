package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationFeedbackResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanFeedbackModel;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationFeedbackMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;", "FlutterError", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationFeedbackResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanFeedbackModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationFeedbackMapperImpl implements RotativeLoanDeactivationFeedbackMapper {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Inject
    public RotativeLoanDeactivationFeedbackMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationFeedbackMapper
    public final RotativeLoanFeedbackModel FlutterError(RotativeLoanDeactivationFeedbackResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanFeedbackModel rotativeLoanFeedbackModel = new RotativeLoanFeedbackModel(p0.getTitle(), p0.getDescription(), p0.getIllustration());
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return rotativeLoanFeedbackModel;
    }
}
