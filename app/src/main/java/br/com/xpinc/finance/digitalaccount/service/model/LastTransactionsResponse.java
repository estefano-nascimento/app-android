package br.com.xpinc.finance.digitalaccount.service.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "", "", "sessionTitle", "", "Lbr/com/xpinc/finance/digitalaccount/service/model/TransactionEntryResponse;", "lastEntries", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getSessionTitle", "Ljava/util/List;", "getLastEntries"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LastTransactionsResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<TransactionEntryResponse> lastEntries;
    private final String sessionTitle;

    public LastTransactionsResponse(String str, List<TransactionEntryResponse> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.sessionTitle = str;
        this.lastEntries = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.sessionTitle;
        List<TransactionEntryResponse> list = this.lastEntries;
        StringBuilder sb = new StringBuilder("LastTransactionsResponse(sessionTitle=");
        sb.append(str);
        sb.append(", lastEntries=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.sessionTitle.hashCode();
        return i3 == 0 ? (iHashCode / 21) - this.lastEntries.hashCode() : (iHashCode * 31) + this.lastEntries.hashCode();
    }

    public final String getSessionTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sessionTitle;
        int i5 = i2 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<TransactionEntryResponse> getLastEntries() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        List<TransactionEntryResponse> list = this.lastEntries;
        int i5 = i2 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof LastTransactionsResponse)) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 == 0;
        }
        LastTransactionsResponse lastTransactionsResponse = (LastTransactionsResponse) other;
        if (!Intrinsics.areEqual(this.sessionTitle, lastTransactionsResponse.sessionTitle)) {
            return false;
        }
        if (Intrinsics.areEqual(this.lastEntries, lastTransactionsResponse.lastEntries)) {
            return true;
        }
        int i3 = IsEnabledMessage + 103;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final LastTransactionsResponse copy(String sessionTitle, List<TransactionEntryResponse> lastEntries) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(sessionTitle, "");
        Intrinsics.checkNotNullParameter(lastEntries, "");
        LastTransactionsResponse lastTransactionsResponse = new LastTransactionsResponse(sessionTitle, lastEntries);
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return lastTransactionsResponse;
    }

    public final List<TransactionEntryResponse> component2() {
        List<TransactionEntryResponse> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            list = this.lastEntries;
            int i4 = 39 / 0;
        } else {
            list = this.lastEntries;
        }
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.sessionTitle;
        int i4 = i2 + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LastTransactionsResponse copy$default(LastTransactionsResponse lastTransactionsResponse, String str, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 41;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 43;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                String str2 = lastTransactionsResponse.sessionTitle;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = lastTransactionsResponse.sessionTitle;
        }
        if ((i & 2) != 0) {
            int i6 = IsEnabledMessage + 15;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            list = lastTransactionsResponse.lastEntries;
        }
        return lastTransactionsResponse.copy(str, list);
    }
}
