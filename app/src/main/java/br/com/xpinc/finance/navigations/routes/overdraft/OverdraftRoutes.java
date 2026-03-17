package br.com.xpinc.finance.navigations.routes.overdraft;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.RouteFlutter;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/routes/overdraft/OverdraftRoutes;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;", "<init>", "()V", "", "FlutterError", "()Ljava/lang/String;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverdraftRoutes implements RouteFlutter {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    public static final OverdraftRoutes INSTANCE = new OverdraftRoutes();
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    private OverdraftRoutes() {
    }

    public static String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return "/finance/overdraft/additional_limit_details";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 111;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return "/finance/overdraft_activation";
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 81;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
