package br.com.xpinc.finance.navigations.model.bankcontacts.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJf\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b*\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0011R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u001a"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "", "", "accountId", "nickName", "", "bankCode", "bankIspbCode", "agency", "account", "accountType", "", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/TransactionOptions;", "transactionOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/ContactBankAccount;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountId", "getNickName", "J", "getBankCode", "getBankIspbCode", "getAgency", "getAccount", "getAccountType", "Ljava/util/List;", "getTransactionOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ContactBankAccount {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String account;
    private final String accountId;
    private final String accountType;
    private final String agency;
    private final long bankCode;
    private final long bankIspbCode;
    private final String nickName;
    private final List<TransactionOptions> transactionOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public ContactBankAccount(String str, String str2, long j, long j2, String str3, String str4, String str5, List<? extends TransactionOptions> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.accountId = str;
        this.nickName = str2;
        this.bankCode = j;
        this.bankIspbCode = j2;
        this.agency = str3;
        this.account = str4;
        this.accountType = str5;
        this.transactionOptions = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.accountId;
        String str2 = this.nickName;
        long j = this.bankCode;
        long j2 = this.bankIspbCode;
        String str3 = this.agency;
        String str4 = this.account;
        String str5 = this.accountType;
        List<TransactionOptions> list = this.transactionOptions;
        StringBuilder sb = new StringBuilder("ContactBankAccount(accountId=");
        sb.append(str);
        sb.append(", nickName=");
        sb.append(str2);
        sb.append(", bankCode=");
        sb.append(j);
        sb.append(", bankIspbCode=");
        sb.append(j2);
        sb.append(", agency=");
        sb.append(str3);
        sb.append(", account=");
        sb.append(str4);
        sb.append(", accountType=");
        sb.append(str5);
        sb.append(", transactionOptions=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.accountId.hashCode() * 31) + this.nickName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankIspbCode)) * 31) + this.agency.hashCode()) * 31) + this.account.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.transactionOptions.hashCode();
        int i4 = IsEnabledMessage + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<TransactionOptions> getTransactionOptions() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        List<TransactionOptions> list = this.transactionOptions;
        if (i3 != 0) {
            int i4 = 8 / 0;
        }
        return list;
    }

    public final String getNickName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 89;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nickName;
        int i5 = i2 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public final long getBankIspbCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        long j = this.bankIspbCode;
        int i4 = i2 + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return j;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        long j = this.bankCode;
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return j;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.agency;
        }
        throw null;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountType;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountId;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 121;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof ContactBankAccount)) {
            int i7 = i2 + 53;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        ContactBankAccount contactBankAccount = (ContactBankAccount) other;
        if (!Intrinsics.areEqual(this.accountId, contactBankAccount.accountId) || !Intrinsics.areEqual(this.nickName, contactBankAccount.nickName) || this.bankCode != contactBankAccount.bankCode || this.bankIspbCode != contactBankAccount.bankIspbCode) {
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, contactBankAccount.agency)) {
            int i9 = FlutterError + 67;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.account, contactBankAccount.account)) {
            return false;
        }
        if (Intrinsics.areEqual(this.accountType, contactBankAccount.accountType)) {
            return Intrinsics.areEqual(this.transactionOptions, contactBankAccount.transactionOptions);
        }
        int i11 = IsEnabledMessage + 15;
        FlutterError = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final ContactBankAccount copy(String accountId, String nickName, long bankCode, long bankIspbCode, String agency, String account, String accountType, List<? extends TransactionOptions> transactionOptions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(nickName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(transactionOptions, "");
        ContactBankAccount contactBankAccount = new ContactBankAccount(accountId, nickName, bankCode, bankIspbCode, agency, account, accountType, transactionOptions);
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return contactBankAccount;
    }

    public final List<TransactionOptions> component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<TransactionOptions> list = this.transactionOptions;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 69 / 0;
        }
        return list;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.accountType;
        int i5 = i2 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 37;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 38 / 0;
        }
        return str;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        long j = this.bankIspbCode;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bankCode;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.nickName;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.accountId;
        int i4 = i3 + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactBankAccount copy$default(ContactBankAccount contactBankAccount, String str, String str2, long j, long j2, String str3, String str4, String str5, List list, int i, Object obj) {
        String str6;
        List list2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 123;
        int i4 = i3 % 128;
        FlutterError = i4;
        String str7 = (i3 % 2 == 0 ? (i & 1) == 0 : (i & 1) == 0) ? str : contactBankAccount.accountId;
        String str8 = (i & 2) != 0 ? contactBankAccount.nickName : str2;
        long j3 = (i & 4) != 0 ? contactBankAccount.bankCode : j;
        long j4 = (i & 8) != 0 ? contactBankAccount.bankIspbCode : j2;
        String str9 = (i & 16) != 0 ? contactBankAccount.agency : str3;
        if ((i & 32) != 0) {
            int i5 = i4 + 125;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str6 = contactBankAccount.account;
        } else {
            str6 = str4;
        }
        String str10 = (i & 64) != 0 ? contactBankAccount.accountType : str5;
        if ((i & 128) != 0) {
            int i7 = i4 + 105;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            list2 = contactBankAccount.transactionOptions;
        } else {
            list2 = list;
        }
        ContactBankAccount contactBankAccountCopy = contactBankAccount.copy(str7, str8, j3, j4, str9, str6, str10, list2);
        int i9 = IsEnabledMessage + 73;
        FlutterError = i9 % 128;
        int i10 = i9 % 2;
        return contactBankAccountCopy;
    }
}
