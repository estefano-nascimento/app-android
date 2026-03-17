package br.com.xpinc.widgets.shared.repositories.preferencecenter;

import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/PreferenceCenterExhibitionTypeRepositoryImpl;", "Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/PreferenceCenterExhibitionTypeRepository;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p0", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p1", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p2", "<init>", "(Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "FlutterError", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "ColorUtils", "ColorUtilsCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PreferenceCenterExhibitionTypeRepositoryImpl implements PreferenceCenterExhibitionTypeRepository {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XpIncBrandsRepository FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedFlavor ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfig IsEnabledMessage;

    @Inject
    public PreferenceCenterExhibitionTypeRepositoryImpl(SelectedFlavor selectedFlavor, XpIncBrandsRepository xpIncBrandsRepository, RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.ColorUtils = selectedFlavor;
        this.FlutterError = xpIncBrandsRepository;
        this.IsEnabledMessage = remoteConfig;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/widgets/shared/repositories/preferencecenter/PreferenceCenterExhibitionTypeRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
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
        int i = ColorUtils + 23;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
