package br.com.xpinc.financeui.bankcontacts.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJf\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010(\u001a\u0004\b)\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b*\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b+\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b,\u0010\u0011R\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b-\u0010\u0011R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b/\u0010\u001a"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "", "", "accountId", "nickName", "", "bankCode", "bankIspbCode", "agency", "account", "accountType", "", "Lbr/com/xpinc/financeui/bankcontacts/service/model/TransactionOptionsResponse;", "transactionOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "component5", "component6", "component7", "component8", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/financeui/bankcontacts/service/model/BankAccountResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccountId", "getNickName", "J", "getBankCode", "getBankIspbCode", "getAgency", "getAccount", "getAccountType", "Ljava/util/List;", "getTransactionOptions"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BankAccountResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String account;
    private final String accountId;
    private final String accountType;
    private final String agency;
    private final long bankCode;
    private final long bankIspbCode;
    private final String nickName;
    private final List<TransactionOptionsResponse> transactionOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public BankAccountResponse(String str, String str2, long j, long j2, String str3, String str4, String str5, List<? extends TransactionOptionsResponse> list) {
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
        List<TransactionOptionsResponse> list = this.transactionOptions;
        StringBuilder sb = new StringBuilder("BankAccountResponse(accountId=");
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
        int i2 = IsEnabledMessage + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.accountId.hashCode() * 31) + this.nickName.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankCode)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.bankIspbCode)) * 31) + this.agency.hashCode()) * 31) + this.account.hashCode()) * 31) + this.accountType.hashCode()) * 31) + this.transactionOptions.hashCode();
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TransactionOptionsResponse> getTransactionOptions() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<TransactionOptionsResponse> list = this.transactionOptions;
        int i4 = i2 + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String getNickName() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.nickName;
            int i4 = 40 / 0;
        } else {
            str = this.nickName;
        }
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long getBankIspbCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        long j = this.bankIspbCode;
        int i4 = i2 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 97 / 0;
        }
        return j;
    }

    public final long getBankCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.bankCode;
        if (i4 == 0) {
            int i5 = 36 / 0;
        }
        int i6 = i3 + 97;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return j;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAgency() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.agency;
        int i5 = i2 + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAccountType() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.accountType;
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        return str;
    }

    public final String getAccountId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.accountId;
        }
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.account;
        int i5 = i2 + 97;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 69;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof BankAccountResponse)) {
            return false;
        }
        BankAccountResponse bankAccountResponse = (BankAccountResponse) other;
        if (!Intrinsics.areEqual(this.accountId, bankAccountResponse.accountId)) {
            int i3 = FlutterError + 3;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.nickName, bankAccountResponse.nickName)) {
            return false;
        }
        if (this.bankCode != bankAccountResponse.bankCode) {
            int i5 = IsEnabledMessage + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.bankIspbCode != bankAccountResponse.bankIspbCode) {
            int i7 = FlutterError + 99;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.agency, bankAccountResponse.agency)) {
            int i9 = FlutterError + 99;
            IsEnabledMessage = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.account, bankAccountResponse.account)) {
            int i10 = IsEnabledMessage + 73;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.accountType, bankAccountResponse.accountType)) {
            return false;
        }
        if (Intrinsics.areEqual(this.transactionOptions, bankAccountResponse.transactionOptions)) {
            return true;
        }
        int i12 = IsEnabledMessage + 55;
        FlutterError = i12 % 128;
        int i13 = i12 % 2;
        return false;
    }

    public final BankAccountResponse copy(String accountId, String nickName, long bankCode, long bankIspbCode, String agency, String account, String accountType, List<? extends TransactionOptionsResponse> transactionOptions) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(accountId, "");
        Intrinsics.checkNotNullParameter(nickName, "");
        Intrinsics.checkNotNullParameter(agency, "");
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(accountType, "");
        Intrinsics.checkNotNullParameter(transactionOptions, "");
        BankAccountResponse bankAccountResponse = new BankAccountResponse(accountId, nickName, bankCode, bankIspbCode, agency, account, accountType, transactionOptions);
        int i2 = FlutterError + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return bankAccountResponse;
        }
        throw null;
    }

    public final List<TransactionOptionsResponse> component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<TransactionOptionsResponse> list = this.transactionOptions;
        int i4 = i3 + 119;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.accountType;
        int i4 = i3 + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component6() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.account;
            int i4 = 84 / 0;
        } else {
            str = this.account;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 54 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.agency;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final long component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.bankIspbCode;
        int i5 = i3 + 73;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
        return j;
    }

    public final long component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        long j = this.bankCode;
        if (i4 == 0) {
            int i5 = 54 / 0;
        }
        int i6 = i3 + 33;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nickName;
        if (i3 == 0) {
            int i4 = 8 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.accountId;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BankAccountResponse copy$default(BankAccountResponse bankAccountResponse, String str, String str2, long j, long j2, String str3, String str4, String str5, List list, int i, Object obj) {
        long j3;
        String str6;
        String str7;
        int i2 = 2 % 2;
        String str8 = (i & 1) != 0 ? bankAccountResponse.accountId : str;
        String str9 = (i & 2) != 0 ? bankAccountResponse.nickName : str2;
        long j4 = (i & 4) != 0 ? bankAccountResponse.bankCode : j;
        if ((i & 8) != 0) {
            int i3 = IsEnabledMessage + 107;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                j3 = bankAccountResponse.bankIspbCode;
                int i4 = 84 / 0;
            } else {
                j3 = bankAccountResponse.bankIspbCode;
            }
        } else {
            j3 = j2;
        }
        String str10 = (i & 16) != 0 ? bankAccountResponse.agency : str3;
        if ((i & 32) != 0) {
            int i5 = IsEnabledMessage + 79;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            str6 = bankAccountResponse.account;
            int i8 = i6 + 91;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 5 / 3;
            }
        } else {
            str6 = str4;
        }
        if ((i & 64) != 0) {
            int i10 = FlutterError + 57;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str7 = bankAccountResponse.accountType;
        } else {
            str7 = str5;
        }
        BankAccountResponse bankAccountResponseCopy = bankAccountResponse.copy(str8, str9, j4, j3, str10, str6, str7, (i & 128) != 0 ? bankAccountResponse.transactionOptions : list);
        int i12 = IsEnabledMessage + 53;
        FlutterError = i12 % 128;
        if (i12 % 2 == 0) {
            int i13 = 37 / 0;
        }
        return bankAccountResponseCopy;
    }
}
