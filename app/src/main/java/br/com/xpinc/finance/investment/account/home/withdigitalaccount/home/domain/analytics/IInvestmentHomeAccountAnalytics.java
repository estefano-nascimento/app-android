package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.analytics;

import br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.model.InvestmentAccountHomeAction;
import br.com.xpinc.financecomponenents.patterns.OnBankCardAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000bH&¢\u0006\u0004\b\u0007\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0007\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0012H&¢\u0006\u0004\b\u0011\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/analytics/IInvestmentHomeAccountAnalytics;", "", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;", "p0", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnShortCut;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnDisclaimer;)V", "Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;", "(Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/model/InvestmentAccountHomeAction$OnSettingsClicked;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/patterns/OnBankCardAction;)V", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionItemAction;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IInvestmentHomeAccountAnalytics {
    void ColorUtils();

    void ColorUtils(OnBankCardAction p0);

    void ColorUtilsCompanion();

    void FlutterError();

    void FlutterError(InvestmentAccountHomeAction.OnDisclaimer p0);

    void FlutterError(InvestmentAccountHomeAction.OnSettingsClicked p0);

    void FlutterError(InvestmentAccountHomeAction.OnShortCut p0);

    void IsEnabledMessage();

    void IsEnabledMessage(TransactionItemAction p0);

    void IsEnabledMessageCompanion();
}
