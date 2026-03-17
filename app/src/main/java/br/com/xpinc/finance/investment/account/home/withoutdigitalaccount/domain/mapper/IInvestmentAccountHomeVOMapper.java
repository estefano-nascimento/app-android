package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.mapper;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.DigitalAccountAdvertisementType;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountHomeBanner;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentHomeVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/mapper/IInvestmentAccountHomeVOMapper;", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "p0", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "p1", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;", "p2", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;", "p3", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountHomeBanner;Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/DigitalAccountAdvertisementType;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentHomeVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentAccountHomeVOMapper {
    InvestmentHomeVO IsEnabledMessageCompanion(InvestmentAccountData p0, InvestmentAccountPortfolio p1, InvestmentAccountHomeBanner p2, DigitalAccountAdvertisementType p3);
}
