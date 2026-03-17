package br.com.xpinc.stock.home.footerlinks.data;

import br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepositoryImpl;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksService;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksService;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;", "IsEnabledMessage", "()Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksService;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterLinksRepositoryImpl implements FooterLinksRepository {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FooterLinksService FlutterError;

    @Inject
    public FooterLinksRepositoryImpl(FooterLinksService footerLinksService) {
        Intrinsics.checkNotNullParameter(footerLinksService, "");
        this.FlutterError = footerLinksService;
    }

    @Override // br.com.xpinc.stock.home.footerlinks.data.FooterLinksRepository
    public final Single<FooterLinks> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<FooterLinks> singleFlutterError = this.FlutterError.FlutterError();
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return singleFlutterError;
    }
}
