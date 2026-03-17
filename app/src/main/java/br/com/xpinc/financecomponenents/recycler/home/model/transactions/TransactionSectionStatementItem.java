package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b#\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/ITransactionSectionItem;", "", "description", "value", "date", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "entryType", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "getValue", "getDate", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "getEntryType", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransactionSectionStatementItem implements ITransactionSectionItem {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String date;
    private final String description;
    private final TransactionStatementEntryType entryType;
    private final String id;
    private final String value;

    public TransactionSectionStatementItem(String str, String str2, String str3, TransactionStatementEntryType transactionStatementEntryType, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(transactionStatementEntryType, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.description = str;
        this.value = str2;
        this.date = str3;
        this.entryType = transactionStatementEntryType;
        this.id = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TransactionSectionStatementItem(String str, String str2, String str3, TransactionStatementEntryType transactionStatementEntryType, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 16) != 0) {
            int i2 = ColorUtils + 19;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str4 = UUID.randomUUID().toString();
            int i4 = ColorUtils + 37;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this(str, str2, str3, transactionStatementEntryType, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        String str2 = this.value;
        String str3 = this.date;
        TransactionStatementEntryType transactionStatementEntryType = this.entryType;
        String str4 = this.id;
        StringBuilder sb = new StringBuilder("TransactionSectionStatementItem(description=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(str3);
        sb.append(", entryType=");
        sb.append(transactionStatementEntryType);
        sb.append(", id=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.description.hashCode() * 31) + this.value.hashCode()) * 31) + this.date.hashCode()) * 31) + this.entryType.hashCode()) * 31) + this.id.hashCode();
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final TransactionStatementEntryType getEntryType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        TransactionStatementEntryType transactionStatementEntryType = this.entryType;
        int i5 = i3 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return transactionStatementEntryType;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 55;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.date;
        int i5 = i2 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransactionSectionStatementItem)) {
            return false;
        }
        TransactionSectionStatementItem transactionSectionStatementItem = (TransactionSectionStatementItem) other;
        if (!Intrinsics.areEqual(this.description, transactionSectionStatementItem.description)) {
            int i4 = ColorUtils + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.value, transactionSectionStatementItem.value) || !Intrinsics.areEqual(this.date, transactionSectionStatementItem.date) || this.entryType != transactionSectionStatementItem.entryType) {
            return false;
        }
        if (Intrinsics.areEqual(this.id, transactionSectionStatementItem.id)) {
            return true;
        }
        int i6 = IsEnabledMessage + 111;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final TransactionSectionStatementItem copy(String description, String value, String date, TransactionStatementEntryType entryType, String id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(date, "");
        Intrinsics.checkNotNullParameter(entryType, "");
        Intrinsics.checkNotNullParameter(id, "");
        TransactionSectionStatementItem transactionSectionStatementItem = new TransactionSectionStatementItem(description, value, date, entryType, id);
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return transactionSectionStatementItem;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 78 / 0;
        }
        return str;
    }

    public final TransactionStatementEntryType component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 1;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        TransactionStatementEntryType transactionStatementEntryType = this.entryType;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return transactionStatementEntryType;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.date;
        int i4 = i2 + 87;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 113;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 40 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ TransactionSectionStatementItem copy$default(TransactionSectionStatementItem transactionSectionStatementItem, String str, String str2, String str3, TransactionStatementEntryType transactionStatementEntryType, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 57;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = transactionSectionStatementItem.description;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i5 = i3 + 33;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            str2 = transactionSectionStatementItem.value;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = transactionSectionStatementItem.date;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            transactionStatementEntryType = transactionSectionStatementItem.entryType;
        }
        TransactionStatementEntryType transactionStatementEntryType2 = transactionStatementEntryType;
        if ((i & 16) != 0) {
            str4 = transactionSectionStatementItem.id;
        }
        return transactionSectionStatementItem.copy(str5, str6, str7, transactionStatementEntryType2, str4);
    }
}
