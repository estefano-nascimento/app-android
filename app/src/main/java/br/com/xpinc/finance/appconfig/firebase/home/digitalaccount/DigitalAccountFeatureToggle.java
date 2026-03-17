package br.com.xpinc.finance.appconfig.firebase.home.digitalaccount;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/IDigitalAccountFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "ColorUtils", "()Z", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountFeatureToggle implements IDigitalAccountFeatureToggle {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    @Inject
    public DigitalAccountFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessageCompanion = remoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/home/digitalaccount/DigitalAccountFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle
    public final boolean ColorUtils() {
        Object objFromJson;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("digital_account_is_enforce_mfa_banner_enabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("digital_account_is_enforce_mfa_banner_enabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("digital_account_is_enforce_mfa_banner_enabled");
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("digital_account_is_enforce_mfa_banner_enabled");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            } else {
                int i4 = ColorUtils + 103;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("digital_account_is_enforce_mfa_banner_enabled");
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle
    public final boolean IsEnabledMessage() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("isShowDepositButtonHomeDigitalAccount"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("isShowDepositButtonHomeDigitalAccount");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("isShowDepositButtonHomeDigitalAccount");
                int i2 = ColorUtilsCompanion + 3;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
            } else if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("isShowDepositButtonHomeDigitalAccount");
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                } catch (Exception unused) {
                    objFromJson = null;
                }
            } else {
                int i4 = ColorUtils + 41;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("isShowDepositButtonHomeDigitalAccount");
            }
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool == null) {
            return false;
        }
        int i6 = ColorUtils + 45;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return bool.booleanValue();
        }
        boolean zBooleanValue = bool.booleanValue();
        int i7 = 89 / 0;
        return zBooleanValue;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.home.digitalaccount.IDigitalAccountFeatureToggle
    public final boolean ColorUtilsCompanion() {
        Object objFromJson;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 107;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("digital_account_is_antifraud_negative_screen_enabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("digital_account_is_antifraud_negative_screen_enabled");
                i = ColorUtils + 59;
                ColorUtilsCompanion = i % 128;
            } else {
                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                    remoteConfig.IsEnabledMessageCompanion().getDouble("digital_account_is_antifraud_negative_screen_enabled");
                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                    remoteConfig.IsEnabledMessageCompanion().getString("digital_account_is_antifraud_negative_screen_enabled");
                    i = ColorUtils + 27;
                    ColorUtilsCompanion = i % 128;
                } else {
                    try {
                        String string = remoteConfig.IsEnabledMessageCompanion().getString("digital_account_is_antifraud_negative_screen_enabled");
                        Intrinsics.checkNotNullExpressionValue(string, "");
                        objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
                    } catch (Exception unused) {
                        objFromJson = null;
                    }
                }
                objFromJson = null;
            }
            int i5 = i % 2;
            objFromJson = null;
        }
        Boolean bool = (Boolean) objFromJson;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    static {
        int i = IsEnabledMessageCompanion + 19;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
