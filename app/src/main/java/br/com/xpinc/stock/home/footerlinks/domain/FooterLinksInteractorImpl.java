package br.com.xpinc.stock.home.footerlinks.domain;

import br.com.xpinc.stock.home.footerlinks.data.FooterLinksRepository;
import br.com.xpinc.stock.home.footerlinks.data.model.FooterLinks;
import io.reactivex.Single;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractorImpl;", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;)V", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/home/footerlinks/data/model/FooterLinks;", "FlutterError", "()Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FooterLinksInteractorImpl implements FooterLinksInteractor {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FooterLinksRepository IsEnabledMessage;

    @Inject
    public FooterLinksInteractorImpl(FooterLinksRepository footerLinksRepository) {
        Intrinsics.checkNotNullParameter(footerLinksRepository, "");
        this.IsEnabledMessage = footerLinksRepository;
    }

    @Override // br.com.xpinc.stock.home.footerlinks.domain.FooterLinksInteractor
    public final Single<FooterLinks> FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Single<FooterLinks> singleIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 81;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return singleIsEnabledMessage;
        }
        throw null;
    }
}
