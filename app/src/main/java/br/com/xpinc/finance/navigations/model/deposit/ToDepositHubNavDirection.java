package br.com.xpinc.finance.navigations.model.deposit;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/deposit/ToDepositHubNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToDepositHubNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    public static final ToDepositHubNavDirection INSTANCE = new ToDepositHubNavDirection();
    private static int IsEnabledMessage;

    private ToDepositHubNavDirection() {
    }

    static {
        int i = IsEnabledMessage + 117;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
