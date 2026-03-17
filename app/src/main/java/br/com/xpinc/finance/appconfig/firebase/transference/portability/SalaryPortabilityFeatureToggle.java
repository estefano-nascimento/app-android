package br.com.xpinc.finance.appconfig.firebase.transference.portability;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/SalaryPortabilityFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/ISalaryPortabilityFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "IsEnabledMessageCompanion", "()Z", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SalaryPortabilityFeatureToggle implements ISalaryPortabilityFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RemoteConfig IsEnabledMessage;

    @Inject
    public SalaryPortabilityFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = remoteConfig;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.transference.portability.ISalaryPortabilityFeatureToggle
    public final boolean IsEnabledMessageCompanion() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessage;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object obj = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i2 = ColorUtils + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_portability_enabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i4 = ColorUtilsCompanion + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    remoteConfig.IsEnabledMessageCompanion().getLong("is_portability_enabled");
                    throw null;
                }
                remoteConfig.IsEnabledMessageCompanion().getLong("is_portability_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                int i5 = ColorUtilsCompanion + 5;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("is_portability_enabled");
                    int i6 = 50 / 0;
                } else {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("is_portability_enabled");
                }
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("is_portability_enabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("is_portability_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool == null) {
            return false;
        }
        int i7 = ColorUtils + 25;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return bool.booleanValue();
        }
        bool.booleanValue();
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/transference/portability/SalaryPortabilityFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 15;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
