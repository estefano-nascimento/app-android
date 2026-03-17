package br.com.xpinc.finance.financecomponents.allowlist.payment;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFlutterFeatureFlag;", "Lbr/com/xpinc/finance/financecomponents/allowlist/payment/IVehicularDebitsFlutterFeatureFlag;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VehicularDebitsFlutterFeatureFlag implements IVehicularDebitsFlutterFeatureFlag {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ICache IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig ColorUtils;

    @Inject
    public VehicularDebitsFlutterFeatureFlag(ICache iCache, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(iCache, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.IsEnabledMessage = iCache;
        this.ColorUtils = remoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/allowlist/payment/VehicularDebitsFlutterFeatureFlag$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 5;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
