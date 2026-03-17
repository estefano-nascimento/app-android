package br.com.xpinc.stock.analysis.watchlist.create.data.model;

import com.squareup.moshi.Json;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ4\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/CreateWatchlistRequest;", "", "", "name", "description", "", "symbols", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/model/CreateWatchlistRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getDescription", "Ljava/util/List;", "getSymbols"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CreateWatchlistRequest {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String description;
    private final String name;
    private final List<String> symbols;

    public CreateWatchlistRequest(@Json(name = "name") String str, @Json(name = "description") String str2, @Json(name = "symbols") List<String> list) {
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
        StringBuilder sb = new StringBuilder("CreateWatchlistRequest(name=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 73;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 90 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.description.hashCode()) * 31) + this.symbols.hashCode();
        int i4 = FlutterError + 103;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final List<String> getSymbols() {
        List<String> list;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            list = this.symbols;
            int i4 = 76 / 0;
        } else {
            list = this.symbols;
        }
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return list;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 21;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 25 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r1 = r1 + 103;
        br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
    
        r6 = br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils + 31;
        br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0044, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.symbols, r6.symbols) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        r6 = br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils + 19;
        br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.FlutterError = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.FlutterError
            int r2 = r1 + 101
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L16
            r2 = 8
            int r2 = r2 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r2 = r6 instanceof br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest
            if (r2 != 0) goto L25
            int r1 = r1 + 103
            int r6 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils = r6
            int r1 = r1 % r0
            return r4
        L25:
            br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest r6 = (br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest) r6
            java.lang.String r1 = r5.name
            java.lang.String r2 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L51
            java.lang.String r1 = r5.description
            java.lang.String r2 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L45
            int r6 = br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils
            int r6 = r6 + 31
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.FlutterError = r1
            int r6 = r6 % r0
            return r4
        L45:
            java.util.List<java.lang.String> r0 = r5.symbols
            java.util.List<java.lang.String> r6 = r6.symbols
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L50
            return r4
        L50:
            return r3
        L51:
            int r6 = br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.ColorUtils
            int r6 = r6 + 19
            int r1 = r6 % 128
            br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.FlutterError = r1
            int r6 = r6 % r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.data.model.CreateWatchlistRequest.equals(java.lang.Object):boolean");
    }

    public final CreateWatchlistRequest copy(@Json(name = "name") String name, @Json(name = "description") String description, @Json(name = "symbols") List<String> symbols) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        CreateWatchlistRequest createWatchlistRequest = new CreateWatchlistRequest(name, description, symbols);
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return createWatchlistRequest;
    }

    public final List<String> component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        List<String> list = this.symbols;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CreateWatchlistRequest copy$default(CreateWatchlistRequest createWatchlistRequest, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 47;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                str = createWatchlistRequest.name;
                int i4 = 17 / 0;
            } else {
                str = createWatchlistRequest.name;
            }
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError;
            int i6 = i5 + 17;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            String str3 = createWatchlistRequest.description;
            int i8 = i5 + 113;
            ColorUtils = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 2 / 3;
            }
            str2 = str3;
        }
        if ((i & 4) != 0) {
            list = createWatchlistRequest.symbols;
            int i10 = ColorUtils + 107;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        return createWatchlistRequest.copy(str, str2, list);
    }
}
