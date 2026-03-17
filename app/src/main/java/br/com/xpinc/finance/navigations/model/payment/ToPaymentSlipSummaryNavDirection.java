package br.com.xpinc.finance.navigations.model.payment;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/payment/ToPaymentSlipSummaryNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;", "antifraudData", "<init>", "(Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;)V", "Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;", "getAntifraudData", "()Lbr/com/xpinc/finance/navigations/model/payment/BilletAntifraudData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToPaymentSlipSummaryNavDirection implements NavDirection {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final BilletAntifraudData antifraudData;

    public ToPaymentSlipSummaryNavDirection(BilletAntifraudData billetAntifraudData) {
        this.antifraudData = billetAntifraudData;
    }

    public final BilletAntifraudData getAntifraudData() {
        BilletAntifraudData billetAntifraudData;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            billetAntifraudData = this.antifraudData;
            int i4 = 81 / 0;
        } else {
            billetAntifraudData = this.antifraudData;
        }
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return billetAntifraudData;
        }
        throw null;
    }
}
