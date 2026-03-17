package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/Withdrawals;", "", "", "withdrawalCode", "", "amount", "Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;", "bank", "requestDate", "<init>", "(JLjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;", "component4", "copy", "(JLjava/lang/String;Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;Ljava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/Withdrawals;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "J", "getWithdrawalCode", "Ljava/lang/String;", "getAmount", "Lbr/com/xpinc/finance/transference/service/model/SummaryBankData;", "getBank", "getRequestDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Withdrawals {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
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
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtils = i2 % 128;
        return i2 % 2 != 0 ? (((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) >> 43) % this.amount.hashCode()) * 98) << this.bank.hashCode()) >>> 120) >> this.requestDate.hashCode() : (((((UByte$$ExternalSyntheticBackport0.m(this.withdrawalCode) * 31) + this.amount.hashCode()) * 31) + this.bank.hashCode()) * 31) + this.requestDate.hashCode();
    }

    public final long getWithdrawalCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        long j = this.withdrawalCode;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return j;
        }
        throw null;
    }

    public final String getRequestDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.requestDate;
        }
        throw null;
    }

    public final SummaryBankData getBank() {
        SummaryBankData summaryBankData;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            summaryBankData = this.bank;
            int i4 = 51 / 0;
        } else {
            summaryBankData = this.bank;
        }
        int i5 = i2 + 101;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return summaryBankData;
    }

    public final String getAmount() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.amount;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Withdrawals)) {
            int i5 = i3 + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Withdrawals withdrawals = (Withdrawals) other;
        if (this.withdrawalCode != withdrawals.withdrawalCode) {
            int i7 = i3 + 83;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.amount, withdrawals.amount)) {
            int i9 = IsEnabledMessageCompanion + 105;
            ColorUtils = i9 % 128;
            return i9 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.bank, withdrawals.bank)) {
            return false;
        }
        if (Intrinsics.areEqual(this.requestDate, withdrawals.requestDate)) {
            return true;
        }
        int i10 = ColorUtils + 121;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final Withdrawals copy(long withdrawalCode, String amount, SummaryBankData bank, String requestDate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(amount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(requestDate, "");
        Withdrawals withdrawals = new Withdrawals(withdrawalCode, amount, bank, requestDate);
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return withdrawals;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.requestDate;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final SummaryBankData component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        SummaryBankData summaryBankData = this.bank;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return summaryBankData;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.amount;
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        long j = this.withdrawalCode;
        int i5 = i3 + 73;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return j;
    }

    public static /* synthetic */ Withdrawals copy$default(Withdrawals withdrawals, long j, String str, SummaryBankData summaryBankData, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 97;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            j = withdrawals.withdrawalCode;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            str = withdrawals.amount;
        }
        String str3 = str;
        if ((i & 4) != 0) {
            summaryBankData = withdrawals.bank;
        }
        SummaryBankData summaryBankData2 = summaryBankData;
        if ((i & 8) != 0) {
            int i5 = i4 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str2 = withdrawals.requestDate;
        }
        return withdrawals.copy(j2, str3, summaryBankData2, str2);
    }
}
