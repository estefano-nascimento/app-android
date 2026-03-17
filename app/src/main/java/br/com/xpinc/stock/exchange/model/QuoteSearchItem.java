package br.com.xpinc.stock.exchange.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ&\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "", "name", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteSearchItem {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String name;

    public QuoteSearchItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.name = str;
        this.description = str2;
    }

    public final boolean equals(Object other) {
        Class<?> cls;
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i2 = IsEnabledMessage + 3;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            cls = other.getClass();
            int i4 = IsEnabledMessageCompanion + 95;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls2, cls)) {
            Intrinsics.checkNotNull(other, "");
            return Intrinsics.areEqual(this.name, ((QuoteSearchItem) other).name);
        }
        int i6 = IsEnabledMessage + 73;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("QuoteSearchItem(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 29 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.name.hashCode();
        String str = this.description;
        if (str == null) {
            int i4 = IsEnabledMessageCompanion + 25;
            IsEnabledMessage = i4 % 128;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final QuoteSearchItem copy(String name, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        QuoteSearchItem quoteSearchItem = new QuoteSearchItem(name, description);
        int i2 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
        return quoteSearchItem;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ QuoteSearchItem copy$default(QuoteSearchItem quoteSearchItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 37;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = quoteSearchItem.name;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 113;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = quoteSearchItem.description;
                throw null;
            }
            str2 = quoteSearchItem.description;
        }
        return quoteSearchItem.copy(str, str2);
    }
}
