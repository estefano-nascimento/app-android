package br.com.xpinc.finance.digitalaccount.home.domain.model;

import br.com.xpinc.financecomponenents.recycler.home.model.transactions.LastTransactionsState;
import br.com.xpinc.mobile.commons.session.balanceprovider.domain.model.AccountBalanceResult;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ^\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00101\u001a\u0004\b2\u0010\u001aR\u001a\u0010\f\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00101\u001a\u0004\b\f\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001d"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "balanceResult", "", "availableOverdraft", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "futureEntriesBalance", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "lastTransactionsState", "", "showBalanceUpdateAlert", "isLoading", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;DLbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;ZZLjava/lang/Throwable;)V", "component1", "()Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "component2", "()D", "component3", "()Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "component4", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "component5", "()Z", "component6", "component7", "()Ljava/lang/Throwable;", "copy", "(Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;DLbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;ZZLjava/lang/Throwable;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/session/balanceprovider/domain/model/AccountBalanceResult;", "getBalanceResult", "D", "getAvailableOverdraft", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/FutureEntriesBalance;", "getFutureEntriesBalance", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "getLastTransactionsState", "Z", "getShowBalanceUpdateAlert", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountState {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final double availableOverdraft;
    private final AccountBalanceResult balanceResult;
    private final Throwable error;
    private final FutureEntriesBalance futureEntriesBalance;
    private final boolean isLoading;
    private final LastTransactionsState lastTransactionsState;
    private final boolean showBalanceUpdateAlert;

    public DigitalAccountState(AccountBalanceResult accountBalanceResult, double d, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState, boolean z, boolean z2, Throwable th) {
        this.balanceResult = accountBalanceResult;
        this.availableOverdraft = d;
        this.futureEntriesBalance = futureEntriesBalance;
        this.lastTransactionsState = lastTransactionsState;
        this.showBalanceUpdateAlert = z;
        this.isLoading = z2;
        this.error = th;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountState(AccountBalanceResult accountBalanceResult, double d, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState, boolean z, boolean z2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        AccountBalanceResult accountBalanceResult2;
        LastTransactionsState lastTransactionsState2;
        boolean z3;
        Throwable th2 = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 101;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 89;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            accountBalanceResult2 = null;
        } else {
            accountBalanceResult2 = accountBalanceResult;
        }
        double d2 = (i & 2) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d;
        FutureEntriesBalance futureEntriesBalance2 = (i & 4) != 0 ? null : futureEntriesBalance;
        boolean z4 = false;
        if ((i & 8) != 0) {
            int i7 = FlutterError + 105;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 82 / 0;
            }
            lastTransactionsState2 = null;
        } else {
            lastTransactionsState2 = lastTransactionsState;
        }
        if ((i & 16) != 0) {
            int i9 = 2 % 2;
        } else {
            z4 = z;
        }
        if ((i & 32) != 0) {
            int i10 = FlutterError + 79;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            z3 = true;
        } else {
            z3 = z2;
        }
        if ((i & 64) != 0) {
            int i12 = IsEnabledMessageCompanion + 25;
            FlutterError = i12 % 128;
            if (i12 % 2 == 0) {
                th2.hashCode();
                throw null;
            }
            int i13 = 2 % 2;
        } else {
            th2 = th;
        }
        this(accountBalanceResult2, d2, futureEntriesBalance2, lastTransactionsState2, z4, z3, th2);
    }

    public final String toString() {
        int i = 2 % 2;
        AccountBalanceResult accountBalanceResult = this.balanceResult;
        double d = this.availableOverdraft;
        FutureEntriesBalance futureEntriesBalance = this.futureEntriesBalance;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        boolean z = this.showBalanceUpdateAlert;
        boolean z2 = this.isLoading;
        Throwable th = this.error;
        StringBuilder sb = new StringBuilder("DigitalAccountState(balanceResult=");
        sb.append(accountBalanceResult);
        sb.append(", availableOverdraft=");
        sb.append(d);
        sb.append(", futureEntriesBalance=");
        sb.append(futureEntriesBalance);
        sb.append(", lastTransactionsState=");
        sb.append(lastTransactionsState);
        sb.append(", showBalanceUpdateAlert=");
        sb.append(z);
        sb.append(", isLoading=");
        sb.append(z2);
        sb.append(", error=");
        sb.append(th);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 35 / 0;
        }
        return string;
    }

    public final boolean isLoading() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isLoading;
        int i5 = i3 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 54 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        AccountBalanceResult accountBalanceResult = this.balanceResult;
        if (accountBalanceResult == null) {
            int i2 = FlutterError + 23;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = accountBalanceResult.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.availableOverdraft);
        FutureEntriesBalance futureEntriesBalance = this.futureEntriesBalance;
        if (futureEntriesBalance == null) {
            int i4 = IsEnabledMessageCompanion + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = futureEntriesBalance.hashCode();
        }
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        if (lastTransactionsState == null) {
            int i6 = FlutterError + 57;
            IsEnabledMessageCompanion = i6 % 128;
            iHashCode3 = i6 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = lastTransactionsState.hashCode();
        }
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.showBalanceUpdateAlert);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.isLoading);
        Throwable th = this.error;
        return (((((((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM2) * 31) + iM3) * 31) + (th != null ? th.hashCode() : 0);
    }

    public final boolean getShowBalanceUpdateAlert() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showBalanceUpdateAlert;
        int i5 = i2 + 67;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final LastTransactionsState getLastTransactionsState() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return lastTransactionsState;
    }

    public final FutureEntriesBalance getFutureEntriesBalance() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        FutureEntriesBalance futureEntriesBalance = this.futureEntriesBalance;
        int i5 = i3 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return futureEntriesBalance;
    }

    public final Throwable getError() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Throwable th = this.error;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return th;
    }

    public final AccountBalanceResult getBalanceResult() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        AccountBalanceResult accountBalanceResult = this.balanceResult;
        if (i3 != 0) {
            int i4 = 33 / 0;
        }
        return accountBalanceResult;
    }

    public final double getAvailableOverdraft() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        double d = this.availableOverdraft;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return d;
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
        if (!(other instanceof DigitalAccountState)) {
            return false;
        }
        DigitalAccountState digitalAccountState = (DigitalAccountState) other;
        if (!Intrinsics.areEqual(this.balanceResult, digitalAccountState.balanceResult)) {
            int i2 = IsEnabledMessageCompanion + 57;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Double.compare(this.availableOverdraft, digitalAccountState.availableOverdraft) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.futureEntriesBalance, digitalAccountState.futureEntriesBalance)) {
            int i4 = FlutterError + 27;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 66 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.lastTransactionsState, digitalAccountState.lastTransactionsState)) {
            return false;
        }
        if (this.showBalanceUpdateAlert != digitalAccountState.showBalanceUpdateAlert) {
            int i6 = IsEnabledMessageCompanion + 31;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.isLoading == digitalAccountState.isLoading) {
            return Intrinsics.areEqual(this.error, digitalAccountState.error);
        }
        int i8 = FlutterError + 27;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final DigitalAccountState copy(AccountBalanceResult balanceResult, double availableOverdraft, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState, boolean showBalanceUpdateAlert, boolean isLoading, Throwable error) {
        int i = 2 % 2;
        DigitalAccountState digitalAccountState = new DigitalAccountState(balanceResult, availableOverdraft, futureEntriesBalance, lastTransactionsState, showBalanceUpdateAlert, isLoading, error);
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountState;
    }

    public final Throwable component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Throwable th = this.error;
        int i5 = i2 + 89;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return th;
        }
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.isLoading;
        int i4 = i3 + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showBalanceUpdateAlert;
        }
        throw null;
    }

    public final LastTransactionsState component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        int i5 = i2 + 55;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return lastTransactionsState;
    }

    public final FutureEntriesBalance component3() {
        FutureEntriesBalance futureEntriesBalance;
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            futureEntriesBalance = this.futureEntriesBalance;
            int i4 = 10 / 0;
        } else {
            futureEntriesBalance = this.futureEntriesBalance;
        }
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return futureEntriesBalance;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        double d = this.availableOverdraft;
        int i4 = i3 + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final AccountBalanceResult component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AccountBalanceResult accountBalanceResult = this.balanceResult;
        int i4 = i3 + 111;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return accountBalanceResult;
    }

    public static /* synthetic */ DigitalAccountState copy$default(DigitalAccountState digitalAccountState, AccountBalanceResult accountBalanceResult, double d, FutureEntriesBalance futureEntriesBalance, LastTransactionsState lastTransactionsState, boolean z, boolean z2, Throwable th, int i, Object obj) {
        AccountBalanceResult accountBalanceResult2;
        double d2;
        boolean z3;
        boolean z4;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 43;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                accountBalanceResult2 = digitalAccountState.balanceResult;
                int i4 = 94 / 0;
            } else {
                accountBalanceResult2 = digitalAccountState.balanceResult;
            }
        } else {
            accountBalanceResult2 = accountBalanceResult;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                d2 = digitalAccountState.availableOverdraft;
                int i7 = 4 / 0;
            } else {
                d2 = digitalAccountState.availableOverdraft;
            }
            int i8 = i5 + 79;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
        } else {
            d2 = d;
        }
        FutureEntriesBalance futureEntriesBalance2 = (i & 4) != 0 ? digitalAccountState.futureEntriesBalance : futureEntriesBalance;
        LastTransactionsState lastTransactionsState2 = (i & 8) != 0 ? digitalAccountState.lastTransactionsState : lastTransactionsState;
        if ((i & 16) != 0) {
            int i10 = FlutterError + 123;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            z3 = digitalAccountState.showBalanceUpdateAlert;
        } else {
            z3 = z;
        }
        if ((i & 32) != 0) {
            z4 = digitalAccountState.isLoading;
            int i12 = IsEnabledMessageCompanion + 29;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
        } else {
            z4 = z2;
        }
        DigitalAccountState digitalAccountStateCopy = digitalAccountState.copy(accountBalanceResult2, d2, futureEntriesBalance2, lastTransactionsState2, z3, z4, (i & 64) != 0 ? digitalAccountState.error : th);
        int i14 = FlutterError + 107;
        IsEnabledMessageCompanion = i14 % 128;
        int i15 = i14 % 2;
        return digitalAccountStateCopy;
    }

    public DigitalAccountState() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, false, false, null, 127, null);
    }
}
