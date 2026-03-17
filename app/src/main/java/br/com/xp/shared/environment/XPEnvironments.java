package br.com.xp.shared.environment;

import br.com.xp.notificationcenter.domain.model.AppName;
import br.com.xp.notificationcenter.domain.model.BuildType;
import br.com.xp.notificationcenter.network.Environment;
import br.com.xp.shared.environment.IEnvironmentConfig;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import com.squareup.moshi.Moshi;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\t\u001a\u00020\u000f8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\u00020\u000f8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0013\u001a\u00020\u000f8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0011R\u0014\u0010\r\u001a\u00020\u000f8\u0016X\u0097\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u001a\u0010\u0010\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u000e\u0010\u0017\u001a\u0004\b\u000e\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u001a\u0010\u0019\u001a\u00020\u00168\u0017X\u0097D¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0016X\u0097D¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017"}, d2 = {"Lbr/com/xp/shared/environment/XPEnvironments;", "Lbr/com/xp/shared/environment/IEnvironmentConfig;", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "WakelockPlusApi", "Lbr/com/xpinc/mobile/commons/environment/Environments;", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/mobile/commons/environment/Environments;", "ColorUtilsCompanion", "FlutterError", "WakelockPlusApiCompanion", "ColorUtils", "Lbr/com/xp/notificationcenter/network/Environment;", "ToggleMessage", "Lbr/com/xp/notificationcenter/network/Environment;", "WakelockPlusApiCompanioncodec2", "ToggleMessageCompanion", "()Lbr/com/xp/notificationcenter/network/Environment;", "Messages_gKt", "", "Ljava/lang/String;", "()Ljava/lang/String;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class XPEnvironments implements IEnvironmentConfig {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ICustomTabsCallbackDefault = 1;
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Environment ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Environment IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Environment WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Environment Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Environments IsEnabledMessage = new Environments(null, "591b6ff160ac4ae9a73f3fa162609f7e", "https://api-hml.xpi.com.br/", "https://apis-hml.xpi.com.br/", "https://apis-hml.xpi.com.br/", true, EnvironmentType.ColorUtilsCompanion, XPEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), XPEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-hml.xpi.com.br/", 1, null);

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final Environments ColorUtilsCompanion = new Environments(null, "3508e3a662fd4528b6097924f18dd3d0", "https://api.xpi.com.br/", "https://apis.xpi.com.br/", "https://apis.xpi.com.br/", false, EnvironmentType.ColorUtils, XPEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), XPEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis.xpi.com.br/", 1, null);

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Environments FlutterError = new Environments(null, "7935281f47a949488cd2df740553ae24", "https://api-dsv.xpi.com.br/", "https://apis-dsv.xpi.com.br/", "https://apis-dsv.xpi.com.br/", true, EnvironmentType.IsEnabledMessage, XPEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), XPEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://apis-dsv.xpi.com.br/", 1, null);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Environments ColorUtils = new Environments(null, "EMPTY_SUBSCRIPTION", "https://xpi.mockable.io/", "https://xpi.mockable.io/", "https://xpi.mockable.io/", true, EnvironmentType.FlutterError, XPEnvironmentsKt.access$getSSL_PINNING_FINGERPRINTS$p(), XPEnvironmentsKt.access$getAPP_PINNING_DOMAINS$p(), "https://xpi.mockable.io/", 1, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ToggleMessage = "4Y2bIZs3HLSllyhE8IXUbycTKqaWG4MM";

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApi = "aCH68MRZJn1LTAAcPS1JGC0pfOWwG6XR";

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String WakelockPlusApiCodec = "xp";

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String WakelockPlusApiCompanionExternalSyntheticLambda0 = "xp_hmg";

    public XPEnvironments() {
        List list = null;
        String str = "https://api-hml.xpi.com.br/";
        String str2 = "591b6ff160ac4ae9a73f3fa162609f7e";
        List list2 = null;
        Moshi moshi = null;
        int i = 48;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.IsEnabledMessageCompanion = new Environment(str, str2, AppName.APP_XP_INVESTIMENTOS, BuildType.HOMOL, list2, moshi, i, defaultConstructorMarker);
        String str3 = "https://api.xpi.com.br/";
        String str4 = "3508e3a662fd4528b6097924f18dd3d0";
        Moshi moshi2 = null;
        int i2 = 48;
        DefaultConstructorMarker defaultConstructorMarker2 = null;
        this.Messages_gKt = new Environment(str3, str4, AppName.APP_XP_INVESTIMENTOS, BuildType.RELEASE, list, moshi2, i2, defaultConstructorMarker2);
        String str5 = "https://api-dsv.xpi.com.br/";
        String str6 = "7935281f47a949488cd2df740553ae24";
        this.ToggleMessageCompanion = new Environment(str5, str6, AppName.APP_XP_INVESTIMENTOS, BuildType.DEBUG, list2, moshi, i, defaultConstructorMarker);
        String str7 = "https://xpi.mockable.io/";
        String str8 = "EMPTY_SUBSCRIPTION";
        this.WakelockPlusApiCompanion = new Environment(str7, str8, AppName.APP_XP_INVESTIMENTOS, BuildType.MOCK, list, moshi2, i2, defaultConstructorMarker2);
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 11;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = IEnvironmentConfig.DefaultImpls.FlutterError(this);
        int i4 = ICustomTabsCallbackDefault + 9;
        WakelockPlusApiCodec = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 19;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessage = IEnvironmentConfig.DefaultImpls.IsEnabledMessage(this);
        int i4 = ICustomTabsCallbackDefault + 31;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 99;
        ICustomTabsCallbackDefault = i2 % 128;
        int i3 = i2 % 2;
        Environments environmentsMessages_gKt = IEnvironmentConfig.DefaultImpls.Messages_gKt(this);
        int i4 = WakelockPlusApiCodec + 35;
        ICustomTabsCallbackDefault = i4 % 128;
        int i5 = i4 % 2;
        return environmentsMessages_gKt;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessage() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 75;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Environment environmentToggleMessage = IEnvironmentConfig.DefaultImpls.ToggleMessage(this);
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        return environmentToggleMessage;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/shared/environment/XPEnvironments$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environment ToggleMessageCompanion() {
        Environment environment;
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault;
        int i3 = i2 + 93;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            environment = this.Messages_gKt;
            int i4 = 66 / 0;
        } else {
            environment = this.Messages_gKt;
        }
        int i5 = i2 + 125;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return environment;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public final Environments IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec;
        int i3 = i2 + 83;
        ICustomTabsCallbackDefault = i3 % 128;
        int i4 = i3 % 2;
        Environments environments = this.ColorUtilsCompanion;
        int i5 = i2 + 25;
        ICustomTabsCallbackDefault = i5 % 128;
        if (i5 % 2 != 0) {
            return environments;
        }
        throw null;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 5;
        int i3 = i2 % 128;
        ICustomTabsCallbackDefault = i3;
        int i4 = i2 % 2;
        String str = this.WakelockPlusApiCodec;
        int i5 = i3 + 71;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Override // br.com.xp.shared.environment.IEnvironmentConfig
    public String ColorUtils() {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 37;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ToggleMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 105;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }
}
