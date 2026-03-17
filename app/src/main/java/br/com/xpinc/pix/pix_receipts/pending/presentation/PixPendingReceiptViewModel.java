package br.com.xpinc.pix.pix_receipts.pending.presentation;

import br.com.xpinc.mobile.commons.base.BaseViewModel;
import br.com.xpinc.pix.pix_receipts.pending.analytics.IPixPendingReceiptAnalytics;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_receipts/pending/presentation/PixPendingReceiptViewModel;", "Lbr/com/xpinc/mobile/commons/base/BaseViewModel;", "Lbr/com/xpinc/pix/pix_receipts/pending/analytics/IPixPendingReceiptAnalytics;", "p0", "<init>", "(Lbr/com/xpinc/pix/pix_receipts/pending/analytics/IPixPendingReceiptAnalytics;)V", "", "IsEnabledMessage", "()V", "ColorUtilsCompanion", "Lbr/com/xpinc/pix/pix_receipts/pending/analytics/IPixPendingReceiptAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixPendingReceiptViewModel extends BaseViewModel {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final IPixPendingReceiptAnalytics ColorUtilsCompanion;

    @Inject
    public PixPendingReceiptViewModel(IPixPendingReceiptAnalytics iPixPendingReceiptAnalytics) {
        Intrinsics.checkNotNullParameter(iPixPendingReceiptAnalytics, "");
        this.ColorUtilsCompanion = iPixPendingReceiptAnalytics;
    }

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
            int i3 = 50 / 0;
        } else {
            this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessage + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
