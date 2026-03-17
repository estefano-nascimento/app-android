package br.com.xpinc.finance.navigations.model.pix;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/pix/ToPixWithdrawSearch;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToPixWithdrawSearch implements NavDirection {
    private static int ColorUtilsCompanion = 1;
    public static final ToPixWithdrawSearch INSTANCE = new ToPixWithdrawSearch();
    private static int IsEnabledMessage;

    private ToPixWithdrawSearch() {
    }

    static {
        int i = ColorUtilsCompanion + 11;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
