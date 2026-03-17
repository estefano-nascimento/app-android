package br.com.xpinc.treasury.main.data;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/treasury/main/data/TreasuryRemoteConfigImpl;", "Lbr/com/xpinc/treasury/main/data/TreasuryRemoteConfig;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TreasuryRemoteConfigImpl implements TreasuryRemoteConfig {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessage;

    @Inject
    public TreasuryRemoteConfigImpl(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = remoteConfig;
    }

    private static final Boolean ColorUtils(TreasuryRemoteConfigImpl treasuryRemoteConfigImpl) {
        Object objFromJson;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(treasuryRemoteConfigImpl, "");
        RemoteConfig remoteConfig = treasuryRemoteConfigImpl.IsEnabledMessage;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_showcase_flutter_enabled"));
            int i4 = FlutterError + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                int i6 = ColorUtilsCompanion + 13;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                remoteConfig.IsEnabledMessageCompanion().getLong("is_showcase_flutter_enabled");
            } else if (!(!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE)))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("is_showcase_flutter_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                remoteConfig.IsEnabledMessageCompanion().getString("is_showcase_flutter_enabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("is_showcase_flutter_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            }
            objFromJson = null;
        }
        return (Boolean) objFromJson;
    }

    public static /* synthetic */ Boolean FlutterError(TreasuryRemoteConfigImpl treasuryRemoteConfigImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolColorUtils = ColorUtils(treasuryRemoteConfigImpl);
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 52 / 0;
        }
        return boolColorUtils;
    }
}
