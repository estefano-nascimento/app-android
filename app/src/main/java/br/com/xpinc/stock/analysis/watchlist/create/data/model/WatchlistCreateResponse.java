package br.com.xpinc.stock.analysis.watchlist.create.data.model;

import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0001\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JH\u0010\u0019\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010\b\u001a\u00020\u00072\u000e\b\u0003\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0013R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0016R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b(\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateResponse;", "", "", "id", "", "name", "description", "", "autoCreate", "", "symbols", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "toDomain", "()Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "()Z", "component5", "()Ljava/util/List;", "copy", "(ILjava/lang/String;Ljava/lang/String;ZLjava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/WatchlistCreateResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getId", "Ljava/lang/String;", "getName", "getDescription", "Z", "getAutoCreate", "Ljava/util/List;", "getSymbols"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistCreateResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean autoCreate;
    private final String description;
    private final int id;
    private final String name;
    private final List<String> symbols;

    public WatchlistCreateResponse(@Json(name = "id") int i, @Json(name = "name") String str, @Json(name = "value") String str2, @Json(name = "autoCreate") boolean z, @Json(name = "symbols") List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = i;
        this.name = str;
        this.description = str2;
        this.autoCreate = z;
        this.symbols = list;
    }

    public final Watchlist toDomain() {
        int i = 2 % 2;
        Watchlist watchlist = new Watchlist(this.id, "", this.name, this.description, this.symbols, this.autoCreate);
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return watchlist;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.name;
        String str2 = this.description;
        boolean z = this.autoCreate;
        List<String> list = this.symbols;
        StringBuilder sb = new StringBuilder("WatchlistCreateResponse(id=");
        sb.append(i2);
        sb.append(", name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", autoCreate=");
        sb.append(z);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.id * 31) + this.name.hashCode()) * 31) + this.description.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.autoCreate)) * 31) + this.symbols.hashCode();
        int i4 = IsEnabledMessageCompanion + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<String> getSymbols() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        List<String> list = this.symbols;
        int i4 = i3 + 87;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 47;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 57;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 60 / 0;
        }
        return str;
    }

    public final boolean getAutoCreate() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.autoCreate;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchlistCreateResponse)) {
            int i4 = i2 + 93;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i2 + 65;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        WatchlistCreateResponse watchlistCreateResponse = (WatchlistCreateResponse) other;
        if (this.id != watchlistCreateResponse.id || !Intrinsics.areEqual(this.name, watchlistCreateResponse.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, watchlistCreateResponse.description)) {
            int i8 = IsEnabledMessageCompanion + 49;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.autoCreate != watchlistCreateResponse.autoCreate) {
            return false;
        }
        if (Intrinsics.areEqual(this.symbols, watchlistCreateResponse.symbols)) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 77;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final WatchlistCreateResponse copy(@Json(name = "id") int id, @Json(name = "name") String name, @Json(name = "value") String description, @Json(name = "autoCreate") boolean autoCreate, @Json(name = "symbols") List<String> symbols) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        WatchlistCreateResponse watchlistCreateResponse = new WatchlistCreateResponse(id, name, description, autoCreate, symbols);
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return watchlistCreateResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<String> component5() {
        List<String> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            list = this.symbols;
            int i4 = 35 / 0;
        } else {
            list = this.symbols;
        }
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.autoCreate;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 != 0) {
            int i4 = 40 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.id;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WatchlistCreateResponse copy$default(WatchlistCreateResponse watchlistCreateResponse, int i, String str, String str2, boolean z, List list, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 69;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            i = watchlistCreateResponse.id;
        }
        int i6 = i;
        if ((i2 & 2) != 0) {
            str = watchlistCreateResponse.name;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = watchlistCreateResponse.description;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            z = watchlistCreateResponse.autoCreate;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            int i7 = IsEnabledMessageCompanion + 33;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            list = watchlistCreateResponse.symbols;
            if (i8 == 0) {
                int i9 = 5 / 0;
            }
        }
        return watchlistCreateResponse.copy(i6, str3, str4, z2, list);
    }
}
