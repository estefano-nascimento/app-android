package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", "", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "availableContacts", "errorContacts", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/UserBankContacts;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getAvailableContacts", "getErrorContacts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserBankContacts {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final List<BankContact> availableContacts;
    private final List<BankContact> errorContacts;

    public UserBankContacts(List<BankContact> list, List<BankContact> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.availableContacts = list;
        this.errorContacts = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<BankContact> list = this.availableContacts;
        List<BankContact> list2 = this.errorContacts;
        StringBuilder sb = new StringBuilder("UserBankContacts(availableContacts=");
        sb.append(list);
        sb.append(", errorContacts=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.availableContacts.hashCode() * 31) + this.errorContacts.hashCode();
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final List<BankContact> getErrorContacts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<BankContact> list = this.errorContacts;
        int i4 = i2 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final List<BankContact> getAvailableContacts() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<BankContact> list = this.availableContacts;
        int i5 = i3 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(!(other instanceof UserBankContacts))) {
            UserBankContacts userBankContacts = (UserBankContacts) other;
            return Intrinsics.areEqual(this.availableContacts, userBankContacts.availableContacts) && Intrinsics.areEqual(this.errorContacts, userBankContacts.errorContacts);
        }
        int i4 = i3 + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final UserBankContacts copy(List<BankContact> availableContacts, List<BankContact> errorContacts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(availableContacts, "");
        Intrinsics.checkNotNullParameter(errorContacts, "");
        UserBankContacts userBankContacts = new UserBankContacts(availableContacts, errorContacts);
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userBankContacts;
    }

    public final List<BankContact> component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<BankContact> list = this.errorContacts;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<BankContact> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<BankContact> list = this.availableContacts;
        int i5 = i2 + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UserBankContacts copy$default(UserBankContacts userBankContacts, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = userBankContacts.availableContacts;
        }
        if ((i & 2) != 0) {
            list2 = userBankContacts.errorContacts;
            int i3 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        UserBankContacts userBankContactsCopy = userBankContacts.copy(list, list2);
        int i5 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return userBankContactsCopy;
    }
}
