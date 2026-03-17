package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.repository;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InvestmentAccountHomePortfolioRepository$listenPortfolioChanges$1 extends FunctionReferenceImpl implements Function1<UserPortfolio, InvestmentAccountPortfolio> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public final InvestmentAccountPortfolio ColorUtils(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(userPortfolio, "");
        InvestmentAccountPortfolio investmentAccountPortfolio = (InvestmentAccountPortfolio) ((IMapper) this.receiver).IsEnabledMessageCompanion(userPortfolio);
        int i4 = FlutterError + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return investmentAccountPortfolio;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ InvestmentAccountPortfolio invoke(UserPortfolio userPortfolio) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        InvestmentAccountPortfolio investmentAccountPortfolioColorUtils = ColorUtils(userPortfolio);
        int i4 = ColorUtils + 47;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return investmentAccountPortfolioColorUtils;
        }
        throw null;
    }

    InvestmentAccountHomePortfolioRepository$listenPortfolioChanges$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
