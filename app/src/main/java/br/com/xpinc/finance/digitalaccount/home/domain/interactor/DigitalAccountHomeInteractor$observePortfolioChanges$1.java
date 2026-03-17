package br.com.xpinc.finance.digitalaccount.home.domain.interactor;

import br.com.xpinc.finance.digitalaccount.home.data.model.InvestmentAccountWidgetPortfolio;
import br.com.xpinc.finance.digitalaccount.home.domain.mapper.IToInvestmentAccountWidgetPortfolioMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountHomeInteractor$observePortfolioChanges$1 extends FunctionReferenceImpl implements Function1<UserPortfolio, InvestmentAccountWidgetPortfolio> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final InvestmentAccountWidgetPortfolio ColorUtils(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(userPortfolio, "");
            ((IToInvestmentAccountWidgetPortfolioMapper) this.receiver).ColorUtils(userPortfolio);
            throw null;
        }
        Intrinsics.checkNotNullParameter(userPortfolio, "");
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioColorUtils = ((IToInvestmentAccountWidgetPortfolioMapper) this.receiver).ColorUtils(userPortfolio);
        int i3 = FlutterError + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return investmentAccountWidgetPortfolioColorUtils;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ InvestmentAccountWidgetPortfolio invoke(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountWidgetPortfolio investmentAccountWidgetPortfolioColorUtils = ColorUtils(userPortfolio);
        int i4 = FlutterError + 89;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountWidgetPortfolioColorUtils;
    }

    DigitalAccountHomeInteractor$observePortfolioChanges$1(Object obj) {
        super(1, obj, IToInvestmentAccountWidgetPortfolioMapper.class, "ColorUtils", "ColorUtils(Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;)Lbr/com/xpinc/finance/digitalaccount/home/data/model/InvestmentAccountWidgetPortfolio;", 0);
    }
}
