package br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/VehicularDebtsFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/IVehicularDebtsFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "FlutterError", "()Z", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VehicularDebtsFeatureToggle implements IVehicularDebtsFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessageCompanion;

    @Inject
    public VehicularDebtsFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessageCompanion = remoteConfig;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.payment.vehiculardebts.IVehicularDebtsFeatureToggle
    public final boolean FlutterError() {
        Object objFromJson;
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.IsEnabledMessageCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i2 = IsEnabledMessageCompanion + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("isVehicleDebtsEnabled"));
        } else {
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getLong("isVehicleDebtsEnabled");
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("isVehicleDebtsEnabled");
                int i4 = IsEnabledMessageCompanion + 111;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
                int i6 = ColorUtils + 49;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                remoteConfig.IsEnabledMessageCompanion().getString("isVehicleDebtsEnabled");
            } else {
                try {
                    String string = remoteConfig.IsEnabledMessageCompanion().getString("isVehicleDebtsEnabled");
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
            int i8 = IsEnabledMessageCompanion + 43;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return bool.booleanValue();
        }
        int i10 = IsEnabledMessageCompanion + 25;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/payment/vehiculardebts/VehicularDebtsFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 35;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 51 / 0;
        }
    }
}
