package br.com.xpinc.stock.analysis.watchlist.create.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateRequest;", "", "", "name", "description", "", "symbols", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getDescription", "Ljava/util/List;", "getSymbols"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistCreateRequest {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String description;
    private final String name;
    private final List<String> symbols;

    public WatchlistCreateRequest(@Json(name = "name") String str, @Json(name = "description") String str2, @Json(name = "symbols") List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.name = str;
        this.description = str2;
        this.symbols = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.description;
        List<String> list = this.symbols;
        StringBuilder sb = new StringBuilder("WatchlistCreateRequest(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.name.hashCode();
        return i3 == 0 ? (((iHashCode % 49) - this.description.hashCode()) << 66) << this.symbols.hashCode() : (((iHashCode * 31) + this.description.hashCode()) * 31) + this.symbols.hashCode();
    }

    public final List<String> getSymbols() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.symbols;
        int i4 = i3 + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return list;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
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
        if (!(other instanceof WatchlistCreateRequest)) {
            return false;
        }
        WatchlistCreateRequest watchlistCreateRequest = (WatchlistCreateRequest) other;
        if (!Intrinsics.areEqual(this.name, watchlistCreateRequest.name)) {
            int i2 = FlutterError + 57;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, watchlistCreateRequest.description)) {
            return Intrinsics.areEqual(this.symbols, watchlistCreateRequest.symbols);
        }
        int i4 = FlutterError + 113;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }

    public final WatchlistCreateRequest copy(@Json(name = "name") String name, @Json(name = "description") String description, @Json(name = "symbols") List<String> symbols) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        WatchlistCreateRequest watchlistCreateRequest = new WatchlistCreateRequest(name, description, symbols);
        int i2 = FlutterError + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return watchlistCreateRequest;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbols;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistCreateRequest copy$default(WatchlistCreateRequest watchlistCreateRequest, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 19;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str = watchlistCreateRequest.name;
        }
        if ((i & 2) != 0) {
            str2 = watchlistCreateRequest.description;
            int i5 = ColorUtils + 17;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            list = watchlistCreateRequest.symbols;
        }
        return watchlistCreateRequest.copy(str, str2, list);
    }
}
