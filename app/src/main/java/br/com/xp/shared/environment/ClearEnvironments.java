package br.com.xp.shared.environment;

import br.com.xp.notificationcenter.domain.model.AppName;
import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u000e8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0005\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u000e8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018R\u0014\u0010\f\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0007\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\r\u0010\u0017"}, d2 = {"Lbr/com/xp/shared/environment/ClearEnvironments;", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ToggleMessageCompanion", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtilsCompanion", "WakelockPlusApiCompanioncodec2", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "IsEnabledMessage", "WakelockPlusApi", "FlutterError", "Lbr/com/xp/notificationcenter/network/Environment;", "Messages_gKt", "Lbr/com/xp/notificationcenter/network/Environment;", "ColorUtils", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lbr/com/xp/notificationcenter/network/Environment;", "ToggleMessage", "WakelockPlusApiCompanion", "", "Ljava/lang/String;", "()Ljava/lang/String;", "ArtificialStackFrames"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClearEnvironments implements IEnvironmentConfig {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Environment Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Environments IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Environment ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Environment WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Environments ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Environments FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Environment ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Environments IsEnabledMessageCompanion;

    public ClearEnvironments() {
        String strAccess$getURL_SUFFIX$p = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb = new StringBuilder("https://api-hml");
        sb.append(strAccess$getURL_SUFFIX$p);
        this.ColorUtilsCompanion = new Environments("clear", ClearEnvironmentsKt.access$getHML_SUBSCRIPTION_KEY$p(), sb.toString(), "https://apis-hml.clear.com.br/", "https://apis-hml.clear.com.br/", true, EnvironmentType.ColorUtilsCompanion, ClearEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), ClearEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-hml.xpi.com.br/");
        String strAccess$getURL_SUFFIX$p2 = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb2 = new StringBuilder("https://api");
        sb2.append(strAccess$getURL_SUFFIX$p2);
        this.IsEnabledMessageCompanion = new Environments("clear", ClearEnvironmentsKt.access$getPRD_SUBSCRIPTION_KEY$p(), sb2.toString(), "https://apis.clear.com.br/", "https://apis.clear.com.br/", false, EnvironmentType.ColorUtils, ClearEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), ClearEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis.xpi.com.br/");
        String strAccess$getURL_SUFFIX$p3 = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb3 = new StringBuilder("https://api-dsv");
        sb3.append(strAccess$getURL_SUFFIX$p3);
        this.IsEnabledMessage = new Environments("clear", ClearEnvironmentsKt.access$getDSV_SUBSCRIPTION_KEY$p(), sb3.toString(), "https://apis-dsv.clear.com.br/", "https://apis-dsv.clear.com.br/", true, EnvironmentType.IsEnabledMessage, ClearEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), ClearEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-dsv.xpi.com.br/");
        this.FlutterError = new Environments("clear", "EMPTY_SUBSCRIPTION", "https://xpi.mockable.io/", "https://xpi.mockable.io/", "https://xpi.mockable.io/", true, EnvironmentType.FlutterError, ClearEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), ClearEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), null, 512, null);
        String strAccess$getURL_SUFFIX$p4 = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb4 = new StringBuilder("https://api-hml");
        sb4.append(strAccess$getURL_SUFFIX$p4);
        this.ColorUtils = new Environment(sb4.toString(), ClearEnvironmentsKt.access$getHML_SUBSCRIPTION_KEY$p(), AppName.APP_XP_INVESTIMENTOS, BuildType.HOMOL, null, null, 48, null);
        String strAccess$getURL_SUFFIX$p5 = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb5 = new StringBuilder("https://api");
        sb5.append(strAccess$getURL_SUFFIX$p5);
        this.ToggleMessage = new Environment(sb5.toString(), ClearEnvironmentsKt.access$getPRD_SUBSCRIPTION_KEY$p(), AppName.APP_XP_INVESTIMENTOS, BuildType.RELEASE, null, null, 48, null);
        String strAccess$getURL_SUFFIX$p6 = ClearEnvironmentsKt.access$getURL_SUFFIX$p();
        StringBuilder sb6 = new StringBuilder("https://api-dsv");
        sb6.append(strAccess$getURL_SUFFIX$p6);
        this.Messages_gKt = new Environment(sb6.toString(), ClearEnvironmentsKt.access$getDSV_SUBSCRIPTION_KEY$p(), AppName.APP_XP_INVESTIMENTOS, BuildType.DEBUG, null, null, 48, null);
        this.WakelockPlusApiCompanion = new Environment("https://clear.mockable.io/", "EMPTY_SUBSCRIPTION", AppName.APP_XP_INVESTIMENTOS, BuildType.MOCK, null, null, 48, null);
        this.ToggleMessageCompanion = "NDw3AOtdDoRVimo4svewi7QBxrpVGSVG";
        this.WakelockPlusApi = "WPzpjMubJIH8o7iJlmb8Q8lzQIg2e0Da";
        this.ArtificialStackFrames = "clear";
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = "clear-hmg";
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = IEnvironmentConfig.DefaultImpls.FlutterError(this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 95;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return strFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IEnvironmentConfig.DefaultImpls.IsEnabledMessage(this);
        int i4 = WakelockPlusApiCodec + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessage;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 113;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Environments environmentsMessages_gKt = IEnvironmentConfig.DefaultImpls.Messages_gKt(this);
        int i4 = WakelockPlusApiCodec + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return environmentsMessages_gKt;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentToggleMessage = IEnvironmentConfig.DefaultImpls.ToggleMessage(this);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 5;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 24 / 0;
        }
        return environmentToggleMessage;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        int i4 = i3 % 2;
        Environments environments = this.IsEnabledMessageCompanion;
        int i5 = i2 + 69;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return environments;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 89;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        String str = this.ArtificialStackFrames;
        int i5 = i3 + 89;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.ToggleMessageCompanion;
        int i4 = i3 + 105;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 57 / 0;
        }
        return str;
    }
}
