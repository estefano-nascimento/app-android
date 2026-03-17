package br.com.xp.shared.environment;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\t\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/environment/WhgEnvironments;", "Lbr/com/xp/shared/environment/XPEnvironments;", "<init>", "()V", "", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class WhgEnvironments extends XPEnvironments {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "uMNcLxRCESi4AcW4HcbBYxs1xjdMB6Oi";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage = "dZhuhlMC7jSwFtxJ8uSGvbXGIbB9ENAW";
    private final String IsEnabledMessageCompanion = "xp";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils = "xp-hmg";

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i2 + 43;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
