package rico.com.br.library.bull.socketsdk.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\"\u0010\u001cJ\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u000fJ\u001d\u0010(\u001a\u00020'2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020\u001a¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b.\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010*\u001a\u0004\b/\u0010\u000fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b0\u0010\u000fR\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00101\u001a\u0004\b2\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b3\u0010\u0011"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "Landroid/os/Parcelable;", "", "symbol", "", FirebaseAnalytics.Param.PRICE, FirebaseAnalytics.Param.QUANTITY, "buyer", "seller", "", "time", "financialVolume", "<init>", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;JD)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "component6", "()J", "component7", "copy", "(Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;JD)Lrico/com/br/library/bull/socketsdk/data/model/Trade;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getSymbol", "D", "getPrice", "getQuantity", "getBuyer", "getSeller", "J", "getTime", "getFinancialVolume"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Trade implements Parcelable {
    public static final Parcelable.Creator<Trade> CREATOR = new Creator();
    private final String buyer;
    private final double financialVolume;
    private final double price;
    private final double quantity;
    private final String seller;
    private final String symbol;
    private final long time;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public Trade(String str, double d, double d2, String str2, String str3, long j, double d3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.symbol = str;
        this.price = d;
        this.quantity = d2;
        this.buyer = str2;
        this.seller = str3;
        this.time = j;
        this.financialVolume = d3;
    }

    public /* synthetic */ Trade(String str, double d, double d2, String str2, String str3, long j, double d3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? 0.0d : d, (i & 4) != 0 ? 0.0d : d2, (i & 8) != 0 ? "" : str2, (i & 16) == 0 ? str3 : "", (i & 32) != 0 ? 0L : j, (i & 64) == 0 ? d3 : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.symbol);
        dest.writeDouble(this.price);
        dest.writeDouble(this.quantity);
        dest.writeString(this.buyer);
        dest.writeString(this.seller);
        dest.writeLong(this.time);
        dest.writeDouble(this.financialVolume);
    }

    public final String toString() {
        String str = this.symbol;
        double d = this.price;
        double d2 = this.quantity;
        String str2 = this.buyer;
        String str3 = this.seller;
        long j = this.time;
        double d3 = this.financialVolume;
        StringBuilder sb = new StringBuilder("Trade(symbol=");
        sb.append(str);
        sb.append(", price=");
        sb.append(d);
        sb.append(", quantity=");
        sb.append(d2);
        sb.append(", buyer=");
        sb.append(str2);
        sb.append(", seller=");
        sb.append(str3);
        sb.append(", time=");
        sb.append(j);
        sb.append(", financialVolume=");
        sb.append(d3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((this.symbol.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.price)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.quantity)) * 31) + this.buyer.hashCode()) * 31) + this.seller.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.time)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.financialVolume);
    }

    public final long getTime() {
        return this.time;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public final String getSeller() {
        return this.seller;
    }

    public final double getQuantity() {
        return this.quantity;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getFinancialVolume() {
        return this.financialVolume;
    }

    public final String getBuyer() {
        return this.buyer;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Trade)) {
            return false;
        }
        Trade trade = (Trade) other;
        return Intrinsics.areEqual(this.symbol, trade.symbol) && Double.compare(this.price, trade.price) == 0 && Double.compare(this.quantity, trade.quantity) == 0 && Intrinsics.areEqual(this.buyer, trade.buyer) && Intrinsics.areEqual(this.seller, trade.seller) && this.time == trade.time && Double.compare(this.financialVolume, trade.financialVolume) == 0;
    }

    public final Trade copy(String symbol, double price, double quantity, String buyer, String seller, long time, double financialVolume) {
        Intrinsics.checkNotNullParameter(symbol, "");
        Intrinsics.checkNotNullParameter(buyer, "");
        Intrinsics.checkNotNullParameter(seller, "");
        return new Trade(symbol, price, quantity, buyer, seller, time, financialVolume);
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final double getFinancialVolume() {
        return this.financialVolume;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSeller() {
        return this.seller;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBuyer() {
        return this.buyer;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Trade> {
        @Override // android.os.Parcelable.Creator
        public final Trade[] newArray(int i) {
            return new Trade[i];
        }

        @Override // android.os.Parcelable.Creator
        public final Trade createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "");
            return new Trade(parcel.readString(), parcel.readDouble(), parcel.readDouble(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readDouble());
        }
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSymbol() {
        return this.symbol;
    }

    public Trade() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, 0L, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, 127, null);
    }
}
