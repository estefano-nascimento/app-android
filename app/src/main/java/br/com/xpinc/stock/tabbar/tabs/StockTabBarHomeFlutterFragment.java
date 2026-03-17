package br.com.xpinc.stock.tabbar.tabs;

import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0014\u001a\u00020\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/stock/tabbar/tabs/StockTabBarHomeFlutterFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "IsEnabledMessage", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "ColorUtils", "Lio/flutter/embedding/android/RenderMode;", "ColorUtilsCompanion", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "FlutterError", "", "Z", "getShouldAttachEngineToActivity", "()Z", "IsEnabledMessageCompanion", "getXpInitialRoute", "Lio/flutter/embedding/android/TransparencyMode;", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTabBarHomeFlutterFragment extends CommonsFlutterFragment {
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String ColorUtils = "stocks-home-engine";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final RenderMode FlutterError = RenderMode.surface;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "/stocks/home";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TransparencyMode IsEnabledMessageCompanion = TransparencyMode.opaque;

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 37;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i2 + 3;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 85;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransparencyMode transparencyMode = this.IsEnabledMessageCompanion;
        int i5 = i2 + 95;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return transparencyMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.IsEnabledMessage;
        int i4 = i3 + 53;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        RenderMode renderMode = this.FlutterError;
        int i5 = i3 + 27;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return renderMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 117;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtils;
        int i5 = i2 + 45;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
