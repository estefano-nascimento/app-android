package br.com.xpinc.finance.appconfig.firebase.overdraft;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/overdraft/IOverdraftFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "IsEnabledMessage", "()Z", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OverdraftFeatureToggle implements IOverdraftFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static final Companion Companion;
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig FlutterError;

    @Inject
    public OverdraftFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.FlutterError = remoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/overdraft/OverdraftFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfig = this.FlutterError;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object objFromJson = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i4 = IsEnabledMessage + 17;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_overdraft_enabled"));
                throw null;
            }
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_overdraft_enabled"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("is_overdraft_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i5 = ColorUtils + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("is_overdraft_enabled");
            int i7 = ColorUtils + 115;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            remoteConfig.IsEnabledMessageCompanion().getString("is_overdraft_enabled");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("is_overdraft_enabled");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.overdraft.IOverdraftFeatureToggle
    public final boolean IsEnabledMessageCompanion() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.FlutterError;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("send_antifraud_params_overdraft_enabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("send_antifraud_params_overdraft_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("send_antifraud_params_overdraft_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i2 = ColorUtils + 69;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("send_antifraud_params_overdraft_enabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("send_antifraud_params_overdraft_enabled");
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
        int i4 = IsEnabledMessage + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bool.booleanValue();
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 73;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
