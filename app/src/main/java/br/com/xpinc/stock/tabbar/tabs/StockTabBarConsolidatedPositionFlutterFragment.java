package br.com.xpinc.stock.tabbar.tabs;

import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarConsolidatedPositionFlutterFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lio/flutter/embedding/android/RenderMode;", "IsEnabledMessage", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "", "Z", "getShouldAttachEngineToActivity", "()Z", "ColorUtils", "getXpInitialRoute", "FlutterError", "Lio/flutter/embedding/android/TransparencyMode;", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTabBarConsolidatedPositionFlutterFragment extends CommonsFlutterFragment {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "stocks-consolidated-position-engine";

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RenderMode IsEnabledMessageCompanion = RenderMode.surface;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils = true;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String FlutterError = "/stocks/position/consolidated";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TransparencyMode IsEnabledMessage = TransparencyMode.opaque;

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        TransparencyMode transparencyMode = this.IsEnabledMessage;
        int i4 = i3 + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 98 / 0;
        }
        return transparencyMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        boolean z = this.ColorUtils;
        int i5 = i3 + 55;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        RenderMode renderMode = this.IsEnabledMessageCompanion;
        int i5 = i3 + 41;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return renderMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 101;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 63;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
