package br.com.xpinc.finance.digitalaccount.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/model/TransactionEntryResponse;", "", "", "description", "date", "value", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "entryType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;)Lbr/com/xpinc/finance/digitalaccount/service/model/TransactionEntryResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getDate", "getValue", "Lbr/com/xpinc/finance/digitalaccount/service/model/LastTransactionsEntryType;", "getEntryType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionEntryResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String date;
    private final String description;
    private final LastTransactionsEntryType entryType;
    private final String value;

    public TransactionEntryResponse(String str, String str2, String str3, LastTransactionsEntryType lastTransactionsEntryType) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(lastTransactionsEntryType, "");
        this.description = str;
        this.date = str2;
        this.value = str3;
        this.entryType = lastTransactionsEntryType;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.date;
        String str3 = this.value;
        LastTransactionsEntryType lastTransactionsEntryType = this.entryType;
        StringBuilder sb = new StringBuilder("TransactionEntryResponse(description=");
        sb.append(str);
        sb.append(", date=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", entryType=");
        sb.append(lastTransactionsEntryType);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.description.hashCode() * 31) + this.date.hashCode()) * 31) + this.value.hashCode()) * 31) + this.entryType.hashCode();
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LastTransactionsEntryType getEntryType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsEntryType lastTransactionsEntryType = this.entryType;
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
        return lastTransactionsEntryType;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 25;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.date;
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
        if (!(other instanceof TransactionEntryResponse)) {
            int i2 = IsEnabledMessage + 99;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        TransactionEntryResponse transactionEntryResponse = (TransactionEntryResponse) other;
        if (!Intrinsics.areEqual(this.description, transactionEntryResponse.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.date, transactionEntryResponse.date)) {
            int i3 = ColorUtils + 53;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.value, transactionEntryResponse.value)) {
            if (this.entryType == transactionEntryResponse.entryType) {
                return true;
            }
            int i5 = IsEnabledMessage + 41;
            ColorUtils = i5 % 128;
            return i5 % 2 != 0;
        }
        int i6 = IsEnabledMessage + 9;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final TransactionEntryResponse copy(String description, String date, String value, LastTransactionsEntryType entryType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(entryType, "");
        TransactionEntryResponse transactionEntryResponse = new TransactionEntryResponse(description, date, value, entryType);
        int i2 = ColorUtils + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return transactionEntryResponse;
    }

    public final LastTransactionsEntryType component4() {
        LastTransactionsEntryType lastTransactionsEntryType;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            lastTransactionsEntryType = this.entryType;
            int i4 = 86 / 0;
        } else {
            lastTransactionsEntryType = this.entryType;
        }
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
        return lastTransactionsEntryType;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 45;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public static /* synthetic */ TransactionEntryResponse copy$default(TransactionEntryResponse transactionEntryResponse, String str, String str2, String str3, LastTransactionsEntryType lastTransactionsEntryType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = transactionEntryResponse.description;
        }
        if ((i & 2) != 0) {
            str2 = transactionEntryResponse.date;
        }
        if ((i & 4) != 0) {
            str3 = transactionEntryResponse.value;
        }
        if ((i & 8) != 0) {
            lastTransactionsEntryType = transactionEntryResponse.entryType;
        }
        TransactionEntryResponse transactionEntryResponseCopy = transactionEntryResponse.copy(str, str2, str3, lastTransactionsEntryType);
        int i5 = ColorUtils + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return transactionEntryResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
