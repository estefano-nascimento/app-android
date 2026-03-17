package br.com.xpinc.financecomponenents.recycler.home.model.transactions;

import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0019\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "lastTransactionsState", "", "header", "", "headerStringRes", "<init>", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;Ljava/lang/String;Ljava/lang/Integer;)V", "component1", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/lang/Integer;", "copy", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;Ljava/lang/String;Ljava/lang/Integer;)Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/LastTransactionsState;", "getLastTransactionsState", "Ljava/lang/String;", "getHeader", "Ljava/lang/Integer;", "getHeaderStringRes"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LastTransactionsSection implements IHomeSection {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String header;
    private final Integer headerStringRes;
    private final LastTransactionsState lastTransactionsState;

    public LastTransactionsSection(LastTransactionsState lastTransactionsState, String str, Integer num) {
        Intrinsics.checkNotNullParameter(lastTransactionsState, "");
        this.lastTransactionsState = lastTransactionsState;
        this.header = str;
        this.headerStringRes = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ LastTransactionsSection(LastTransactionsState lastTransactionsState, String str, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 77;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 65;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 83;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 2 % 2;
            }
            num = null;
        }
        this(lastTransactionsState, str, num);
    }

    public final String toString() {
        int i = 2 % 2;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        String str = this.header;
        Integer num = this.headerStringRes;
        StringBuilder sb = new StringBuilder("LastTransactionsSection(lastTransactionsState=");
        sb.append(lastTransactionsState);
        sb.append(", header=");
        sb.append(str);
        sb.append(", headerStringRes=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.lastTransactionsState.hashCode();
        String str = this.header;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        Integer num = this.headerStringRes;
        if (num != null) {
            iHashCode = num.hashCode();
            int i2 = FlutterError + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 3;
            }
        } else {
            iHashCode = 0;
        }
        int i4 = (((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode;
        int i5 = FlutterError + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return i4;
    }

    public final LastTransactionsState getLastTransactionsState() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        int i5 = i2 + 59;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return lastTransactionsState;
    }

    public final Integer getHeaderStringRes() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headerStringRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.header;
        int i4 = i3 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof LastTransactionsSection)) {
            return false;
        }
        LastTransactionsSection lastTransactionsSection = (LastTransactionsSection) other;
        if (!Intrinsics.areEqual(this.lastTransactionsState, lastTransactionsSection.lastTransactionsState)) {
            int i4 = FlutterError + 51;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.header, lastTransactionsSection.header)) {
            int i6 = FlutterError + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.headerStringRes, lastTransactionsSection.headerStringRes)) {
            return false;
        }
        int i8 = ColorUtils + 57;
        FlutterError = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 35 / 0;
        }
        return true;
    }

    public final LastTransactionsSection copy(LastTransactionsState lastTransactionsState, String header, Integer headerStringRes) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(lastTransactionsState, "");
        LastTransactionsSection lastTransactionsSection = new LastTransactionsSection(lastTransactionsState, header, headerStringRes);
        int i2 = ColorUtils + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return lastTransactionsSection;
    }

    public final Integer component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.headerStringRes;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.header;
        int i5 = i2 + 39;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LastTransactionsState component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LastTransactionsState lastTransactionsState = this.lastTransactionsState;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return lastTransactionsState;
    }

    public static /* synthetic */ LastTransactionsSection copy$default(LastTransactionsSection lastTransactionsSection, LastTransactionsState lastTransactionsState, String str, Integer num, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 61;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                LastTransactionsState lastTransactionsState2 = lastTransactionsSection.lastTransactionsState;
                throw null;
            }
            lastTransactionsState = lastTransactionsSection.lastTransactionsState;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 17;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str = lastTransactionsSection.header;
        }
        if ((i & 4) != 0) {
            num = lastTransactionsSection.headerStringRes;
        }
        return lastTransactionsSection.copy(lastTransactionsState, str, num);
    }
}
