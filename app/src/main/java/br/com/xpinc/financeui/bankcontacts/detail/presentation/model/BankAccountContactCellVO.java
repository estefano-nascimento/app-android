package br.com.xpinc.financeui.bankcontacts.detail.presentation.model;

import br.com.xpinc.finance.navigations.model.bankcontacts.model.TransactionOptions;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0017Jz\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010\u0019J\u0010\u0010,\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b,\u0010\u0017R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b1\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b2\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b3\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b4\u0010\u0017R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00105\u001a\u0004\b6\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\u000f\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00107\u001a\u0004\b9\u0010!R\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b:\u0010\u0017"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "", "id", "", "icon", "description", "agency", "bankAccount", "heading", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "transactionOptions", "", "bankCode", "ispbCode", "accountType", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJLjava/lang/String;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "getType", "()Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactAccountCellTypesEnum;", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "()Ljava/util/List;", "component8", "()J", "component9", "component10", "copy", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;JJLjava/lang/String;)Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getId", "I", "getIcon", "getDescription", "getAgency", "getBankAccount", "getHeading", "Ljava/util/List;", "getTransactionOptions", "J", "getBankCode", "getIspbCode", "getAccountType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankAccountContactCellVO implements BankContactListItem {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String accountType;
    private final String agency;
    private final String bankAccount;
    private final long bankCode;
    private final int description;
    private final String heading;
    private final int icon;
    private final String id;
    private final long ispbCode;
    private final List<TransactionOptions> transactionOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public BankAccountContactCellVO(String str, int i, int i2, String str2, String str3, String str4, List<? extends TransactionOptions> list, long j, long j2, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.id = str;
        this.icon = i;
        this.description = i2;
        this.agency = str2;
        this.bankAccount = str3;
        this.heading = str4;
        this.transactionOptions = list;
        this.bankCode = j;
        this.ispbCode = j2;
        this.accountType = str5;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final BankContactAccountCellTypesEnum getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BankContactAccountCellTypesEnum bankContactAccountCellTypesEnum = BankContactAccountCellTypesEnum.ContactCell;
        int i4 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return bankContactAccountCellTypesEnum;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        int i2 = this.icon;
        int i3 = this.description;
        String str2 = this.agency;
        String str3 = this.bankAccount;
        String str4 = this.heading;
        List<TransactionOptions> list = this.transactionOptions;
        long j = this.bankCode;
        long j2 = this.ispbCode;
        String str5 = this.accountType;
        StringBuilder sb = new StringBuilder("BankAccountContactCellVO(id=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", description=");
        sb.append(i3);
        sb.append(", agency=");
        sb.append(str2);
        sb.append(", bankAccount=");
        sb.append(str3);
        sb.append(", heading=");
        sb.append(str4);
        sb.append(", transactionOptions=");
        sb.append(list);
        sb.append(", bankCode=");
        sb.append(j);
        sb.append(", ispbCode=");
        sb.append(j2);
        sb.append(", accountType=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((((((this.id.hashCode() * 31) + this.icon) * 31) + this.description) * 31) + this.agency.hashCode()) * 31) + this.bankAccount.hashCode()) * 31) + this.heading.hashCode()) * 31) + this.transactionOptions.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.ispbCode)) * 31) + this.accountType.hashCode();
        int i4 = IsEnabledMessage + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<TransactionOptions> getTransactionOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        List<TransactionOptions> list = this.transactionOptions;
        int i5 = i3 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return list;
    }

    public final long getIspbCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.ispbCode;
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem
    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeading() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.heading;
            int i4 = 54 / 0;
        } else {
            str = this.heading;
        }
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return str;
    }

    public final int getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.description;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.bankCode;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bankAccount;
        int i4 = i3 + 47;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 63;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.accountType;
        int i5 = i3 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 119;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BankAccountContactCellVO)) {
            int i7 = i2 + 65;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i2 + 119;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        BankAccountContactCellVO bankAccountContactCellVO = (BankAccountContactCellVO) other;
        if (!Intrinsics.areEqual(this.id, bankAccountContactCellVO.id) || this.icon != bankAccountContactCellVO.icon || this.description != bankAccountContactCellVO.description || !Intrinsics.areEqual(this.agency, bankAccountContactCellVO.agency) || !Intrinsics.areEqual(this.bankAccount, bankAccountContactCellVO.bankAccount)) {
            return false;
        }
        if (Intrinsics.areEqual(this.heading, bankAccountContactCellVO.heading)) {
            return Intrinsics.areEqual(this.transactionOptions, bankAccountContactCellVO.transactionOptions) && this.bankCode == bankAccountContactCellVO.bankCode && this.ispbCode == bankAccountContactCellVO.ispbCode && Intrinsics.areEqual(this.accountType, bankAccountContactCellVO.accountType);
        }
        int i11 = ColorUtilsCompanion + 61;
        IsEnabledMessage = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final BankAccountContactCellVO copy(String id, int icon, int description, String agency, String bankAccount, String heading, List<? extends TransactionOptions> transactionOptions, long bankCode, long ispbCode, String accountType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        Intrinsics.checkNotNullParameter(heading, "");
        Intrinsics.checkNotNullParameter(transactionOptions, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        BankAccountContactCellVO bankAccountContactCellVO = new BankAccountContactCellVO(id, icon, description, agency, bankAccount, heading, transactionOptions, bankCode, ispbCode, accountType);
        int i2 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bankAccountContactCellVO;
    }

    public final long component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        long j = this.ispbCode;
        if (i4 != 0) {
            int i5 = 97 / 0;
        }
        int i6 = i3 + 5;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return j;
    }

    public final long component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.bankCode;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return j;
    }

    public final List<TransactionOptions> component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<TransactionOptions> list = this.transactionOptions;
        int i4 = i3 + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.heading;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.bankAccount;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.description;
        int i6 = i3 + 19;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 121;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String component10() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.accountType;
            int i4 = 90 / 0;
        } else {
            str = this.accountType;
        }
        int i5 = i3 + 37;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 63;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankAccountContactCellVO copy$default(BankAccountContactCellVO bankAccountContactCellVO, String str, int i, int i2, String str2, String str3, String str4, List list, long j, long j2, String str5, int i3, Object obj) {
        String str6;
        int i4;
        String str7;
        long j3;
        int i5 = 2 % 2;
        if ((i3 & 1) != 0) {
            int i6 = ColorUtilsCompanion + 95;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str6 = bankAccountContactCellVO.id;
        } else {
            str6 = str;
        }
        if ((i3 & 2) != 0) {
            int i8 = IsEnabledMessage + 11;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            i4 = bankAccountContactCellVO.icon;
        } else {
            i4 = i;
        }
        int i10 = (i3 & 4) != 0 ? bankAccountContactCellVO.description : i2;
        String str8 = (i3 & 8) != 0 ? bankAccountContactCellVO.agency : str2;
        String str9 = (i3 & 16) != 0 ? bankAccountContactCellVO.bankAccount : str3;
        if ((i3 & 32) != 0) {
            int i11 = IsEnabledMessage + 125;
            ColorUtilsCompanion = i11 % 128;
            if (i11 % 2 != 0) {
                String str10 = bankAccountContactCellVO.heading;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str7 = bankAccountContactCellVO.heading;
        } else {
            str7 = str4;
        }
        List list2 = (i3 & 64) != 0 ? bankAccountContactCellVO.transactionOptions : list;
        long j4 = (i3 & 128) != 0 ? bankAccountContactCellVO.bankCode : j;
        if ((i3 & 256) != 0) {
            int i12 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                j3 = bankAccountContactCellVO.ispbCode;
                int i13 = 91 / 0;
            } else {
                j3 = bankAccountContactCellVO.ispbCode;
            }
        } else {
            j3 = j2;
        }
        return bankAccountContactCellVO.copy(str6, i4, i10, str8, str9, str7, list2, j4, j3, (i3 & 512) != 0 ? bankAccountContactCellVO.accountType : str5);
    }
}
