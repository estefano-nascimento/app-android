package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixMyLimitsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToPixMyLimitsNavDirection implements NavDirection {
    public static final ToPixMyLimitsNavDirection INSTANCE = new ToPixMyLimitsNavDirection();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private ToPixMyLimitsNavDirection() {
    }

    static {
        int i = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
