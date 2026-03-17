package rico.com.br.library.bull.socketsdk.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\bJ\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\b"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "Landroid/os/Parcelable;", "", "symbol", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lrico/com/br/library/bull/socketsdk/data/model/SymbolSearch;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSymbol", "getDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SymbolSearch implements Parcelable {
    public static final Parcelable.Creator<SymbolSearch> CREATOR = new Creator();
    private final String description;
    private final String symbol;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public SymbolSearch(String str, String str2) {
        this.symbol = str;
        this.description = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.symbol);
        dest.writeString(this.description);
    }

    public final String toString() {
        String str = this.symbol;
        String str2 = this.description;
        StringBuilder sb = new StringBuilder("SymbolSearch(symbol=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.symbol;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SymbolSearch)) {
            return false;
        }
        SymbolSearch symbolSearch = (SymbolSearch) other;
        return Intrinsics.areEqual(this.symbol, symbolSearch.symbol) && Intrinsics.areEqual(this.description, symbolSearch.description);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SymbolSearch> {
        @Override // android.os.Parcelable.Creator
        public final SymbolSearch[] newArray(int i) {
            return new SymbolSearch[i];
        }

        @Override // android.os.Parcelable.Creator
        public final SymbolSearch createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "");
            return new SymbolSearch(parcel.readString(), parcel.readString());
        }
    }

    public final SymbolSearch copy(String symbol, String description) {
        return new SymbolSearch(symbol, description);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    public static /* synthetic */ SymbolSearch copy$default(SymbolSearch symbolSearch, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = symbolSearch.symbol;
        }
        if ((i & 2) != 0) {
            str2 = symbolSearch.description;
        }
        return symbolSearch.copy(str, str2);
    }
}
