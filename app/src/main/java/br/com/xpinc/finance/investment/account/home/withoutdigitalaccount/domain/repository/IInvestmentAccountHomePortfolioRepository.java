package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.repository;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountPortfolio;
import io.reactivex.Completable;
import io.reactivex.Observable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/repository/IInvestmentAccountHomePortfolioRepository;", "", "Lio/reactivex/Completable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountPortfolio;", "IsEnabledMessage", "()Lio/reactivex/Observable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentAccountHomePortfolioRepository {
    Observable<InvestmentAccountPortfolio> IsEnabledMessage();

    Completable IsEnabledMessageCompanion();
}
