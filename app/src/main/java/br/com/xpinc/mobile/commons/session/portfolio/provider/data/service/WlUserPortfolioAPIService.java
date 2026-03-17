package br.com.xpinc.mobile.commons.session.portfolio.provider.data.service;

import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.WLMyPortfolioSummary;
import io.reactivex.Single;
import kotlin.Metadata;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/session/portfolio/provider/data/service/WlUserPortfolioAPIService;", "", "", "p0", "Lio/reactivex/Single;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/WLMyPortfolioSummary;", "ColorUtilsCompanion", "(Z)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface WlUserPortfolioAPIService {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @GET(ColorUtilsCompanion = "wl/portfolio/mobile/v1/summary")
    Single<WLMyPortfolioSummary> ColorUtilsCompanion(@Query(ColorUtils = "getRiskData") boolean p0);
}
