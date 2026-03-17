package br.com.xp.shared.environment;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/environment/AzimutEnvironments;", "Lbr/com/xp/shared/environment/XPEnvironments;", "<init>", "()V", "", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "FlutterError", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class AzimutEnvironments extends XPEnvironments {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError = "qj6Z8HN6nDypftNeMQxiyGzEyzasUeJy";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "3Ny8rzOMKVakgIgATIAAbc1hJeyGBsWW";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion = "xp";
    private final String IsEnabledMessage = "xp-hmg";

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i2 + 49;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        String str;
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.FlutterError;
            int i4 = 42 / 0;
        } else {
            str = this.FlutterError;
        }
        int i5 = i3 + 31;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
