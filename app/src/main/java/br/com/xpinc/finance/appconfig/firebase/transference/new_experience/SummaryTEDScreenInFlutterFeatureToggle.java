package br.com.xpinc.finance.appconfig.firebase.transference.new_experience;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/ISummaryTEDScreenInFlutterFeatureToggle;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "", "IsEnabledMessage", "()Z", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SummaryTEDScreenInFlutterFeatureToggle implements ISummaryTEDScreenInFlutterFeatureToggle {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    @Inject
    public SummaryTEDScreenInFlutterFeatureToggle(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtilsCompanion = remoteConfig;
    }

    @Override // br.com.xpinc.finance.appconfig.firebase.transference.new_experience.ISummaryTEDScreenInFlutterFeatureToggle
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 != 0) {
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            throw null;
        }
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            objFromJson = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_summary_ted_screen_in_flutter_enabled"));
            int i3 = FlutterError + 29;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 5;
            }
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            int i5 = ColorUtilsCompanion + 11;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                remoteConfig.IsEnabledMessageCompanion().getLong("is_summary_ted_screen_in_flutter_enabled");
                throw null;
            }
            remoteConfig.IsEnabledMessageCompanion().getLong("is_summary_ted_screen_in_flutter_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getDouble("is_summary_ted_screen_in_flutter_enabled");
            int i6 = FlutterError + 35;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i8 = ColorUtilsCompanion + 3;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            remoteConfig.IsEnabledMessageCompanion().getString("is_summary_ted_screen_in_flutter_enabled");
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("is_summary_ted_screen_in_flutter_enabled");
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

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firebase/transference/new_experience/SummaryTEDScreenInFlutterFeatureToggle$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 99;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
