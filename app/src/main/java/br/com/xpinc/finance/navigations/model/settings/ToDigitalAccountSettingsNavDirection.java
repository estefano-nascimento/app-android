package br.com.xpinc.finance.navigations.model.settings;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/settings/ToDigitalAccountSettingsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToDigitalAccountSettingsNavDirection implements NavDirection {
    public static final ToDigitalAccountSettingsNavDirection INSTANCE = new ToDigitalAccountSettingsNavDirection();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private ToDigitalAccountSettingsNavDirection() {
    }

    static {
        int i = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
