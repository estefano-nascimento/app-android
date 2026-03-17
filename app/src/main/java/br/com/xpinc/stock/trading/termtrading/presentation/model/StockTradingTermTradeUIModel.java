package br.com.xpinc.stock.trading.termtrading.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JD\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u001d\u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\rR\"\u0010\u0005\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010+R\"\u0010\u0006\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010(\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010+R\"\u0010\u0007\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010&\u001a\u0004\b.\u0010\r\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00101\u001a\u0004\b2\u0010\u0013\"\u0004\b3\u00104"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "Landroid/os/Parcelable;", "", "ticker", "", FirebaseAnalytics.Param.QUANTITY, FirebaseAnalytics.Param.PRICE, "netChange", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "itemSelected", "<init>", "(Ljava/lang/String;DDLjava/lang/String;Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;)V", "component1", "()Ljava/lang/String;", "component2", "()D", "component3", "component4", "component5", "()Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "copy", "(Ljava/lang/String;DDLjava/lang/String;Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;)Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeUIModel;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTicker", "D", "getQuantity", "setQuantity", "(D)V", "getPrice", "setPrice", "getNetChange", "setNetChange", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "getItemSelected", "setItemSelected", "(Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingTermTradeUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingTermTradeUIModel> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private StockTradingTermTradeItemUIModel itemSelected;
    private String netChange;
    private double price;
    private double quantity;
    private final String ticker;

    public StockTradingTermTradeUIModel(String str, double d, double d2, String str2, StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ticker = str;
        this.quantity = d;
        this.price = d2;
        this.netChange = str2;
        this.itemSelected = stockTradingTermTradeItemUIModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingTermTradeUIModel(String str, double d, double d2, String str2, StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        double d3;
        String str3 = "";
        String str4 = (i & 1) != 0 ? "" : str;
        int i2 = i & 2;
        double d4 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (i2 != 0) {
            int i3 = 2 % 2;
            d3 = 0.0d;
        } else {
            d3 = d;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            d4 = d2;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 2 % 2;
            }
        } else {
            str3 = str2;
        }
        if ((i & 16) != 0) {
            int i8 = IsEnabledMessage;
            int i9 = i8 + 49;
            IsEnabledMessageCompanion = i9 % 128;
            stockTradingTermTradeItemUIModel = null;
            if (i9 % 2 == 0) {
                throw null;
            }
            int i10 = i8 + 37;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 % 2;
            }
        }
        this(str4, d3, d4, str3, stockTradingTermTradeItemUIModel);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.ticker);
        dest.writeDouble(this.quantity);
        dest.writeDouble(this.price);
        dest.writeString(this.netChange);
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = this.itemSelected;
        if (stockTradingTermTradeItemUIModel != null) {
            dest.writeInt(1);
            stockTradingTermTradeItemUIModel.writeToParcel(dest, flags);
            return;
        }
        int i2 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        dest.writeInt(0);
        int i4 = IsEnabledMessageCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ticker;
        double d = this.quantity;
        double d2 = this.price;
        String str2 = this.netChange;
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = this.itemSelected;
        StringBuilder sb = new StringBuilder("StockTradingTermTradeUIModel(ticker=");
        sb.append(str);
        sb.append(", quantity=");
        sb.append(d);
        sb.append(", price=");
        sb.append(d2);
        sb.append(", netChange=");
        sb.append(str2);
        sb.append(", itemSelected=");
        sb.append(stockTradingTermTradeItemUIModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setQuantity(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        this.quantity = d;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setPrice(double d) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.price = d;
        int i5 = i2 + 97;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setNetChange(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.netChange = str;
        int i4 = IsEnabledMessage + 41;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setItemSelected(StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.itemSelected = stockTradingTermTradeItemUIModel;
        int i5 = i3 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            this.ticker.hashCode();
            UByte$$ExternalSyntheticBackport0.m(this.quantity);
            UByte$$ExternalSyntheticBackport0.m(this.price);
            this.netChange.hashCode();
            throw null;
        }
        int iHashCode = this.ticker.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.quantity);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.price);
        int iHashCode2 = this.netChange.hashCode();
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = this.itemSelected;
        if (stockTradingTermTradeItemUIModel == null) {
            i = 0;
        } else {
            int iHashCode3 = stockTradingTermTradeItemUIModel.hashCode();
            int i4 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i = iHashCode3;
        }
        return (((((((iHashCode * 31) + iM) * 31) + iM2) * 31) + iHashCode2) * 31) + i;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 25;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.ticker;
        int i4 = i3 + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final double getQuantity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        double d = this.quantity;
        int i4 = i2 + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final double getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        double d = this.price;
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final String getNetChange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.netChange;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final StockTradingTermTradeItemUIModel getItemSelected() {
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            stockTradingTermTradeItemUIModel = this.itemSelected;
            int i4 = 16 / 0;
        } else {
            stockTradingTermTradeItemUIModel = this.itemSelected;
        }
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return stockTradingTermTradeItemUIModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingTermTradeUIModel)) {
            int i5 = i2 + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = (StockTradingTermTradeUIModel) other;
        if (!Intrinsics.areEqual(this.ticker, stockTradingTermTradeUIModel.ticker)) {
            int i7 = IsEnabledMessage + 125;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 == 0;
        }
        if (Double.compare(this.quantity, stockTradingTermTradeUIModel.quantity) != 0) {
            return false;
        }
        if (Double.compare(this.price, stockTradingTermTradeUIModel.price) != 0) {
            int i8 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.netChange, stockTradingTermTradeUIModel.netChange)) {
            return false;
        }
        if (!(!Intrinsics.areEqual(this.itemSelected, stockTradingTermTradeUIModel.itemSelected))) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final StockTradingTermTradeUIModel copy(String ticker, double quantity, double price, String netChange, StockTradingTermTradeItemUIModel itemSelected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(netChange, "");
        StockTradingTermTradeUIModel stockTradingTermTradeUIModel = new StockTradingTermTradeUIModel(ticker, quantity, price, netChange, itemSelected);
        int i2 = IsEnabledMessageCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingTermTradeUIModel;
    }

    public final StockTradingTermTradeItemUIModel component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = this.itemSelected;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return stockTradingTermTradeItemUIModel;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.netChange;
        int i5 = i2 + 87;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingTermTradeUIModel> {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingTermTradeUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 45;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                FlutterError(i);
                throw null;
            }
            StockTradingTermTradeUIModel[] stockTradingTermTradeUIModelArrFlutterError = FlutterError(i);
            int i4 = ColorUtils + 117;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingTermTradeUIModelArrFlutterError;
        }

        private static StockTradingTermTradeUIModel[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 11;
            FlutterError = i3 % 128;
            StockTradingTermTradeUIModel[] stockTradingTermTradeUIModelArr = new StockTradingTermTradeUIModel[i];
            if (i3 % 2 != 0) {
                return stockTradingTermTradeUIModelArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingTermTradeUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            StockTradingTermTradeUIModel stockTradingTermTradeUIModelColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 12 / 0;
            }
            return stockTradingTermTradeUIModelColorUtilsCompanion;
        }

        private static StockTradingTermTradeUIModel ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModelCreateFromParcel = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readString();
                parcel.readDouble();
                parcel.readDouble();
                parcel.readString();
                parcel.readInt();
                throw null;
            }
            String string = parcel.readString();
            double d = parcel.readDouble();
            double d2 = parcel.readDouble();
            String string2 = parcel.readString();
            if (parcel.readInt() != 0) {
                stockTradingTermTradeItemUIModelCreateFromParcel = StockTradingTermTradeItemUIModel.CREATOR.createFromParcel(parcel);
                int i4 = ColorUtils + 39;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
            }
            return new StockTradingTermTradeUIModel(string, d, d2, string2, stockTradingTermTradeItemUIModelCreateFromParcel);
        }
    }

    public final double component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        double d = this.price;
        int i5 = i3 + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return d;
    }

    public final double component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        double d = this.quantity;
        int i4 = i2 + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return d;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ticker;
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingTermTradeUIModel copy$default(StockTradingTermTradeUIModel stockTradingTermTradeUIModel, String str, double d, double d2, String str2, StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel, int i, Object obj) {
        double d3;
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel2;
        int i2 = 2 % 2;
        String str3 = (i & 1) != 0 ? stockTradingTermTradeUIModel.ticker : str;
        double d4 = (i & 2) != 0 ? stockTradingTermTradeUIModel.quantity : d;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                double d5 = stockTradingTermTradeUIModel.price;
                throw null;
            }
            d3 = stockTradingTermTradeUIModel.price;
        } else {
            d3 = d2;
        }
        String str4 = (i & 8) != 0 ? stockTradingTermTradeUIModel.netChange : str2;
        if ((i & 16) != 0) {
            int i4 = IsEnabledMessage + 85;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel3 = stockTradingTermTradeUIModel.itemSelected;
                obj2.hashCode();
                throw null;
            }
            stockTradingTermTradeItemUIModel2 = stockTradingTermTradeUIModel.itemSelected;
        } else {
            stockTradingTermTradeItemUIModel2 = stockTradingTermTradeItemUIModel;
        }
        return stockTradingTermTradeUIModel.copy(str3, d4, d3, str4, stockTradingTermTradeItemUIModel2);
    }

    public StockTradingTermTradeUIModel() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, 31, null);
    }

    static {
        int i = ColorUtilsCompanion + 13;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 82 / 0;
        }
    }
}
