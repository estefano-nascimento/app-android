package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.di.modules;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.data.mapper.ToInvestmentAccountHomeMapper;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.mapper.FutureWithdrawalMapper;
import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investmentaccount.service.model.FutureWithdrawal;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.mobile.commons.session.portfolio.provider.domain.model.UserPortfolio;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00062\u0006\u0010\u0005\u001a\u00020\u000bH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/di/modules/InvestmentAccountHomeMapperModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/mapper/ToInvestmentAccountHomeMapper;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/mobile/commons/session/portfolio/provider/domain/model/UserPortfolio;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/model/InvestmentAccountPortfolio;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/data/mapper/ToInvestmentAccountHomeMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/mapper/FutureWithdrawalMapper;", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "ColorUtils", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/mapper/FutureWithdrawalMapper;)Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class InvestmentAccountHomeMapperModule {
    @Binds
    public abstract IMapper<FutureWithdrawal, FutureWithdrawalVO> ColorUtils(FutureWithdrawalMapper p0);

    @Binds
    public abstract IMapper<UserPortfolio, InvestmentAccountPortfolio> IsEnabledMessage(ToInvestmentAccountHomeMapper p0);
}
