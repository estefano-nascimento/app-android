package br.com.xpinc.stock.exchange.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ0\u0010\u000b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookResponse;", "", "", "Lbr/com/xpinc/stock/exchange/model/BookItem;", "bids", "asks", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "component1", "()Ljava/util/List;", "component2", "copy", "(Ljava/util/List;Ljava/util/List;)Lbr/com/xpinc/stock/exchange/model/BookResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getBids", "getAsks"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BookResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<BookItem> asks;
    private final List<BookItem> bids;

    public BookResponse(List<BookItem> list, List<BookItem> list2) {
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.bids = list;
        this.asks = list2;
    }

    public final String toString() {
        int i = 2 % 2;
        List<BookItem> list = this.bids;
        List<BookItem> list2 = this.asks;
        StringBuilder sb = new StringBuilder("BookResponse(bids=");
        sb.append(list);
        sb.append(", asks=");
        sb.append(list2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.bids.hashCode() * 31) + this.asks.hashCode();
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<BookItem> getBids() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.bids;
        }
        throw null;
    }

    public final List<BookItem> getAsks() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<BookItem> list = this.asks;
        int i5 = i3 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 109;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof BookResponse)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.bids, ((BookResponse) other).bids) || (!Intrinsics.areEqual(this.asks, r6.asks))) {
            return false;
        }
        int i7 = IsEnabledMessage + 95;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final BookResponse copy(List<BookItem> bids, List<BookItem> asks) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bids, "");
        Intrinsics.checkNotNullParameter(asks, "");
        BookResponse bookResponse = new BookResponse(bids, asks);
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return bookResponse;
    }

    public final List<BookItem> component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<BookItem> list = this.asks;
        int i4 = i3 + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return list;
    }

    public final List<BookItem> component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<BookItem> list = this.bids;
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BookResponse copy$default(BookResponse bookResponse, List list, List list2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            list = bookResponse.bids;
            int i3 = IsEnabledMessage + 25;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            list2 = bookResponse.asks;
        }
        BookResponse bookResponseCopy = bookResponse.copy(list, list2);
        int i5 = IsEnabledMessage + 47;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 6 / 0;
        }
        return bookResponseCopy;
    }
}
