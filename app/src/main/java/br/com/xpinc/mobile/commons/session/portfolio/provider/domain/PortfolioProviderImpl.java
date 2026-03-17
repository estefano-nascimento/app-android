package br.com.xpinc.mobile.commons.session.portfolio.provider.domain;

import br.com.xpinc.mobile.commons.session.portfolio.fallback.UserPortfolioFallback;
import br.com.xpinc.mobile.commons.session.portfolio.provider.data.repository.PortfolioRepository;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0011"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProviderImpl;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/PortfolioProvider;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "p0", "Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;)V", "Lio/reactivex/Flowable;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "ColorUtils", "()Lio/reactivex/Flowable;", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/repository/PortfolioRepository;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/portfolio/fallback/UserPortfolioFallback;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PortfolioProviderImpl implements PortfolioProvider {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UserPortfolioFallback IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PortfolioRepository IsEnabledMessage;

    @Inject
    public PortfolioProviderImpl(PortfolioRepository portfolioRepository, UserPortfolioFallback userPortfolioFallback) {
        Intrinsics.checkNotNullParameter(portfolioRepository, "");
        Intrinsics.checkNotNullParameter(userPortfolioFallback, "");
        this.IsEnabledMessage = portfolioRepository;
        this.IsEnabledMessageCompanion = userPortfolioFallback;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider
    public final Flowable<UserPortfolio> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.IsEnabledMessageCompanion();
        }
        this.IsEnabledMessage.IsEnabledMessageCompanion();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.session.portfolio.provider.domain.PortfolioProvider
    public final Completable IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.IsEnabledMessageCompanion.ColorUtils();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Completable completableColorUtils = this.IsEnabledMessageCompanion.ColorUtils();
        int i3 = FlutterError + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 17 / 0;
        }
        return completableColorUtils;
    }
}
