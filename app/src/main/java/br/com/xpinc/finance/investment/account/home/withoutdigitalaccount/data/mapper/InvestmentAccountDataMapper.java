package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.data.mapper;

import br.com.xpinc.finance.digitalaccount.service.model.DebitCardStatusResponse;
import br.com.xpinc.finance.digitalaccount.service.model.DigitalAccountDataResponse;
import br.com.xpinc.finance.digitalaccount.service.model.FutureStatementEntry;
import br.com.xpinc.finance.digitalaccount.service.model.WithdrawalTransactions;
import br.com.xpinc.finance.digitalaccount.service.model.Withdrawals;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureStatement;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureStatementEntry;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountFutureWithdrawal;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountSummaryBankData;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountWithdrawalTransactions;
import br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model.InvestmentAccountWithdrawals;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/data/mapper/InvestmentAccountDataMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;", "<init>", "()V", "p0", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/digitalaccount/service/model/DigitalAccountDataResponse;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountData;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountDataMapper implements IMapper<DigitalAccountDataResponse, InvestmentAccountData> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public InvestmentAccountDataMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ InvestmentAccountData IsEnabledMessageCompanion(DigitalAccountDataResponse digitalAccountDataResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        IsEnabledMessageCompanion = i2 % 128;
        DigitalAccountDataResponse digitalAccountDataResponse2 = digitalAccountDataResponse;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(digitalAccountDataResponse2);
        }
        ColorUtilsCompanion(digitalAccountDataResponse2);
        throw null;
    }

    private static InvestmentAccountData ColorUtilsCompanion(DigitalAccountDataResponse p0) {
        boolean z;
        int i = 2;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String branch = p0.getBranch();
        String bankAccount = p0.getBankAccount();
        String bank = p0.getBank();
        boolean showDigitalAccountOffer = p0.getShowDigitalAccountOffer();
        String balance = p0.getBalance();
        String balance2 = p0.getFutureStatement().getBalance();
        List<FutureStatementEntry> entries = p0.getFutureStatement().getEntries();
        int i3 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(entries, 10));
        int i4 = ColorUtils + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        for (FutureStatementEntry futureStatementEntry : entries) {
            arrayList.add(new InvestmentAccountFutureStatementEntry(futureStatementEntry.getDate(), futureStatementEntry.getLabel(), futureStatementEntry.getValue()));
        }
        InvestmentAccountFutureStatement investmentAccountFutureStatement = new InvestmentAccountFutureStatement(balance2, arrayList);
        String total = p0.getFutureWithdrawal().getTotal();
        List<WithdrawalTransactions> transactions = p0.getFutureWithdrawal().getTransactions();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(transactions, 10));
        Iterator it = transactions.iterator();
        while (it.hasNext()) {
            WithdrawalTransactions withdrawalTransactions = (WithdrawalTransactions) it.next();
            String date = withdrawalTransactions.getDate();
            List<Withdrawals> schedules = withdrawalTransactions.getSchedules();
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(schedules, i3));
            int i6 = IsEnabledMessageCompanion + 27;
            ColorUtils = i6 % 128;
            int i7 = i6 % i;
            for (Withdrawals withdrawals : schedules) {
                arrayList3.add(new InvestmentAccountWithdrawals(withdrawals.getWithdrawalCode(), withdrawals.getAmount(), new InvestmentAccountSummaryBankData(withdrawals.getBank().getName(), withdrawals.getBank().getBranch(), withdrawals.getBank().getAccount()), withdrawals.getRequestDate()));
                it = it;
            }
            arrayList2.add(new InvestmentAccountWithdrawalTransactions(date, arrayList3));
            i = 2;
            i3 = 10;
        }
        InvestmentAccountFutureWithdrawal investmentAccountFutureWithdrawal = new InvestmentAccountFutureWithdrawal(total, arrayList2);
        if (p0.getDebitStatus() == DebitCardStatusResponse.Inactive) {
            int i8 = ColorUtils + 21;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            z = true;
        } else {
            int i10 = ColorUtils + 67;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            z = false;
        }
        return new InvestmentAccountData(branch, bankAccount, bank, showDigitalAccountOffer, balance, investmentAccountFutureStatement, investmentAccountFutureWithdrawal, z);
    }
}
