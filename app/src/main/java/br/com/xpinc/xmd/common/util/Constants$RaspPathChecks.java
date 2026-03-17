package br.com.xpinc.xmd.common.util;

import br.com.xpinc.finance.digitalaccount.service.api.model.Endpoints;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"br/com/xpinc/xmd/common/util/Constants$RaspPathChecks", "", "<init>", "()V", "xmd_release"}, k = 1, mv = {1, 7, 1})
public final class Constants$RaspPathChecks {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 1;
    public static final Constants$RaspPathChecks IsEnabledMessageCompanion = new Constants$RaspPathChecks();
    public static final List<String> FlutterError = CollectionsKt.listOf((Object[]) new String[]{"authentication/oauth/token", "authentication-dtvm/oauth/token", "authentication-advisor/v1/oauth/token"});
    public static final List<String> ColorUtils = CollectionsKt.listOf((Object[]) new String[]{"authentication/oauth/token", "authentication-dtvm/oauth/token", "authentication-advisor/v1/oauth/token"});
    public static final List<String> IsEnabledMessage = CollectionsKt.listOf((Object[]) new String[]{"authentication/oauth/token", "authentication-dtvm/oauth/token", "authentication-advisor/v1/oauth/token"});
    public static final List<String> ColorUtilsCompanion = CollectionsKt.listOf((Object[]) new String[]{"authentication-advisor/v1/password/forgot", "authentication-advisor/v1/mfa/associate", "ifa-hub-mobile/v1/advisors/big-numbers/summary", "ifa-hub-mobile/v1/advisors/big-numbers/details", "ifa-hub-mobile/legends-v1/user/get-photo", "ifa-hub-mobile/v1/advisors/notifications/configuration-categorized", "ifa-hub-mobile/v1/advisor/U018608/customers/recent-favorited-viewed", "accesscontroller/user", "portfolio/risk", "portfolio/summary", "watchlist/tickers", "authentication/oauth/token", "authentication-dtvm/oauth/token", "authentication-advisor/v1/oauth/token", "mobile-banners/v2/banners/N1_HOME_INVESTIMENTO", "wl/investment/investmentscreen", "xpinc-fixedincome-mobile-bff/v3/filter-options", "v1/investment-funds/shelf-filters", "xpinc-variableincome-offering-mobile-bff/v2/customers/get-view-list-filters", "coe-yield-mobile/v2/assets", "corprev-apim-mobile/v1/shelf/funds/filters", "xpinc-treasury-mobile-bff/v3/shelf/header", Endpoints.GET_OVERDRAFT, "card-limit-bff/api/v1/home/limit", "mobile-first-navigation/v1/profile", "registration/v2/registration-screen", "registration/v1/personal-data/status"});

    public static List ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static List IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        List<String> list = ColorUtilsCompanion;
        int i5 = i3 + 125;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return list;
    }

    public static List IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage;
        }
        throw null;
    }

    public static List FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 7;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Constants$RaspPathChecks() {
    }

    static {
        int i = WakelockPlusApi + 33;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }
}
