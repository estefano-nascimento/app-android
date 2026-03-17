package br.com.xpinc.stock.exchange.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/model/SymbolsSearch;", "Landroid/os/Parcelable;", "", "symbol", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/exchange/data/model/SymbolsSearch;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSymbol", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SymbolsSearch implements Parcelable {
    public static final Parcelable.Creator<SymbolsSearch> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String description;
    private final String symbol;

    public SymbolsSearch(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.symbol = str;
        this.description = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.symbol);
            dest.writeString(this.description);
            int i4 = 96 / 0;
        } else {
            dest.writeString(this.symbol);
            dest.writeString(this.description);
        }
        int i5 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("SymbolsSearch(symbol=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.symbol.hashCode() * 31) + this.description.hashCode();
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.symbol;
        if (i3 != 0) {
            int i4 = 54 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 109;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 123;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.stock.exchange.data.model.SymbolsSearch) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.stock.exchange.data.model.SymbolsSearch) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.symbol, r6.symbol) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r1 = r1 + 101;
        br.com.xpinc.stock.exchange.data.model.SymbolsSearch.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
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
            int r1 = br.com.xpinc.stock.exchange.data.model.SymbolsSearch.IsEnabledMessageCompanion
            int r2 = r1 + 35
            int r3 = r2 % 128
            br.com.xpinc.stock.exchange.data.model.SymbolsSearch.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L16
            r2 = 24
            int r2 = r2 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r1 = r1 + 101
            int r6 = r1 % 128
            br.com.xpinc.stock.exchange.data.model.SymbolsSearch.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r3
        L20:
            boolean r0 = r6 instanceof br.com.xpinc.stock.exchange.data.model.SymbolsSearch
            if (r0 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.stock.exchange.data.model.SymbolsSearch r6 = (br.com.xpinc.stock.exchange.data.model.SymbolsSearch) r6
            java.lang.String r0 = r5.symbol
            java.lang.String r1 = r6.symbol
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L32
            return r4
        L32:
            java.lang.String r0 = r5.description
            java.lang.String r6 = r6.description
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 != 0) goto L3d
            return r4
        L3d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.model.SymbolsSearch.equals(java.lang.Object):boolean");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SymbolsSearch> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SymbolsSearch[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 89;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SymbolsSearch[] symbolsSearchArrNewArray = newArray(i);
            int i5 = ColorUtilsCompanion + 89;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return symbolsSearchArrNewArray;
            }
            throw null;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SymbolsSearch[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 119;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            SymbolsSearch[] symbolsSearchArr = new SymbolsSearch[i];
            int i6 = i4 + 89;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 40 / 0;
            }
            return symbolsSearchArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ SymbolsSearch createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 21;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            SymbolsSearch symbolsSearchCreateFromParcel = createFromParcel(parcel);
            if (i3 == 0) {
                int i4 = 42 / 0;
            }
            return symbolsSearchCreateFromParcel;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SymbolsSearch createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SymbolsSearch symbolsSearch = new SymbolsSearch(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 93;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return symbolsSearch;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final SymbolsSearch copy(String symbol, String description) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(description, "");
        SymbolsSearch symbolsSearch = new SymbolsSearch(symbol, description);
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return symbolsSearch;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SymbolsSearch copy$default(SymbolsSearch symbolsSearch, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 7;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                String str3 = symbolsSearch.symbol;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            String str4 = symbolsSearch.symbol;
            int i5 = i3 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = str4;
        }
        if ((i & 2) != 0) {
            str2 = symbolsSearch.description;
        }
        SymbolsSearch symbolsSearchCopy = symbolsSearch.copy(str, str2);
        int i7 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return symbolsSearchCopy;
    }

    static {
        int i = FlutterError + 25;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
