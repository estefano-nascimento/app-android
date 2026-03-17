package br.com.xpinc.commons.privacysecurity.data;

import br.com.xpinc.commons.privacysecurity.data.service.PrivacySecurityService;
import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepositoryImpl;", "Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepository;", "Lbr/com/xpinc/commons/privacysecurity/data/service/PrivacySecurityService;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "<init>", "(Lbr/com/xpinc/commons/privacysecurity/data/service/PrivacySecurityService;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtils", "Lbr/com/xpinc/commons/privacysecurity/data/service/PrivacySecurityService;", "FlutterError", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PrivacySecurityRepositoryImpl implements PrivacySecurityRepository {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PrivacySecurityService FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    @Inject
    public PrivacySecurityRepositoryImpl(PrivacySecurityService privacySecurityService, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(privacySecurityService, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.FlutterError = privacySecurityService;
        this.ColorUtilsCompanion = remoteConfig;
    }

    @Override // br.com.xpinc.commons.privacysecurity.data.PrivacySecurityRepository
    public final boolean IsEnabledMessageCompanion() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        Object obj = null;
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i2 = Messages_gKt + 117;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("private_ft_privacy_settings"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("private_ft_privacy_settings");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("private_ft_privacy_settings");
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("private_ft_privacy_settings");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            } else {
                remoteConfig.IsEnabledMessageCompanion().getString("private_ft_privacy_settings");
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool == null) {
            return false;
        }
        int i4 = IsEnabledMessageCompanion + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            bool.booleanValue();
            obj.hashCode();
            throw null;
        }
        boolean zBooleanValue = bool.booleanValue();
        int i5 = IsEnabledMessageCompanion + 31;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return zBooleanValue;
        }
        int i6 = 3 / 2;
        return zBooleanValue;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/privacysecurity/data/PrivacySecurityRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 61;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
