package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.domain.mapper;

import br.com.xpinc.finance.investmentaccount.service.model.FutureWithdrawal;
import br.com.xpinc.finance.investmentaccount.service.model.WithdrawalTransactions;
import br.com.xpinc.finance.investmentaccount.service.model.Withdrawals;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.FutureWithdrawalVO;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.Withdrawal;
import br.com.xpinc.finance.transference.scheduled_list.domain.model.WithdrawalDateHeader;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/domain/mapper/FutureWithdrawalMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;)Lbr/com/xpinc/finance/transference/scheduled_list/domain/model/FutureWithdrawalVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FutureWithdrawalMapper implements IMapper<FutureWithdrawal, FutureWithdrawalVO> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public FutureWithdrawalMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* bridge */ /* synthetic */ FutureWithdrawalVO IsEnabledMessageCompanion(FutureWithdrawal futureWithdrawal) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FutureWithdrawalVO futureWithdrawalVOIsEnabledMessageCompanion2 = IsEnabledMessageCompanion2(futureWithdrawal);
        int i4 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return futureWithdrawalVOIsEnabledMessageCompanion2;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: avoid collision after fix types in other method */
    private static FutureWithdrawalVO IsEnabledMessageCompanion2(FutureWithdrawal p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        List<WithdrawalTransactions> transactions = p0.getTransactions();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(transactions, 10));
        for (WithdrawalTransactions withdrawalTransactions : transactions) {
            arrayList.add(new WithdrawalDateHeader(withdrawalTransactions.getDate()));
            List<Withdrawals> schedules = withdrawalTransactions.getSchedules();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(schedules, 10));
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            for (Withdrawals withdrawals : schedules) {
                long withdrawalCode = withdrawals.getWithdrawalCode();
                String amount = withdrawals.getAmount();
                String name = withdrawals.getBank().getName();
                String branch = withdrawals.getBank().getBranch();
                String account = withdrawals.getBank().getAccount();
                StringBuilder sb = new StringBuilder();
                sb.append(branch);
                sb.append(" / ");
                sb.append(account);
                arrayList3.add(new Withdrawal(withdrawalCode, amount, name, sb.toString(), withdrawals.getRequestDate()));
            }
            arrayList2.add(Boolean.valueOf(arrayList.addAll(arrayList3)));
            int i4 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return new FutureWithdrawalVO(p0.getTotal(), arrayList);
    }
}
