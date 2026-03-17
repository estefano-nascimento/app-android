package br.com.xpinc.stock.exchange.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JR\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u000fJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u0011J\u001d\u0010%\u001a\u00020$2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0002¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0011R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "Landroid/os/Parcelable;", "", "id", "", "title", "name", "value", "", "symbols", "", "autoCreate", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "()Ljava/util/List;", "component6", "()Z", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "describeContents", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getId", "Ljava/lang/String;", "getTitle", "getName", "getValue", "Ljava/util/List;", "getSymbols", "Z", "getAutoCreate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Watchlist implements Parcelable {
    public static final Parcelable.Creator<Watchlist> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final boolean autoCreate;
    private final int id;
    private final String name;
    private final List<String> symbols;
    private final String title;
    private final String value;

    public Watchlist(int i, String str, String str2, String str3, List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.id = i;
        this.title = str;
        this.name = str2;
        this.value = str3;
        this.symbols = list;
        this.autoCreate = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeInt(this.id);
        dest.writeString(this.title);
        dest.writeString(this.name);
        dest.writeString(this.value);
        dest.writeStringList(this.symbols);
        dest.writeInt(this.autoCreate ? 1 : 0);
        int i4 = ColorUtilsCompanion + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.id;
        String str = this.title;
        String str2 = this.name;
        String str3 = this.value;
        List<String> list = this.symbols;
        boolean z = this.autoCreate;
        StringBuilder sb = new StringBuilder("Watchlist(id=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", value=");
        sb.append(str3);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(", autoCreate=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 45;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((this.id * 31) + this.title.hashCode()) * 31) + this.name.hashCode()) * 31) + this.value.hashCode()) * 31) + this.symbols.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.autoCreate);
        int i4 = ColorUtilsCompanion + 27;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<String> getSymbols() {
        List<String> list;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.symbols;
            int i4 = 23 / 0;
        } else {
            list = this.symbols;
        }
        int i5 = i2 + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getId() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 63;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            i = this.id;
            int i5 = 82 / 0;
        } else {
            i = this.id;
        }
        int i6 = i4 + 61;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i;
        }
        throw null;
    }

    public final boolean getAutoCreate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.autoCreate;
        int i5 = i3 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Watchlist)) {
            int i2 = ColorUtilsCompanion + 71;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        Watchlist watchlist = (Watchlist) other;
        if (this.id != watchlist.id) {
            int i3 = ColorUtilsCompanion + 35;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.title, watchlist.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.name, watchlist.name)) {
            int i4 = FlutterError + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.value, watchlist.value)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.symbols, watchlist.symbols)) {
            int i6 = ColorUtilsCompanion + 27;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.autoCreate != watchlist.autoCreate) {
            return false;
        }
        int i8 = FlutterError + 97;
        ColorUtilsCompanion = i8 % 128;
        if (i8 % 2 != 0) {
            return true;
        }
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 107;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Watchlist copy(int id, String title, String name, String value, List<String> symbols, boolean autoCreate) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        Watchlist watchlist = new Watchlist(id, title, name, value, symbols, autoCreate);
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return watchlist;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.autoCreate;
        if (i3 == 0) {
            int i4 = 88 / 0;
        }
        return z;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        List<String> list = this.symbols;
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 11 / 0;
        }
        return list;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Watchlist> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Watchlist[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 69;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Watchlist[] watchlistArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return watchlistArrFlutterError;
        }

        private static Watchlist[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 17;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            Watchlist[] watchlistArr = new Watchlist[i];
            int i6 = i4 + 91;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 93 / 0;
            }
            return watchlistArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Watchlist createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Watchlist watchlistIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 45;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return watchlistIsEnabledMessageCompanion;
            }
            throw null;
        }

        private static Watchlist IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            int i2 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                int i3 = FlutterError + 119;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                z = true;
            } else {
                int i5 = FlutterError + 21;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 2;
                }
                z = false;
            }
            return new Watchlist(i2, string, string2, string3, arrayListCreateStringArrayList, z);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 5;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.value;
        int i4 = i2 + 97;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.name;
            int i4 = 12 / 0;
        } else {
            str = this.name;
        }
        int i5 = i3 + 65;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 49;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Watchlist copy$default(Watchlist watchlist, int i, String str, String str2, String str3, List list, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            i = watchlist.id;
        }
        int i4 = i;
        if ((i2 & 2) != 0) {
            str = watchlist.title;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = watchlist.name;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            int i5 = FlutterError + 51;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str3 = watchlist.value;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            int i7 = FlutterError + 115;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            list = watchlist.symbols;
        }
        List list2 = list;
        if ((i2 & 32) != 0) {
            z = watchlist.autoCreate;
        }
        return watchlist.copy(i4, str4, str5, str6, list2, z);
    }

    static {
        int i = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
