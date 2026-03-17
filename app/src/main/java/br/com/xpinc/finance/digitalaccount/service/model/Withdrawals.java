package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/Withdrawals;", "", "", "withdrawalCode", "", "amount", "Lbr/com/xpinc/finance/digitalaccount/service/model/SummaryBankData;", "bank", "requestDate", "<init>", "(JLjava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/SummaryBankData;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/finance/digitalaccount/service/model/SummaryBankData;", "component4", "copy", "(JLjava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/SummaryBankData;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/service/model/Withdrawals;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getWithdrawalCode", "Ljava/lang/String;", "getAmount", "Lbr/com/xpinc/finance/digitalaccount/service/model/SummaryBankData;", "getBank", "getRequestDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Withdrawals {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String amount;
    private final SummaryBankData bank;
    private final String requestDate;
    private final long withdrawalCode;

    public Withdrawals(long j, String str, SummaryBankData summaryBankData, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(summaryBankData, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.withdrawalCode = j;
        this.amount = str;
        this.bank = summaryBankData;
        this.requestDate = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.withdrawalCode;
        String str = this.amount;
        SummaryBankData summaryBankData = this.bank;
        String str2 = this.requestDate;
        StringBuilder sb = new StringBuilder("Withdrawals(withdrawalCode=");
        sb.append(j);
        sb.append(", amount=");
        sb.append(str);
        sb.append(", bank=");
        sb.append(summaryBankData);
        sb.append(", requestDate=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 != 0 ? (((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) >>> 114) >>> this.amount.hashCode()) >> 86) * this.bank.hashCode()) * 30) >>> this.requestDate.hashCode() : (((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) * 31) + this.amount.hashCode()) * 31) + this.bank.hashCode()) * 31) + this.requestDate.hashCode();
    }

    public final long getWithdrawalCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        long j = this.withdrawalCode;
        int i4 = i3 + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return j;
        }
        obj.hashCode();
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestDate;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SummaryBankData getBank() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SummaryBankData summaryBankData = this.bank;
        int i5 = i2 + 109;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return summaryBankData;
    }

    public final String getAmount() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.amount;
            int i4 = 32 / 0;
        } else {
            str = this.amount;
        }
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Withdrawals)) {
            return false;
        }
        Withdrawals withdrawals = (Withdrawals) other;
        if (this.withdrawalCode != withdrawals.withdrawalCode) {
            int i2 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.amount, withdrawals.amount)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bank, withdrawals.bank)) {
            int i3 = IsEnabledMessage + 121;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.requestDate, withdrawals.requestDate)) {
            return true;
        }
        int i5 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final Withdrawals copy(long withdrawalCode, String amount, SummaryBankData bank, String requestDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(requestDate, "");
        Withdrawals withdrawals = new Withdrawals(withdrawalCode, amount, bank, requestDate);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return withdrawals;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.requestDate;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final SummaryBankData component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 63;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SummaryBankData summaryBankData = this.bank;
        int i5 = i2 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return summaryBankData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.amount;
        int i5 = i2 + 59;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.withdrawalCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Withdrawals copy$default(Withdrawals withdrawals, long j, String str, SummaryBankData summaryBankData, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            j = withdrawals.withdrawalCode;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            int i5 = i3 + 119;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str = withdrawals.amount;
            if (i6 == 0) {
                int i7 = 43 / 0;
            }
        }
        String str3 = str;
        if ((i & 4) != 0) {
            summaryBankData = withdrawals.bank;
        }
        SummaryBankData summaryBankData2 = summaryBankData;
        if ((i & 8) != 0) {
            str2 = withdrawals.requestDate;
        }
        return withdrawals.copy(j2, str3, summaryBankData2, str2);
    }
}
