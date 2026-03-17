package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;", "", "", "balance", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatementEntry;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/model/InvestmentAccountFutureStatement;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBalance", "Ljava/util/List;", "getEntries"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountFutureStatement {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String balance;
    private final List<InvestmentAccountFutureStatementEntry> entries;

    public InvestmentAccountFutureStatement(String str, List<InvestmentAccountFutureStatementEntry> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.balance = str;
        this.entries = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.balance;
        List<InvestmentAccountFutureStatementEntry> list = this.entries;
        StringBuilder sb = new StringBuilder("InvestmentAccountFutureStatement(balance=");
        sb.append(str);
        sb.append(", entries=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 52 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.balance.hashCode() % 55) * this.entries.hashCode() : (this.balance.hashCode() * 31) + this.entries.hashCode();
        int i3 = FlutterError + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final List<InvestmentAccountFutureStatementEntry> getEntries() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.entries;
        }
        throw null;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (other instanceof InvestmentAccountFutureStatement) {
                InvestmentAccountFutureStatement investmentAccountFutureStatement = (InvestmentAccountFutureStatement) other;
                return Intrinsics.areEqual(this.balance, investmentAccountFutureStatement.balance) && Intrinsics.areEqual(this.entries, investmentAccountFutureStatement.entries);
            }
            int i2 = FlutterError + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtils;
        int i5 = i4 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 53;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final InvestmentAccountFutureStatement copy(String balance, List<InvestmentAccountFutureStatementEntry> entries) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(entries, "");
        InvestmentAccountFutureStatement investmentAccountFutureStatement = new InvestmentAccountFutureStatement(balance, entries);
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return investmentAccountFutureStatement;
        }
        throw null;
    }

    public final List<InvestmentAccountFutureStatementEntry> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<InvestmentAccountFutureStatementEntry> list = this.entries;
        int i5 = i3 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.balance;
            int i4 = 78 / 0;
        } else {
            str = this.balance;
        }
        int i5 = i3 + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InvestmentAccountFutureStatement copy$default(InvestmentAccountFutureStatement investmentAccountFutureStatement, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 61;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = investmentAccountFutureStatement.balance;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 5;
            int i6 = i5 % 128;
            FlutterError = i6;
            int i7 = i5 % 2;
            List<InvestmentAccountFutureStatementEntry> list2 = investmentAccountFutureStatement.entries;
            int i8 = i6 + 7;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            list = list2;
        }
        return investmentAccountFutureStatement.copy(str, list);
    }
}
