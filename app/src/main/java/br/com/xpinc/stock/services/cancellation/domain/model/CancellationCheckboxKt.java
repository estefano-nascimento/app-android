package br.com.xpinc.stock.services.cancellation.domain.model;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationCheckboxResponse;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationCheckbox;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CancellationCheckboxKt {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    public static final CancellationCheckbox IsEnabledMessageCompanion(CancellationCheckboxResponse cancellationCheckboxResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cancellationCheckboxResponse, "");
        CancellationCheckbox cancellationCheckbox = new CancellationCheckbox(cancellationCheckboxResponse.getText());
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return cancellationCheckbox;
    }
}
