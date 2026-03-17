package br.com.xpinc.financeui.bankcontacts.contacts.data.mapper;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.ContactBankAccount;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.PixKeyContact;
import br.com.xpinc.financecomponenents.patterns.IListMapper;
import br.com.xpinc.financeui.bankcontacts.model.BeneficiaryAccountType;
import br.com.xpinc.financeui.bankcontacts.service.model.BankAccountResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.BankContactResponse;
import br.com.xpinc.financeui.bankcontacts.service.model.PixKeyContactResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/data/mapper/BankContactsMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "Lbr/com/xpinc/financeui/bankcontacts/service/model/PixKeyContactResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/PixKeyContact;", "p0", "Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/patterns/IListMapper;Lbr/com/xpinc/financecomponenents/patterns/IListMapper;)V", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)Ljava/util/List;", "", "ColorUtils", "(Ljava/util/List;)Z", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IListMapper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactsMapper implements IListMapper<BankContactResponse, BankContact> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IListMapper<PixKeyContactResponse, PixKeyContact> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IListMapper<BankAccountResponse, ContactBankAccount> IsEnabledMessageCompanion;

    @Inject
    public BankContactsMapper(IListMapper<PixKeyContactResponse, PixKeyContact> iListMapper, IListMapper<BankAccountResponse, ContactBankAccount> iListMapper2) {
        Intrinsics.checkNotNullParameter(iListMapper, "");
        Intrinsics.checkNotNullParameter(iListMapper2, "");
        this.FlutterError = iListMapper;
        this.IsEnabledMessageCompanion = iListMapper2;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ Object IsEnabledMessageCompanion(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        List<BankContactResponse> list = (List) obj;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(list);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List<BankContact> listIsEnabledMessageCompanion = IsEnabledMessageCompanion(list);
        int i3 = IsEnabledMessageCompanion + 37;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 19 / 0;
        }
        return listIsEnabledMessageCompanion;
    }

    private static boolean ColorUtils(List<BankAccountResponse> p0) {
        int i = 2 % 2;
        List<BankAccountResponse> list = p0;
        if (list instanceof Collection) {
            int i2 = IsEnabledMessageCompanion + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            if (list.isEmpty()) {
                int i4 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
        }
        for (BankAccountResponse bankAccountResponse : list) {
            int i6 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            BeneficiaryAccountType.Companion companion = BeneficiaryAccountType.INSTANCE;
            if (BeneficiaryAccountType.Companion.IsEnabledMessageCompanion(bankAccountResponse.getAccountType()) == BeneficiaryAccountType.Unknown) {
                int i8 = IsEnabledMessageCompanion + 107;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                return true;
            }
        }
        return false;
    }

    private List<BankContact> IsEnabledMessageCompanion(List<BankContactResponse> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List<BankContactResponse> list = p0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (BankContactResponse bankContactResponse : list) {
            String contactId = bankContactResponse.getContactId();
            String name = bankContactResponse.getName();
            boolean zIsFavorite = bankContactResponse.isFavorite();
            String document = bankContactResponse.getDocument();
            Iterable iterable = (Iterable) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(bankContactResponse.getAccounts());
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : iterable) {
                int i2 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                BeneficiaryAccountType.Companion companion = BeneficiaryAccountType.INSTANCE;
                if (BeneficiaryAccountType.Companion.IsEnabledMessageCompanion(((ContactBankAccount) obj).getAccountType()) != BeneficiaryAccountType.Unknown) {
                    int i4 = IsEnabledMessageCompanion + 97;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                    arrayList2.add(obj);
                }
            }
            arrayList.add(new BankContact(contactId, name, zIsFavorite, document, arrayList2, (List) this.FlutterError.IsEnabledMessageCompanion(bankContactResponse.getPixKeys()), ColorUtils(bankContactResponse.getAccounts())));
            int i6 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 / 4;
            }
        }
        return arrayList;
    }
}
