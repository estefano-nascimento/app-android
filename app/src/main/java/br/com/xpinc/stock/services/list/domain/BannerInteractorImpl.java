package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.services.list.data.BannerRepository;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/BannerInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/BannerInteractor;", "Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/list/data/BannerRepository;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/services/list/data/BannerRepository;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerInteractorImpl implements BannerInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BannerRepository ColorUtilsCompanion;

    @Inject
    public BannerInteractorImpl(BannerRepository bannerRepository) {
        Intrinsics.checkNotNullParameter(bannerRepository, "");
        this.ColorUtilsCompanion = bannerRepository;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/BannerInteractorImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = FlutterError + 53;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 7 / 0;
        }
    }
}
