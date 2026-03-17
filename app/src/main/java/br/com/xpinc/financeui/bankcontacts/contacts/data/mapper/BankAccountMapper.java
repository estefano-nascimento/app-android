package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.ContactBankAccount;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.service.model.BankAccountResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.TransactionOptionsResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankAccountMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "<init>", "()V", "", "p0", "IsEnabledMessage", "(Ljava/util/List;)Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankAccountMapper implements IListMapper<BankAccountResponse, ContactBankAccount> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    @Inject
    public BankAccountMapper() {
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ Object IsEnabledMessageCompanion(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<ContactBankAccount> listIsEnabledMessage = IsEnabledMessage((List) obj);
        int i4 = FlutterError + 99;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }

    private static List<ContactBankAccount> IsEnabledMessage(List<BankAccountResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<BankAccountResponse> list = p0;
        int i2 = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i3 = FlutterError + 119;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 3 % 4;
        }
        for (BankAccountResponse bankAccountResponse : list) {
            String accountId = bankAccountResponse.getAccountId();
            String nickName = bankAccountResponse.getNickName();
            long bankCode = bankAccountResponse.getBankCode();
            long bankIspbCode = bankAccountResponse.getBankIspbCode();
            String agency = bankAccountResponse.getAgency();
            String account = bankAccountResponse.getAccount();
            String accountType = bankAccountResponse.getAccountType();
            List<TransactionOptionsResponse> transactionOptions = bankAccountResponse.getTransactionOptions();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(transactionOptions, i2));
            Iterator<T> it = transactionOptions.iterator();
            while (!(!it.hasNext())) {
                TransactionOptionsResponse transactionOptionsResponse = (TransactionOptionsResponse) it.next();
                TransactionOptions.Companion companion = TransactionOptions.INSTANCE;
                arrayList2.add(TransactionOptions.Companion.ColorUtilsCompanion(transactionOptionsResponse.name()));
            }
            arrayList.add(new ContactBankAccount(accountId, nickName, bankCode, bankIspbCode, agency, account, accountType, arrayList2));
            i2 = 10;
        }
        ArrayList arrayList3 = arrayList;
        int i5 = ColorUtilsCompanion + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 77 / 0;
        }
        return arrayList3;
    }
}
