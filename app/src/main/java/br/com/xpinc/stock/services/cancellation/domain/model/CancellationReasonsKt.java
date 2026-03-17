package br.com.xpinc.stock.services.cancellation.domain.model;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonsResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonsResponse;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonsResponse;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReasons;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CancellationReasonsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final CancellationReasons IsEnabledMessage(CancellationReasonsResponse cancellationReasonsResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationReasonsResponse, "");
        CancellationReasons cancellationReasons = new CancellationReasons(cancellationReasonsResponse.getHasOtp(), cancellationReasonsResponse.getToolbarTitle(), cancellationReasonsResponse.getTitle(), cancellationReasonsResponse.getDescription(), CancellationFormKt.IsEnabledMessageCompanion(cancellationReasonsResponse.getForm()), CancellationFooterKt.IsEnabledMessage(cancellationReasonsResponse.getFooter()));
        int i2 = IsEnabledMessage + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return cancellationReasons;
    }
}
