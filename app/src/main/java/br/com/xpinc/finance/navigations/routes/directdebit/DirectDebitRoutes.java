package br.com.xpinc.finance.navigations.routes.directdebit;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.RouteFlutter;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/navigations/routes/directdebit/DirectDebitRoutes;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/RouteFlutter;", "<init>", "()V", "", "ColorUtils", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DirectDebitRoutes implements RouteFlutter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public static final DirectDebitRoutes INSTANCE = new DirectDebitRoutes();
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    private DirectDebitRoutes() {
    }

    public static String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 79;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return "/finance/auto_debit_list";
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 97;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
