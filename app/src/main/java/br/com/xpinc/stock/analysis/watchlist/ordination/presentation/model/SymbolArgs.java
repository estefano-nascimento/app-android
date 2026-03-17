package br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "Landroid/os/Parcelable;", "", "symbol", "companyName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSymbol", "getCompanyName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SymbolArgs implements Parcelable {
    public static final Parcelable.Creator<SymbolArgs> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String companyName;
    private final String symbol;

    public SymbolArgs(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.symbol = str;
        this.companyName = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.symbol);
        dest.writeString(this.companyName);
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.symbol;
        String str2 = this.companyName;
        StringBuilder sb = new StringBuilder("SymbolArgs(symbol=");
        sb.append(str);
        sb.append(", companyName=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 55 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.symbol.hashCode();
            throw null;
        }
        int iHashCode = this.symbol.hashCode();
        String str = this.companyName;
        int iHashCode2 = (iHashCode * 31) + (str == null ? 0 : str.hashCode());
        int i3 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode2;
    }

    public final String getSymbol() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 53;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.symbol;
        int i4 = i2 + 45;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getCompanyName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.companyName;
        int i5 = i2 + 7;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SymbolArgs)) {
            return false;
        }
        SymbolArgs symbolArgs = (SymbolArgs) other;
        if (!Intrinsics.areEqual(this.symbol, symbolArgs.symbol)) {
            return false;
        }
        if (Intrinsics.areEqual(this.companyName, symbolArgs.companyName)) {
            return true;
        }
        int i4 = IsEnabledMessage + 55;
        IsEnabledMessageCompanion = i4 % 128;
        return i4 % 2 == 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SymbolArgs> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SymbolArgs[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 93;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SymbolArgs[] symbolArgsArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = IsEnabledMessage + 5;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return symbolArgsArrColorUtilsCompanion;
        }

        private static SymbolArgs[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            SymbolArgs[] symbolArgsArr = new SymbolArgs[i];
            int i6 = i3 + 89;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return symbolArgsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SymbolArgs createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            SymbolArgs symbolArgsFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return symbolArgsFlutterError;
        }

        private static SymbolArgs FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SymbolArgs symbolArgs = new SymbolArgs(parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 3;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return symbolArgs;
            }
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SymbolArgs copy(String symbol, String companyName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(symbol, "");
        SymbolArgs symbolArgs = new SymbolArgs(symbol, companyName);
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return symbolArgs;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.companyName;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.symbol;
        }
        throw null;
    }

    public static /* synthetic */ SymbolArgs copy$default(SymbolArgs symbolArgs, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            str = symbolArgs.symbol;
        }
        if ((i & 2) != 0) {
            str2 = symbolArgs.companyName;
        }
        SymbolArgs symbolArgsCopy = symbolArgs.copy(str, str2);
        int i5 = IsEnabledMessageCompanion + 89;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return symbolArgsCopy;
    }

    static {
        int i = ColorUtilsCompanion + 11;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 50 / 0;
        }
    }
}
