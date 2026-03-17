package br.com.xpinc.widgets.core.di;

import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/widgets/core/di/WidgetApigeeEnvironment;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtils", "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WidgetApigeeEnvironment {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public static final WidgetApigeeEnvironment INSTANCE = new WidgetApigeeEnvironment();

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private static final Environments ColorUtils = new Environments(null, "", "https://apis.xpi.com.br/", null, null, false, EnvironmentType.ColorUtils, null, null, null, 953, null);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private static final Environments IsEnabledMessageCompanion = new Environments(null, "", "https://apis-hml.xpi.com.br/", null, null, false, EnvironmentType.ColorUtilsCompanion, null, null, null, 953, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private static final Environments FlutterError = new Environments(null, "", "https://apis-dsv.xpi.com.br/", null, null, false, EnvironmentType.IsEnabledMessage, null, null, null, 953, null);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final Environments IsEnabledMessage = new Environments(null, "", "https://api-dsv.xpi.com.br/wiremock/", null, null, false, EnvironmentType.FlutterError, null, null, null, 953, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Environments ColorUtilsCompanion = new Environments(null, "", "http://10.0.2.2:8080/", null, null, false, EnvironmentType.IsEnabledMessageCompanion, null, null, null, 953, null);

    private WidgetApigeeEnvironment() {
    }

    static {
        int i = Messages_gKt + 79;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }
}
