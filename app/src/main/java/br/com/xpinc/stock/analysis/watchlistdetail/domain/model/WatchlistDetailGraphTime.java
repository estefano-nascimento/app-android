package br.com.xpinc.stock.analysis.watchlistdetail.domain.model;

import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000eJ\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010JX\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b#\u0010\u0010R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b$\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b%\u0010\u0010R\u001a\u0010\n\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010!\u001a\u0004\b&\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;", "", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "optionGraphTime", "", "initialTitle", "initialTitlePeriodicity", "initialFilter", "initialPeriodicityQuantity", "initialPeriodicity", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/watchlistdetail/domain/model/WatchlistDetailGraphTime;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/util/List;", "getOptionGraphTime", "Ljava/lang/String;", "getInitialTitle", "getInitialTitlePeriodicity", "getInitialFilter", "getInitialPeriodicityQuantity", "getInitialPeriodicity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistDetailGraphTime {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final List<SimpleVO> initialFilter;
    private final String initialPeriodicity;
    private final String initialPeriodicityQuantity;
    private final String initialTitle;
    private final String initialTitlePeriodicity;
    private final List<SimpleVO> optionGraphTime;

    /* JADX WARN: Multi-variable type inference failed */
    public WatchlistDetailGraphTime(List<? extends SimpleVO> list, String str, String str2, List<? extends SimpleVO> list2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.optionGraphTime = list;
        this.initialTitle = str;
        this.initialTitlePeriodicity = str2;
        this.initialFilter = list2;
        this.initialPeriodicityQuantity = str3;
        this.initialPeriodicity = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        List<SimpleVO> list = this.optionGraphTime;
        String str = this.initialTitle;
        String str2 = this.initialTitlePeriodicity;
        List<SimpleVO> list2 = this.initialFilter;
        String str3 = this.initialPeriodicityQuantity;
        String str4 = this.initialPeriodicity;
        StringBuilder sb = new StringBuilder("WatchlistDetailGraphTime(optionGraphTime=");
        sb.append(list);
        sb.append(", initialTitle=");
        sb.append(str);
        sb.append(", initialTitlePeriodicity=");
        sb.append(str2);
        sb.append(", initialFilter=");
        sb.append(list2);
        sb.append(", initialPeriodicityQuantity=");
        sb.append(str3);
        sb.append(", initialPeriodicity=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.optionGraphTime.hashCode() * 31) + this.initialTitle.hashCode()) * 31) + this.initialTitlePeriodicity.hashCode()) * 31) + this.initialFilter.hashCode()) * 31) + this.initialPeriodicityQuantity.hashCode()) * 31) + this.initialPeriodicity.hashCode();
        int i4 = ColorUtilsCompanion + 27;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<SimpleVO> getOptionGraphTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<SimpleVO> list = this.optionGraphTime;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final String getInitialTitlePeriodicity() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.initialTitlePeriodicity;
            int i4 = 25 / 0;
        } else {
            str = this.initialTitlePeriodicity;
        }
        int i5 = i2 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInitialTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.initialTitle;
        int i5 = i3 + 67;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInitialPeriodicityQuantity() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.initialPeriodicityQuantity;
            int i4 = 45 / 0;
        } else {
            str = this.initialPeriodicityQuantity;
        }
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getInitialPeriodicity() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.initialPeriodicity;
        if (i3 != 0) {
            int i4 = 82 / 0;
        }
        return str;
    }

    public final List<SimpleVO> getInitialFilter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<SimpleVO> list = this.initialFilter;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchlistDetailGraphTime)) {
            return false;
        }
        WatchlistDetailGraphTime watchlistDetailGraphTime = (WatchlistDetailGraphTime) other;
        if (!Intrinsics.areEqual(this.optionGraphTime, watchlistDetailGraphTime.optionGraphTime)) {
            int i3 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.initialTitle, watchlistDetailGraphTime.initialTitle)) {
            int i5 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.initialTitlePeriodicity, watchlistDetailGraphTime.initialTitlePeriodicity)) {
            int i7 = ColorUtilsCompanion + 85;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.initialFilter, watchlistDetailGraphTime.initialFilter) || !Intrinsics.areEqual(this.initialPeriodicityQuantity, watchlistDetailGraphTime.initialPeriodicityQuantity)) {
            return false;
        }
        if (Intrinsics.areEqual(this.initialPeriodicity, watchlistDetailGraphTime.initialPeriodicity)) {
            return true;
        }
        int i9 = IsEnabledMessage + 117;
        ColorUtilsCompanion = i9 % 128;
        if (i9 % 2 != 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    public final WatchlistDetailGraphTime copy(List<? extends SimpleVO> optionGraphTime, String initialTitle, String initialTitlePeriodicity, List<? extends SimpleVO> initialFilter, String initialPeriodicityQuantity, String initialPeriodicity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(optionGraphTime, "");
        Intrinsics.checkNotNullParameter(initialTitle, "");
        Intrinsics.checkNotNullParameter(initialTitlePeriodicity, "");
        Intrinsics.checkNotNullParameter(initialFilter, "");
        Intrinsics.checkNotNullParameter(initialPeriodicityQuantity, "");
        Intrinsics.checkNotNullParameter(initialPeriodicity, "");
        WatchlistDetailGraphTime watchlistDetailGraphTime = new WatchlistDetailGraphTime(optionGraphTime, initialTitle, initialTitlePeriodicity, initialFilter, initialPeriodicityQuantity, initialPeriodicity);
        int i2 = IsEnabledMessage + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlistDetailGraphTime;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.initialPeriodicity;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.initialPeriodicityQuantity;
        int i5 = i2 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<SimpleVO> component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<SimpleVO> list = this.initialFilter;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.initialTitlePeriodicity;
        int i5 = i3 + 59;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 48 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.initialTitle;
        int i5 = i3 + 67;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final List<SimpleVO> component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<SimpleVO> list = this.optionGraphTime;
        int i4 = i2 + 109;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistDetailGraphTime copy$default(WatchlistDetailGraphTime watchlistDetailGraphTime, List list, String str, String str2, List list2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                list = watchlistDetailGraphTime.optionGraphTime;
                int i4 = 47 / 0;
            } else {
                list = watchlistDetailGraphTime.optionGraphTime;
            }
        }
        List list3 = list;
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 101;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str5 = watchlistDetailGraphTime.initialTitle;
                obj2.hashCode();
                throw null;
            }
            str = watchlistDetailGraphTime.initialTitle;
        }
        String str6 = str;
        if ((i & 4) != 0) {
            str2 = watchlistDetailGraphTime.initialTitlePeriodicity;
        }
        String str7 = str2;
        if ((i & 8) != 0) {
            list2 = watchlistDetailGraphTime.initialFilter;
        }
        List list4 = list2;
        if ((i & 16) != 0) {
            int i6 = ColorUtilsCompanion + 99;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                String str8 = watchlistDetailGraphTime.initialPeriodicityQuantity;
                obj2.hashCode();
                throw null;
            }
            str3 = watchlistDetailGraphTime.initialPeriodicityQuantity;
        }
        String str9 = str3;
        if ((i & 32) != 0) {
            int i7 = ColorUtilsCompanion + 73;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str4 = watchlistDetailGraphTime.initialPeriodicity;
        }
        return watchlistDetailGraphTime.copy(list3, str6, str7, list4, str9, str4);
    }
}
