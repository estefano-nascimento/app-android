package br.com.xpinc.stock.tabbar.tabs;

import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u000f8\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0013\u001a\u00020\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarWatchlistFlutterFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "IsEnabledMessage", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "FlutterError", "Lio/flutter/embedding/android/RenderMode;", "ColorUtilsCompanion", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "", "Z", "getShouldAttachEngineToActivity", "()Z", "IsEnabledMessageCompanion", "getXpInitialRoute", "ColorUtils", "Lio/flutter/embedding/android/TransparencyMode;", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTabBarWatchlistFlutterFragment extends CommonsFlutterFragment {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError = "stocks-watchlist-engine";
    private final RenderMode ColorUtilsCompanion = RenderMode.surface;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils = "/stocks/watchlist/main_page";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TransparencyMode IsEnabledMessageCompanion = TransparencyMode.opaque;

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        String str;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 != 0) {
            str = this.ColorUtils;
            int i4 = 45 / 0;
        } else {
            str = this.ColorUtils;
        }
        int i5 = i3 + 93;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i3 + 55;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 3;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
