package br.com.xp.main.v2.main.dashboard.presentation;

import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u000f8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0010\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u001a\u0010\u0016\u001a\u00020\u00158\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xp/main/v2/main/dashboard/presentation/HomeFlutterFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "ColorUtilsCompanion", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "IsEnabledMessage", "Lio/flutter/embedding/android/RenderMode;", "ColorUtils", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "", "FlutterError", "Z", "getShouldAttachEngineToActivity", "()Z", "getXpInitialRoute", "Lio/flutter/embedding/android/TransparencyMode;", "IsEnabledMessageCompanion", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HomeFlutterFragment extends CommonsFlutterFragment {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage = "home-flutter-engine";
    private final RenderMode ColorUtils = RenderMode.surface;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion = true;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError = "/global_experience/bifrost";
    private final TransparencyMode IsEnabledMessageCompanion = TransparencyMode.opaque;

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.FlutterError;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 111;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        TransparencyMode transparencyMode = this.IsEnabledMessageCompanion;
        int i5 = i3 + 61;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 16 / 0;
        }
        return transparencyMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.ColorUtilsCompanion;
            int i4 = 2 / 0;
        } else {
            z = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 83;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 23 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        String str;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 105;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.IsEnabledMessage;
            int i4 = 55 / 0;
        } else {
            str = this.IsEnabledMessage;
        }
        int i5 = i2 + 25;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
