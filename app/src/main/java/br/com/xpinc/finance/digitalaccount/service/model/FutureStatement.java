package br.com.xpinc.finance.digitalaccount.service.model;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;", "", "", "balance", "", "Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatementEntry;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/digitalaccount/service/model/FutureStatement;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getBalance", "Ljava/util/List;", "getEntries"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FutureStatement {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String balance;
    private final List<FutureStatementEntry> entries;

    public FutureStatement(String str, List<FutureStatementEntry> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.balance = str;
        this.entries = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.balance;
        List<FutureStatementEntry> list = this.entries;
        StringBuilder sb = new StringBuilder("FutureStatement(balance=");
        sb.append(str);
        sb.append(", entries=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.balance.hashCode() * 31) + this.entries.hashCode();
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<FutureStatementEntry> getEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<FutureStatementEntry> list = this.entries;
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return list;
    }

    public final String getBalance() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 101;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FutureStatement)) {
            int i5 = i2 + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 58 / 0;
            }
            return false;
        }
        FutureStatement futureStatement = (FutureStatement) other;
        if (!Intrinsics.areEqual(this.balance, futureStatement.balance)) {
            return false;
        }
        if (Intrinsics.areEqual(this.entries, futureStatement.entries)) {
            return true;
        }
        int i7 = IsEnabledMessage + 43;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final FutureStatement copy(String balance, List<FutureStatementEntry> entries) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(balance, "");
        Intrinsics.checkNotNullParameter(entries, "");
        FutureStatement futureStatement = new FutureStatement(balance, entries);
        int i2 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return futureStatement;
    }

    public final List<FutureStatementEntry> component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.entries;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.balance;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FutureStatement copy$default(FutureStatement futureStatement, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 115;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = futureStatement.balance;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 111;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            list = futureStatement.entries;
            if (i6 != 0) {
                int i7 = 62 / 0;
            }
        }
        FutureStatement futureStatementCopy = futureStatement.copy(str, list);
        int i8 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return futureStatementCopy;
        }
        throw null;
    }
}
