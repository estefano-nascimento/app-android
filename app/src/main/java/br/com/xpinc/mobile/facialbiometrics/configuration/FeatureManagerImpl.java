package br.com.xpinc.mobile.facialbiometrics.configuration;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\tR\u0014\u0010\u000b\u001a\u00020\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManagerImpl;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManager;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "", "()Z", "FlutterError", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeatureManagerImpl implements FeatureManager {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RemoteConfig ColorUtils;

    public FeatureManagerImpl(RemoteConfig remoteConfig) {
        this.ColorUtils = remoteConfig;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FeatureManager
    public final boolean ColorUtils() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig != null) {
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("facial_biometrics_is_enabled_facetec_scan_result_blob_retry"));
                int i4 = ColorUtilsCompanion + 119;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getLong("facial_biometrics_is_enabled_facetec_scan_result_blob_retry");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    int i6 = ColorUtilsCompanion + 87;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                    remoteConfig.IsEnabledMessageCompanion().getDouble("facial_biometrics_is_enabled_facetec_scan_result_blob_retry");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("facial_biometrics_is_enabled_facetec_scan_result_blob_retry");
                } else {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("facial_biometrics_is_enabled_facetec_scan_result_blob_retry");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused) {
                        objFromJson = null;
                    }
                }
                objFromJson = null;
            }
            Boolean bool = (Boolean) objFromJson;
            if (bool != null) {
                return bool.booleanValue();
            }
        }
        return false;
    }

    @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FeatureManager
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        RemoteConfig remoteConfig = this.ColorUtils;
        if (remoteConfig == null) {
            return false;
        }
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("facial_biometrics_is_enabled_audit_trail_full_resolution"));
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            int i3 = ColorUtilsCompanion + 43;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                remoteConfig.IsEnabledMessageCompanion().getLong("facial_biometrics_is_enabled_audit_trail_full_resolution");
                int i4 = 60 / 0;
            } else {
                remoteConfig.IsEnabledMessageCompanion().getLong("facial_biometrics_is_enabled_audit_trail_full_resolution");
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i5 = FlutterError + 119;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            remoteConfig.IsEnabledMessageCompanion().getDouble("facial_biometrics_is_enabled_audit_trail_full_resolution");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            remoteConfig.IsEnabledMessageCompanion().getString("facial_biometrics_is_enabled_audit_trail_full_resolution");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("facial_biometrics_is_enabled_audit_trail_full_resolution");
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/configuration/FeatureManagerImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 63;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
