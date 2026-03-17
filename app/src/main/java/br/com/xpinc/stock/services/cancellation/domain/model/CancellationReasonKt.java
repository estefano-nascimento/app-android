package br.com.xpinc.stock.services.cancellation.domain.model;

import br.com.xpinc.stock.services.cancellation.data.model.CancellationBannerResponse;
import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonResponse;", "Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonResponse;)Lbr/com/xpinc/stock/services/cancellation/domain/model/CancellationReason;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class CancellationReasonKt {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public static final CancellationReason ColorUtilsCompanion(CancellationReasonResponse cancellationReasonResponse) {
        CancellationBanner cancellationBannerColorUtils;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cancellationReasonResponse, "");
        int id = cancellationReasonResponse.getId();
        String text = cancellationReasonResponse.getText();
        String type = cancellationReasonResponse.getType();
        CancellationBannerResponse banner = cancellationReasonResponse.getBanner();
        if (banner != null) {
            cancellationBannerColorUtils = CancellationBannerKt.ColorUtils(banner);
            int i4 = IsEnabledMessage + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 4 / 4;
            }
        } else {
            cancellationBannerColorUtils = null;
        }
        CancellationReason cancellationReason = new CancellationReason(id, text, type, cancellationBannerColorUtils, cancellationReasonResponse.getAnalyticsScreenValue());
        int i6 = ColorUtils + 51;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return cancellationReason;
    }
}
