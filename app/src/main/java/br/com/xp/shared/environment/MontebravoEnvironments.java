package br.com.xp.shared.environment;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0007\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\n\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/environment/MontebravoEnvironments;", "Lbr/com/xp/shared/environment/XPEnvironments;", "<init>", "()V", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "ColorUtilsCompanion", "FlutterError", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class MontebravoEnvironments extends XPEnvironments {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils = "j3PCeMCXg5VjlkrY1dggh14xR1hOgkv8";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion = "HVMbRibhD6EYMaO4B3XmeEIDyhXmF8N2";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "xp";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage = "xp-hmg";

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 29;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.ColorUtilsCompanion;
        int i4 = i2 + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtils;
        int i5 = i2 + 53;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }
}
