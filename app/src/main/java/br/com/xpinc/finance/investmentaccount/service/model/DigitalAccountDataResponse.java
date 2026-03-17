package br.com.xpinc.finance.investmentaccount.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\rHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010\u0015J\u0084\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00102\u001a\u0004\b4\u0010\u0019R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00105\u001a\u0004\b6\u0010\u001cR\u001a\u0010\n\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b7\u0010\u0015R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00108\u001a\u0004\b9\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b;\u0010!R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010<\u001a\u0004\b=\u0010#R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b>\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/investmentaccount/service/model/DigitalAccountDataResponse;", "", "", "branch", "bankAccount", "bank", "", "hasDigitalAccount", "showDigitalAccountOffer", "needsDoActivation", "balance", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureStatement;", "futureStatement", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "futureWithdrawal", "Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;", "debitStatus", "digitalAccountBalance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/finance/investmentaccount/service/model/FutureStatement;Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "()Lbr/com/xpinc/finance/investmentaccount/service/model/FutureStatement;", "component9", "()Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "component10", "()Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;", "component11", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/finance/investmentaccount/service/model/FutureStatement;Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;Ljava/lang/String;)Lbr/com/xpinc/finance/investmentaccount/service/model/DigitalAccountDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBranch", "getBankAccount", "getBank", "Z", "getHasDigitalAccount", "getShowDigitalAccountOffer", "Ljava/lang/Boolean;", "getNeedsDoActivation", "getBalance", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureStatement;", "getFutureStatement", "Lbr/com/xpinc/finance/investmentaccount/service/model/FutureWithdrawal;", "getFutureWithdrawal", "Lbr/com/xpinc/finance/investmentaccount/service/model/DebitCardStatusResponse;", "getDebitStatus", "getDigitalAccountBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountDataResponse {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String balance;
    private final String bank;
    private final String bankAccount;
    private final String branch;
    private final DebitCardStatusResponse debitStatus;
    private final String digitalAccountBalance;
    private final FutureStatement futureStatement;
    private final FutureWithdrawal futureWithdrawal;
    private final boolean hasDigitalAccount;
    private final Boolean needsDoActivation;
    private final boolean showDigitalAccountOffer;

    public DigitalAccountDataResponse(String str, String str2, String str3, boolean z, boolean z2, Boolean bool, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(futureStatement, "");
        Intrinsics.checkNotNullParameter(futureWithdrawal, "");
        this.branch = str;
        this.bankAccount = str2;
        this.bank = str3;
        this.hasDigitalAccount = z;
        this.showDigitalAccountOffer = z2;
        this.needsDoActivation = bool;
        this.balance = str4;
        this.futureStatement = futureStatement;
        this.futureWithdrawal = futureWithdrawal;
        this.debitStatus = debitCardStatusResponse;
        this.digitalAccountBalance = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountDataResponse(String str, String str2, String str3, boolean z, boolean z2, Boolean bool, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool2;
        String str6;
        if ((i & 32) != 0) {
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 1024) != 0) {
            int i4 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            str6 = null;
        } else {
            str6 = str5;
        }
        this(str, str2, str3, z, z2, bool2, str4, futureStatement, futureWithdrawal, debitCardStatusResponse, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.branch;
        String str2 = this.bankAccount;
        String str3 = this.bank;
        boolean z = this.hasDigitalAccount;
        boolean z2 = this.showDigitalAccountOffer;
        Boolean bool = this.needsDoActivation;
        String str4 = this.balance;
        FutureStatement futureStatement = this.futureStatement;
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        String str5 = this.digitalAccountBalance;
        StringBuilder sb = new StringBuilder("DigitalAccountDataResponse(branch=");
        sb.append(str);
        sb.append(", bankAccount=");
        sb.append(str2);
        sb.append(", bank=");
        sb.append(str3);
        sb.append(", hasDigitalAccount=");
        sb.append(z);
        sb.append(", showDigitalAccountOffer=");
        sb.append(z2);
        sb.append(", needsDoActivation=");
        sb.append(bool);
        sb.append(", balance=");
        sb.append(str4);
        sb.append(", futureStatement=");
        sb.append(futureStatement);
        sb.append(", futureWithdrawal=");
        sb.append(futureWithdrawal);
        sb.append(", debitStatus=");
        sb.append(debitCardStatusResponse);
        sb.append(", digitalAccountBalance=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.branch.hashCode();
        int iHashCode3 = this.bankAccount.hashCode();
        int iHashCode4 = this.bank.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.hasDigitalAccount);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.showDigitalAccountOffer);
        Boolean bool = this.needsDoActivation;
        int iHashCode5 = 0;
        if (bool == null) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
            int i4 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int iHashCode6 = this.balance.hashCode();
        int iHashCode7 = this.futureStatement.hashCode();
        int iHashCode8 = this.futureWithdrawal.hashCode();
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        int iHashCode9 = debitCardStatusResponse == null ? 0 : debitCardStatusResponse.hashCode();
        String str = this.digitalAccountBalance;
        if (str != null) {
            int i6 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode5 = str.hashCode();
        }
        return (((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iM) * 31) + iM2) * 31) + iHashCode) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode5;
    }

    public final boolean getShowDigitalAccountOffer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.showDigitalAccountOffer;
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return z;
    }

    public final Boolean getNeedsDoActivation() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.needsDoActivation;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean getHasDigitalAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasDigitalAccount;
        int i5 = i2 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final FutureWithdrawal getFutureWithdrawal() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        int i5 = i2 + 101;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return futureWithdrawal;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FutureStatement getFutureStatement() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.futureStatement;
        }
        throw null;
    }

    public final String getDigitalAccountBalance() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            str = this.digitalAccountBalance;
            int i4 = 44 / 0;
        } else {
            str = this.digitalAccountBalance;
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final DebitCardStatusResponse getDebitStatus() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        int i5 = i2 + 31;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return debitCardStatusResponse;
    }

    public final String getBranch() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.branch;
        int i4 = i2 + 37;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBankAccount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.bankAccount;
        int i4 = i3 + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBank() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.bank;
        int i4 = i2 + 43;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 49;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.balance;
        int i5 = i2 + 15;
        ColorUtilsCompanion = i5 % 128;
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
        if (!(other instanceof DigitalAccountDataResponse)) {
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        DigitalAccountDataResponse digitalAccountDataResponse = (DigitalAccountDataResponse) other;
        if (!Intrinsics.areEqual(this.branch, digitalAccountDataResponse.branch) || !Intrinsics.areEqual(this.bankAccount, digitalAccountDataResponse.bankAccount) || !Intrinsics.areEqual(this.bank, digitalAccountDataResponse.bank) || this.hasDigitalAccount != digitalAccountDataResponse.hasDigitalAccount || this.showDigitalAccountOffer != digitalAccountDataResponse.showDigitalAccountOffer || !Intrinsics.areEqual(this.needsDoActivation, digitalAccountDataResponse.needsDoActivation) || !Intrinsics.areEqual(this.balance, digitalAccountDataResponse.balance) || !Intrinsics.areEqual(this.futureStatement, digitalAccountDataResponse.futureStatement)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.futureWithdrawal, digitalAccountDataResponse.futureWithdrawal)) {
            int i4 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (this.debitStatus != digitalAccountDataResponse.debitStatus) {
            int i5 = IsEnabledMessageCompanion + 13;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.digitalAccountBalance, digitalAccountDataResponse.digitalAccountBalance)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i7 % 128;
        return i7 % 2 == 0;
    }

    public final DigitalAccountDataResponse copy(String branch, String bankAccount, String bank, boolean hasDigitalAccount, boolean showDigitalAccountOffer, Boolean needsDoActivation, String balance, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitStatus, String digitalAccountBalance) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(branch, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        Intrinsics.checkNotNullParameter(bank, "");
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(futureStatement, "");
        Intrinsics.checkNotNullParameter(futureWithdrawal, "");
        DigitalAccountDataResponse digitalAccountDataResponse = new DigitalAccountDataResponse(branch, bankAccount, bank, hasDigitalAccount, showDigitalAccountOffer, needsDoActivation, balance, futureStatement, futureWithdrawal, debitStatus, digitalAccountBalance);
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 45 / 0;
        }
        return digitalAccountDataResponse;
    }

    public final FutureWithdrawal component9() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        FutureWithdrawal futureWithdrawal = this.futureWithdrawal;
        int i5 = i3 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return futureWithdrawal;
    }

    public final FutureStatement component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        FutureStatement futureStatement = this.futureStatement;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return futureStatement;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.balance;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.needsDoActivation;
        int i4 = i2 + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 13 / 0;
        }
        return bool;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.showDigitalAccountOffer;
        int i4 = i3 + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.hasDigitalAccount;
        int i4 = i3 + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.bank;
        if (i3 == 0) {
            int i4 = 51 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.bankAccount;
        int i4 = i2 + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component11() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.digitalAccountBalance;
        }
        throw null;
    }

    public final DebitCardStatusResponse component10() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DebitCardStatusResponse debitCardStatusResponse = this.debitStatus;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return debitCardStatusResponse;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.branch;
        int i4 = i3 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ DigitalAccountDataResponse copy$default(DigitalAccountDataResponse digitalAccountDataResponse, String str, String str2, String str3, boolean z, boolean z2, Boolean bool, String str4, FutureStatement futureStatement, FutureWithdrawal futureWithdrawal, DebitCardStatusResponse debitCardStatusResponse, String str5, int i, Object obj) {
        String str6;
        boolean z3;
        Boolean bool2;
        FutureWithdrawal futureWithdrawal2;
        int i2 = 2 % 2;
        String str7 = (i & 1) != 0 ? digitalAccountDataResponse.branch : str;
        String str8 = (i & 2) != 0 ? digitalAccountDataResponse.bankAccount : str2;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                String str9 = digitalAccountDataResponse.bank;
                throw null;
            }
            str6 = digitalAccountDataResponse.bank;
        } else {
            str6 = str3;
        }
        if ((i & 8) != 0) {
            z3 = digitalAccountDataResponse.hasDigitalAccount;
            int i4 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 4;
            }
        } else {
            z3 = z;
        }
        boolean z4 = (i & 16) != 0 ? digitalAccountDataResponse.showDigitalAccountOffer : z2;
        if ((i & 32) != 0) {
            int i6 = IsEnabledMessageCompanion + 31;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                bool2 = digitalAccountDataResponse.needsDoActivation;
                int i7 = 13 / 0;
            } else {
                bool2 = digitalAccountDataResponse.needsDoActivation;
            }
        } else {
            bool2 = bool;
        }
        String str10 = (i & 64) != 0 ? digitalAccountDataResponse.balance : str4;
        FutureStatement futureStatement2 = (i & 128) != 0 ? digitalAccountDataResponse.futureStatement : futureStatement;
        if ((i & 256) != 0) {
            int i8 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            futureWithdrawal2 = digitalAccountDataResponse.futureWithdrawal;
            if (i9 == 0) {
                int i10 = 88 / 0;
            }
        } else {
            futureWithdrawal2 = futureWithdrawal;
        }
        return digitalAccountDataResponse.copy(str7, str8, str6, z3, z4, bool2, str10, futureStatement2, futureWithdrawal2, (i & 512) != 0 ? digitalAccountDataResponse.debitStatus : debitCardStatusResponse, (i & 1024) != 0 ? digitalAccountDataResponse.digitalAccountBalance : str5);
    }
}
