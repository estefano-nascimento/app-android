package br.com.xp.shared.environment;

import br.com.xp.notificationcenter.domain.model.AppName;
import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000f\u0010\u0013R\u0014\u0010\f\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u000f\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0007\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\r\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017"}, d2 = {"Lbr/com/xp/shared/environment/RicoEnvironments;", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtils", "WakelockPlusApiCompanioncodec2", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "FlutterError", "Messages_gKt", "ColorUtilsCompanion", "Lbr/com/xp/notificationcenter/network/Environment;", "ToggleMessageCompanion", "Lbr/com/xp/notificationcenter/network/Environment;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xp/notificationcenter/network/Environment;", "ToggleMessage", "WakelockPlusApiCompanion", "", "Ljava/lang/String;", "()Ljava/lang/String;", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class RicoEnvironments implements IEnvironmentConfig {
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Environments ColorUtils = new Environments("RICO", "913f1806c69243d88e66f070900d289d", "https://api-hml.rico.com.vc/", "https://apis-hml.rico.com.vc/", "https://apis-hml.rico.com.vc/", true, EnvironmentType.ColorUtilsCompanion, RicoEnvironmentsKt.access$getRICO_SSL_PINNING_FINGERPRINTS$p(), RicoEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-hml.xpi.com.br/");

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Environments FlutterError = new Environments("RICO", "3e4697b88fbf4efab49fbc07f1234c35", "https://api.rico.com.vc/", "https://apis.rico.com.vc/", "https://apis.rico.com.vc/", false, EnvironmentType.ColorUtils, RicoEnvironmentsKt.access$getRICO_SSL_PINNING_FINGERPRINTS$p(), RicoEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis.xpi.com.br/");
    private final Environments IsEnabledMessageCompanion = new Environments("RICO", "913f1806c69243d88e66f070900d289d", "https://api-dev.rico.com.vc/", "https://apis-dev.rico.com.vc/", "https://apis-dev.rico.com.vc/", true, EnvironmentType.IsEnabledMessage, RicoEnvironmentsKt.access$getRICO_SSL_PINNING_FINGERPRINTS$p(), RicoEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-dsv.xpi.com.br/");

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Environments ColorUtilsCompanion = new Environments("RICO", "EMPTY_SUBSCRIPTION", "https://xpi.mockable.io/", "https://xpi.mockable.io/", "https://xpi.mockable.io/", true, EnvironmentType.FlutterError, RicoEnvironmentsKt.access$getRICO_SSL_PINNING_FINGERPRINTS$p(), RicoEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), null, 512, null);

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Environment IsEnabledMessage = new Environment("https://api-hml.rico.com.vc/", "591b6ff160ac4ae9a73f3fa162609f7e", AppName.APP_RICO, BuildType.HOMOL, null, null, 48, null);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Environment ToggleMessage = new Environment("https://api.rico.com.vc/", "3e4697b88fbf4efab49fbc07f1234c35", AppName.APP_RICO, BuildType.RELEASE, null, null, 48, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Environment Messages_gKt = new Environment("https://api-hml.rico.com.vc/", "913f1806c69243d88e66f070900d289d", AppName.APP_RICO, BuildType.DEBUG, null, null, 48, null);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Environment ToggleMessageCompanion = new Environment("https://xpi.mockable.io/", "EMPTY_SUBSCRIPTION", AppName.APP_RICO, BuildType.MOCK, null, null, 48, null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApi = "IabGQpYAcyYT1YMXfXhPMlmDqsnrxz7k";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanion = "gStdaDgAVxweIaURWhkJLj8AaRyPkldX";

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanioncodec2 = "rco";

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanionExternalSyntheticLambda0 = "rco-hmg";

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            return IEnvironmentConfig.DefaultImpls.FlutterError(this);
        }
        IEnvironmentConfig.DefaultImpls.FlutterError(this);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IEnvironmentConfig.DefaultImpls.IsEnabledMessage(this);
        int i4 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 3;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Environments environmentsMessages_gKt = IEnvironmentConfig.DefaultImpls.Messages_gKt(this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            return environmentsMessages_gKt;
        }
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentToggleMessage = IEnvironmentConfig.DefaultImpls.ToggleMessage(this);
        int i4 = WakelockPlusApiCodec + 121;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            return environmentToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 125;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        Environment environment = this.ToggleMessage;
        int i5 = i2 + 23;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        int i6 = i5 % 2;
        return environment;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Environments environments = this.FlutterError;
        int i4 = i3 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 87 / 0;
        }
        return environments;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 69;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        String str = this.WakelockPlusApiCompanioncodec2;
        int i5 = i3 + 57;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 41;
        WakelockPlusApiCodec = i3 % 128;
        int i4 = i3 % 2;
        String str = this.WakelockPlusApi;
        int i5 = i2 + 109;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
