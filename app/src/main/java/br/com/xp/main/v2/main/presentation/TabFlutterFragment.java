package br.com.xp.main.v2.main.presentation;

import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment;
import io.flutter.embedding.android.RenderMode;
import io.flutter.embedding.android.TransparencyMode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000f\u001a\u00020\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000b\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0011\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00168\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xp/main/v2/main/presentation/TabFlutterFragment;", "Lbr/com/xpinc/mobile/commons/flutter/host/CommonsFlutterFragment;", "<init>", "()V", "", "ColorUtils", "Ljava/lang/String;", "getEngineId", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Lio/flutter/embedding/android/RenderMode;", "FlutterError", "Lio/flutter/embedding/android/RenderMode;", "getEngineRenderMode", "()Lio/flutter/embedding/android/RenderMode;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Z", "getShouldAttachEngineToActivity", "()Z", "getXpInitialRoute", "Lio/flutter/embedding/android/TransparencyMode;", "Lio/flutter/embedding/android/TransparencyMode;", "getTransparency", "()Lio/flutter/embedding/android/TransparencyMode;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabFlutterFragment extends CommonsFlutterFragment {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion = "tab-engine";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RenderMode ColorUtilsCompanion = RenderMode.surface;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError = true;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage = "/global_experience/products";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final TransparencyMode ColorUtils = TransparencyMode.opaque;

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getXpInitialRoute() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 83;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final TransparencyMode getTransparency() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 95;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        TransparencyMode transparencyMode = this.ColorUtils;
        int i5 = i2 + 75;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return transparencyMode;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final boolean getShouldAttachEngineToActivity() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        boolean z = this.FlutterError;
        int i5 = i3 + 13;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final RenderMode getEngineRenderMode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterFragment
    public final String getEngineId() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 59;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return str;
    }
}
