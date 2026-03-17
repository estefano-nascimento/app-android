package br.com.xp.shared.environment;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0096D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0097D¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006"}, d2 = {"Lbr/com/xp/shared/environment/ModalEnvironments;", "Lbr/com/xp/shared/environment/XPEnvironments;", "<init>", "()V", "", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ModalEnvironments extends XPEnvironments {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final String IsEnabledMessage = "qdXyYLZ3bVI1jqUxI5ix4zXNUCoeAUEH";

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String FlutterError = "EN9g8d0DVOcmUoAXJFABiP4a6LZyFc4s";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion = "xp";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String ColorUtils = "xp-hmg";

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 87;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.XPEnvironments, br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
