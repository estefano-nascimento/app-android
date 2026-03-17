package br.com.xpinc.mobile.commons.network.data;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\r8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfigImpl;", "Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfig;", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p1", "<init>", "(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)V", "ColorUtils", "Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "", "()J", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NetworkRemoteConfigImpl implements NetworkRemoteConfig {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FirebaseRemoteConfig IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtils;

    @Inject
    public NetworkRemoteConfigImpl(FirebaseRemoteConfig firebaseRemoteConfig, SelectedEnvironment selectedEnvironment) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        this.IsEnabledMessageCompanion = firebaseRemoteConfig;
        this.ColorUtils = selectedEnvironment;
    }

    @Override // br.com.xpinc.mobile.commons.network.data.NetworkRemoteConfig
    public final long FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion.getLong("api_request_timeout");
        }
        int i3 = 9 / 0;
        return this.IsEnabledMessageCompanion.getLong("api_request_timeout");
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/data/NetworkRemoteConfigImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
