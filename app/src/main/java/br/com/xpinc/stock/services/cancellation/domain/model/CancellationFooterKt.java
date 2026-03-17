package br.com.xpinc.stock.services.cancellation.domain.model;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationCheckboxResponse;
import br.com.xpinc.stock.services.cancellation.data.model.CancellationFooterResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFooterResponse;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationFooterResponse;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationFooter;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CancellationFooterKt {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static final CancellationFooter IsEnabledMessage(CancellationFooterResponse cancellationFooterResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationFooterResponse, "");
        String button = cancellationFooterResponse.getButton();
        CancellationCheckboxResponse checkbox = cancellationFooterResponse.getCheckbox();
        CancellationFooter cancellationFooter = new CancellationFooter(button, checkbox != null ? CancellationCheckboxKt.IsEnabledMessageCompanion(checkbox) : null);
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cancellationFooter;
    }
}
