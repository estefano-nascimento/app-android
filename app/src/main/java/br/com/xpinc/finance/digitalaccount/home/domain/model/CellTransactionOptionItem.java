package br.com.xpinc.finance.digitalaccount.home.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000fJ\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b \u0010\f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/CellTransactionOptionItem;", "", "", "title", "value", "", "icon", "deeplink", "analyticTag", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/CellTransactionOptionItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getValue", "I", "getIcon", "getDeeplink", "getAnalyticTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CellTransactionOptionItem {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String analyticTag;
    private final String deeplink;
    private final int icon;
    private final String title;
    private final String value;

    public CellTransactionOptionItem(String str, String str2, int i, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.value = str2;
        this.icon = i;
        this.deeplink = str3;
        this.analyticTag = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        int i2 = this.icon;
        String str3 = this.deeplink;
        String str4 = this.analyticTag;
        StringBuilder sb = new StringBuilder("CellTransactionOptionItem(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", deeplink=");
        sb.append(str3);
        sb.append(", analyticTag=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.title.hashCode() * 31) + this.value.hashCode()) * 31) + this.icon) * 31) + this.deeplink.hashCode()) * 31) + this.analyticTag.hashCode();
        int i4 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 3 / 0;
        }
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 43;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.deeplink;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAnalyticTag() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.analyticTag;
        int i5 = i3 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 67;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof CellTransactionOptionItem)) {
            return false;
        }
        CellTransactionOptionItem cellTransactionOptionItem = (CellTransactionOptionItem) other;
        if (Intrinsics.areEqual(this.title, cellTransactionOptionItem.title)) {
            if (!Intrinsics.areEqual(this.value, cellTransactionOptionItem.value)) {
                int i4 = IsEnabledMessageCompanion + 53;
                int i5 = i4 % 128;
                IsEnabledMessage = i5;
                int i6 = i4 % 2;
                int i7 = i5 + 45;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    return false;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (this.icon != cellTransactionOptionItem.icon) {
                int i8 = IsEnabledMessageCompanion + 65;
                IsEnabledMessage = i8 % 128;
                return i8 % 2 == 0;
            }
            if (!Intrinsics.areEqual(this.deeplink, cellTransactionOptionItem.deeplink)) {
                int i9 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return false;
            }
            if (!(!Intrinsics.areEqual(this.analyticTag, cellTransactionOptionItem.analyticTag))) {
                return true;
            }
            int i11 = IsEnabledMessageCompanion + 93;
            int i12 = i11 % 128;
            IsEnabledMessage = i12;
            int i13 = i11 % 2;
            int i14 = i12 + 11;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        }
        return false;
    }

    public final CellTransactionOptionItem copy(String title, String value, int icon, String deeplink, String analyticTag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(deeplink, "");
        Intrinsics.checkNotNullParameter(analyticTag, "");
        CellTransactionOptionItem cellTransactionOptionItem = new CellTransactionOptionItem(title, value, icon, deeplink, analyticTag);
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return cellTransactionOptionItem;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticTag;
        int i5 = i2 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.deeplink;
        int i4 = i2 + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 != 0) {
            int i5 = 25 / 0;
        }
        return i4;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 21;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return str;
    }

    public static /* synthetic */ CellTransactionOptionItem copy$default(CellTransactionOptionItem cellTransactionOptionItem, String str, String str2, int i, String str3, String str4, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage;
        int i5 = i4 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            str = cellTransactionOptionItem.title;
        }
        String str5 = str;
        if ((i2 & 2) != 0) {
            str2 = cellTransactionOptionItem.value;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            i = cellTransactionOptionItem.icon;
        }
        int i7 = i;
        if ((i2 & 8) != 0) {
            int i8 = i4 + 71;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            str3 = cellTransactionOptionItem.deeplink;
        }
        String str7 = str3;
        if ((i2 & 16) != 0) {
            int i10 = i4 + 47;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            str4 = cellTransactionOptionItem.analyticTag;
        }
        return cellTransactionOptionItem.copy(str5, str6, i7, str7, str4);
    }
}
