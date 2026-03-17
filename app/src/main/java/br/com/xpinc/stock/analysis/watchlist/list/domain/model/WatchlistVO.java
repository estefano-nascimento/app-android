package br.com.xpinc.stock.analysis.watchlist.list.domain.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018Jl\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00072\b\b\u0002\u0010\r\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0011R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0016\"\u0004\b+\u0010,R\"\u0010\n\u001a\u00020\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u00100R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010)\u001a\u0004\b1\u0010\u0016R\u001a\u0010\r\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b2\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "", "", "id", "title", "name", "value", "", "symbols", "", "selected", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/ExchangeItemVO;", "exchanges", "autoCreate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Z", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZLjava/util/List;Z)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getName", "getValue", "Ljava/util/List;", "getSymbols", "setSymbols", "(Ljava/util/List;)V", "Z", "getSelected", "setSelected", "(Z)V", "getExchanges", "getAutoCreate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean autoCreate;
    private final List<ExchangeItemVO> exchanges;
    private final String id;
    private final String name;
    private boolean selected;
    private List<String> symbols;
    private final String title;
    private final String value;

    public WatchlistVO(String str, String str2, String str3, String str4, List<String> list, boolean z, List<ExchangeItemVO> list2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.id = str;
        this.title = str2;
        this.name = str3;
        this.value = str4;
        this.symbols = list;
        this.selected = z;
        this.exchanges = list2;
        this.autoCreate = z2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistVO(String str, String str2, String str3, String str4, List list, boolean z, List list2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z3;
        boolean z4;
        if ((i & 32) != 0) {
            int i2 = IsEnabledMessageCompanion + 91;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z3 = false;
        } else {
            z3 = z;
        }
        if ((i & 128) != 0) {
            int i8 = ColorUtils + 1;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            z4 = false;
        } else {
            z4 = z2;
        }
        this(str, str2, str3, str4, list, z3, list2, z4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.name;
        String str4 = this.value;
        List<String> list = this.symbols;
        boolean z = this.selected;
        List<ExchangeItemVO> list2 = this.exchanges;
        boolean z2 = this.autoCreate;
        StringBuilder sb = new StringBuilder("WatchlistVO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", name=");
        sb.append(str3);
        sb.append(", value=");
        sb.append(str4);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(", selected=");
        sb.append(z);
        sb.append(", exchanges=");
        sb.append(list2);
        sb.append(", autoCreate=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final void setSymbols(List<String> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        this.symbols = list;
        int i4 = ColorUtils + 85;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.selected = z;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + this.symbols.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.selected)) * 31) + this.exchanges.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.autoCreate);
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 87 / 0;
        }
        return iHashCode;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> getSymbols() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 13;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getSelected() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            z = this.selected;
            int i4 = 23 / 0;
        } else {
            z = this.selected;
        }
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 123;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.id;
            int i4 = 9 / 0;
        } else {
            str = this.id;
        }
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final List<ExchangeItemVO> getExchanges() {
        List<ExchangeItemVO> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.exchanges;
            int i4 = 0 / 0;
        } else {
            list = this.exchanges;
        }
        int i5 = i2 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getAutoCreate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.autoCreate;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchlistVO)) {
            return false;
        }
        WatchlistVO watchlistVO = (WatchlistVO) other;
        if (!Intrinsics.areEqual(this.id, watchlistVO.id) || !Intrinsics.areEqual(this.title, watchlistVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, watchlistVO.name)) {
            int i2 = IsEnabledMessageCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 60 / 0;
            }
            return false;
        }
        if (!Intrinsics.areEqual(this.value, watchlistVO.value)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.symbols, watchlistVO.symbols)) {
            int i4 = ColorUtils + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.selected != watchlistVO.selected || !Intrinsics.areEqual(this.exchanges, watchlistVO.exchanges) || this.autoCreate != watchlistVO.autoCreate) {
            return false;
        }
        int i6 = ColorUtils + 31;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final WatchlistVO copy(String id, String title, String name, String value, List<String> symbols, boolean selected, List<ExchangeItemVO> exchanges, boolean autoCreate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        Intrinsics.checkNotNullParameter(exchanges, "");
        WatchlistVO watchlistVO = new WatchlistVO(id, title, name, value, symbols, selected, exchanges, autoCreate);
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistVO;
        }
        throw null;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.autoCreate;
        int i5 = i3 + 7;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<ExchangeItemVO> component7() {
        List<ExchangeItemVO> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            list = this.exchanges;
            int i4 = 27 / 0;
        } else {
            list = this.exchanges;
        }
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 40 / 0;
        }
        return list;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.selected;
        }
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 77;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 89;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 56 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 103;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 17 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistVO copy$default(WatchlistVO watchlistVO, String str, String str2, String str3, String str4, List list, boolean z, List list2, boolean z2, int i, Object obj) {
        String str5;
        String str6;
        List list3;
        List list4;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String str7 = (i & 1) != 0 ? watchlistVO.id : str;
        String str8 = (i & 2) != 0 ? watchlistVO.title : str2;
        if ((i & 4) != 0) {
            int i6 = i3 + 121;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str5 = watchlistVO.name;
        } else {
            str5 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = i3 + 1;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                String str9 = watchlistVO.value;
                throw null;
            }
            str6 = watchlistVO.value;
        } else {
            str6 = str4;
        }
        if ((i & 16) != 0) {
            list3 = watchlistVO.symbols;
            int i9 = i3 + 65;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
        } else {
            list3 = list;
        }
        boolean z3 = (i & 32) != 0 ? watchlistVO.selected : z;
        if ((i & 64) != 0) {
            int i11 = ColorUtils;
            int i12 = i11 + 41;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            list4 = watchlistVO.exchanges;
            int i14 = i11 + 43;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            list4 = list2;
        }
        return watchlistVO.copy(str7, str8, str5, str6, list3, z3, list4, (i & 128) != 0 ? watchlistVO.autoCreate : z2);
    }
}
