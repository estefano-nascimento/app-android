package br.com.xpinc.widgets.shared.repositories.inbox;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u000f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/inbox/InboxEnabledRepositoryImpl;", "Lbr/com/xpinc/widgets/shared/repositories/inbox/InboxEnabledRepository;", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "ColorUtils", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "IsEnabledMessageCompanion", "FlutterError", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InboxEnabledRepositoryImpl implements InboxEnabledRepository {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SelectedFlavor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    @Inject
    public InboxEnabledRepositoryImpl(RemoteConfig remoteConfig, SelectedFlavor selectedFlavor, XpIncBrandsRepository xpIncBrandsRepository, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = remoteConfig;
        this.IsEnabledMessageCompanion = selectedFlavor;
        this.ColorUtils = xpIncBrandsRepository;
        this.ColorUtilsCompanion = customerCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/inbox/InboxEnabledRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 85;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }
}
