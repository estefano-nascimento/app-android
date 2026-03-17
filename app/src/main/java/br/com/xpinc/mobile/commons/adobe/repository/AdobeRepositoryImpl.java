package br.com.xpinc.mobile.commons.adobe.repository;

import br.com.xpinc.mobile.commons.extensions.MoshiUtilsKt;
import br.com.xpinc.mobile.commons.flavor.Flavor;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepositoryImpl;", "Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "", "IsEnabledMessage", "()Z", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdobeRepositoryImpl implements AdobeRepository {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<Flavor> FlutterError = SetsKt.setOf((Object[]) new Flavor[]{Flavor.WakelockPlusApiCompanioncodec2, Flavor.ToggleMessage, Flavor.ColorUtilsCompanion, Flavor.WakelockPlusApi});
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final RemoteConfig ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SelectedFlavor FlutterError;

    @Inject
    public AdobeRepositoryImpl(RemoteConfig remoteConfig, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.ColorUtilsCompanion = remoteConfig;
        this.FlutterError = selectedFlavor;
    }

    @Override // br.com.xpinc.mobile.commons.adobe.repository.AdobeRepository
    public final boolean IsEnabledMessage() {
        Boolean boolValueOf;
        int i = 2 % 2;
        if (FlutterError.contains(this.FlutterError.IsEnabledMessage())) {
            return true;
        }
        int i2 = ToggleMessage + 99;
        WakelockPlusApiCompanion = i2 % 128;
        Object objFromJson = null;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(Boolean.class), Reflection.getOrCreateKotlinClass(Boolean.TYPE));
            throw null;
        }
        RemoteConfig remoteConfig = this.ColorUtilsCompanion;
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Boolean.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
            int i3 = ToggleMessage + 103;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                boolValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_adobe_enabled"));
                int i4 = 1 / 0;
            } else {
                boolValueOf = Boolean.valueOf(remoteConfig.IsEnabledMessageCompanion().getBoolean("is_adobe_enabled"));
            }
            objFromJson = boolValueOf;
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            remoteConfig.IsEnabledMessageCompanion().getLong("is_adobe_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            int i5 = WakelockPlusApiCompanion + 17;
            ToggleMessage = i5 % 128;
            if (i5 % 2 != 0) {
                remoteConfig.IsEnabledMessageCompanion().getDouble("is_adobe_enabled");
                throw null;
            }
            remoteConfig.IsEnabledMessageCompanion().getDouble("is_adobe_enabled");
        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(String.class))) {
            int i6 = WakelockPlusApiCompanion + 59;
            ToggleMessage = i6 % 128;
            if (i6 % 2 != 0) {
                remoteConfig.IsEnabledMessageCompanion().getString("is_adobe_enabled");
                int i7 = 32 / 0;
            } else {
                remoteConfig.IsEnabledMessageCompanion().getString("is_adobe_enabled");
            }
        } else {
            try {
                String string = remoteConfig.IsEnabledMessageCompanion().getString("is_adobe_enabled");
                Intrinsics.checkNotNullExpressionValue(string, "");
                objFromJson = MoshiUtilsKt.FlutterError().adapter(Boolean.class).lenient().fromJson(string);
            } catch (Exception unused) {
            }
        }
        Boolean bool = (Boolean) objFromJson;
        return (bool == null || (bool.booleanValue() ^ true)) ? false : true;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/adobe/repository/AdobeRepositoryImpl$Companion;", "", "<init>", "()V", "", "Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "FlutterError", "Ljava/util/Set;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 123;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
