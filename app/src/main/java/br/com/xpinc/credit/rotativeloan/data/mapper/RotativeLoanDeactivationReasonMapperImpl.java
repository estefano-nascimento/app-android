package br.com.xpinc.credit.rotativeloan.data.mapper;

import br.com.xpinc.credit.rotativeloan.data.response.RotativeLoanDeactivationReasonResponse;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanDeactivationReasonModel;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0007\u0010\u000b"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapperImpl;", "Lbr/com/xpinc/credit/rotativeloan/data/mapper/RotativeLoanDeactivationReasonMapper;", "<init>", "()V", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;", "p0", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "IsEnabledMessage", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel;", "Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;", "(Lbr/com/xpinc/credit/rotativeloan/data/response/RotativeLoanDeactivationReasonResponse$ReasonResponse;)Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanDeactivationReasonModel$Reason;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanDeactivationReasonMapperImpl implements RotativeLoanDeactivationReasonMapper {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public RotativeLoanDeactivationReasonMapperImpl() {
    }

    @Override // br.com.xpinc.credit.rotativeloan.data.mapper.RotativeLoanDeactivationReasonMapper
    public final RotativeLoanDeactivationReasonModel IsEnabledMessage(RotativeLoanDeactivationReasonResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RotativeLoanDeactivationReasonModel rotativeLoanDeactivationReasonModel = new RotativeLoanDeactivationReasonModel(p0.getNavigationTitle(), p0.getTitle(), p0.getDescription(), IsEnabledMessage(p0.getReason()), p0.getButtonName());
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return rotativeLoanDeactivationReasonModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanDeactivationReasonModel.Reason IsEnabledMessage(RotativeLoanDeactivationReasonResponse.ReasonResponse p0) {
        int i = 2 % 2;
        String title = p0.getTitle();
        List<RotativeLoanDeactivationReasonResponse.OptionResponse> options = p0.getOptions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(options, 10));
        for (RotativeLoanDeactivationReasonResponse.OptionResponse optionResponse : options) {
            arrayList.add(new RotativeLoanDeactivationReasonModel.Option(optionResponse.getId(), optionResponse.getText(), optionResponse.getHint()));
        }
        RotativeLoanDeactivationReasonModel.Reason reason = new RotativeLoanDeactivationReasonModel.Reason(title, arrayList);
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return reason;
    }
}
