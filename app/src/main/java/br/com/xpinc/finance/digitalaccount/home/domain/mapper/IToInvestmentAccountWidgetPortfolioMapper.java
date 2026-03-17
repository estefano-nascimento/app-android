package br.com.xpinc.finance.digitalaccount.home.domain.mapper;

import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/mapper/IToInvestmentAccountWidgetPortfolioMapper;", "", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "p0", "Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;)Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IToInvestmentAccountWidgetPortfolioMapper {
    InvestmentAccountWidgetPortfolio ColorUtils(UserPortfolio p0);

    InvestmentAccountWidgetPortfolio IsEnabledMessage();
}
