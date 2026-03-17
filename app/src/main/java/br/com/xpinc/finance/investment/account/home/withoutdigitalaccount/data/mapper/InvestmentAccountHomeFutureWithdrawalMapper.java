package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureWithdrawal;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountWithdrawalTransactions;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountWithdrawals;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalDateHeader;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountHomeFutureWithdrawalMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "<init>", "()V", "p0", "FlutterError", "(Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureWithdrawal;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeFutureWithdrawalMapper implements IMapper<InvestmentAccountFutureWithdrawal, FutureWithdrawalVO> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Inject
    public InvestmentAccountHomeFutureWithdrawalMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ FutureWithdrawalVO IsEnabledMessageCompanion(InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessage = i2 % 128;
        InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal2 = investmentAccountFutureWithdrawal;
        if (i2 % 2 == 0) {
            return FlutterError(investmentAccountFutureWithdrawal2);
        }
        FlutterError(investmentAccountFutureWithdrawal2);
        throw null;
    }

    private static FutureWithdrawalVO FlutterError(InvestmentAccountFutureWithdrawal p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        List<InvestmentAccountWithdrawalTransactions> transactions = p0.getTransactions();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(transactions, 10));
        for (InvestmentAccountWithdrawalTransactions investmentAccountWithdrawalTransactions : transactions) {
            arrayList.add(new WithdrawalDateHeader(investmentAccountWithdrawalTransactions.getDate()));
            List<InvestmentAccountWithdrawals> schedules = investmentAccountWithdrawalTransactions.getSchedules();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(schedules, 10));
            Iterator<T> it = schedules.iterator();
            int i2 = FlutterError + 119;
            while (true) {
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                if (it.hasNext()) {
                    InvestmentAccountWithdrawals investmentAccountWithdrawals = (InvestmentAccountWithdrawals) it.next();
                    long withdrawalCode = investmentAccountWithdrawals.getWithdrawalCode();
                    String amount = investmentAccountWithdrawals.getAmount();
                    String name = investmentAccountWithdrawals.getBank().getName();
                    String branch = investmentAccountWithdrawals.getBank().getBranch();
                    String account = investmentAccountWithdrawals.getBank().getAccount();
                    StringBuilder sb = new StringBuilder();
                    sb.append(branch);
                    sb.append(" / ");
                    sb.append(account);
                    arrayList3.add(new Withdrawal(withdrawalCode, amount, name, sb.toString(), investmentAccountWithdrawals.getRequestDate()));
                    i2 = FlutterError + 83;
                }
            }
            arrayList2.add(Boolean.valueOf(arrayList.addAll(arrayList3)));
            int i4 = IsEnabledMessage + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return new FutureWithdrawalVO(p0.getTotal(), arrayList);
    }
}
