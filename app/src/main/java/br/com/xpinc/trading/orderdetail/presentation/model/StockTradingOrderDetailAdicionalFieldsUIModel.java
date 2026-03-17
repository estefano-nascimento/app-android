package br.com.xpinc.trading.orderdetail.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJP\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0010J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0005¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\rR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b+\u0010\r"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "Landroid/os/Parcelable;", "", "orderId", "origClOrderId", "", "timeInForce", "expireDate", "module", "uniqueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailAdicionalFieldsUIModel;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getOrderId", "getOrigClOrderId", "I", "getTimeInForce", "getExpireDate", "getModule", "getUniqueId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailAdicionalFieldsUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingOrderDetailAdicionalFieldsUIModel> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final String expireDate;
    private final String module;
    private final String orderId;
    private final String origClOrderId;
    private final int timeInForce;
    private final String uniqueId;

    public StockTradingOrderDetailAdicionalFieldsUIModel(String str, String str2, int i, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.orderId = str;
        this.origClOrderId = str2;
        this.timeInForce = i;
        this.expireDate = str3;
        this.module = str4;
        this.uniqueId = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.orderId);
        dest.writeString(this.origClOrderId);
        dest.writeInt(this.timeInForce);
        dest.writeString(this.expireDate);
        dest.writeString(this.module);
        dest.writeString(this.uniqueId);
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.orderId;
        String str2 = this.origClOrderId;
        int i2 = this.timeInForce;
        String str3 = this.expireDate;
        String str4 = this.module;
        String str5 = this.uniqueId;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailAdicionalFieldsUIModel(orderId=");
        sb.append(str);
        sb.append(", origClOrderId=");
        sb.append(str2);
        sb.append(", timeInForce=");
        sb.append(i2);
        sb.append(", expireDate=");
        sb.append(str3);
        sb.append(", module=");
        sb.append(str4);
        sb.append(", uniqueId=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.orderId.hashCode();
        int iHashCode3 = this.origClOrderId.hashCode();
        int i2 = this.timeInForce;
        String str = this.expireDate;
        int iHashCode4 = 0;
        if (str == null) {
            int i3 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode5 = this.module.hashCode();
        String str2 = this.uniqueId;
        if (str2 != null) {
            int i5 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            iHashCode4 = str2.hashCode();
        }
        return (((((((((iHashCode2 * 31) + iHashCode3) * 31) + i2) * 31) + iHashCode) * 31) + iHashCode5) * 31) + iHashCode4;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getTimeInForce() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.timeInForce;
        int i5 = i2 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final String getOrigClOrderId() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.origClOrderId;
            int i4 = 71 / 0;
        } else {
            str = this.origClOrderId;
        }
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getOrderId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.orderId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getModule() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.module;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getExpireDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.expireDate;
        int i5 = i2 + 89;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailAdicionalFieldsUIModel)) {
            int i4 = IsEnabledMessageCompanion + 45;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = (StockTradingOrderDetailAdicionalFieldsUIModel) other;
        if (!Intrinsics.areEqual(this.orderId, stockTradingOrderDetailAdicionalFieldsUIModel.orderId)) {
            int i5 = ColorUtilsCompanion + 121;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.origClOrderId, stockTradingOrderDetailAdicionalFieldsUIModel.origClOrderId) || this.timeInForce != stockTradingOrderDetailAdicionalFieldsUIModel.timeInForce || !Intrinsics.areEqual(this.expireDate, stockTradingOrderDetailAdicionalFieldsUIModel.expireDate) || !Intrinsics.areEqual(this.module, stockTradingOrderDetailAdicionalFieldsUIModel.module)) {
            return false;
        }
        if (Intrinsics.areEqual(this.uniqueId, stockTradingOrderDetailAdicionalFieldsUIModel.uniqueId)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 123;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 111;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderDetailAdicionalFieldsUIModel copy(String orderId, String origClOrderId, int timeInForce, String expireDate, String module, String uniqueId) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(orderId, "");
        Intrinsics.checkNotNullParameter(origClOrderId, "");
        Intrinsics.checkNotNullParameter(module, "");
        StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = new StockTradingOrderDetailAdicionalFieldsUIModel(orderId, origClOrderId, timeInForce, expireDate, module, uniqueId);
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingOrderDetailAdicionalFieldsUIModel;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.module;
        int i5 = i3 + 15;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingOrderDetailAdicionalFieldsUIModel> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailAdicionalFieldsUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                ColorUtilsCompanion(i);
                throw null;
            }
            StockTradingOrderDetailAdicionalFieldsUIModel[] stockTradingOrderDetailAdicionalFieldsUIModelArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i4 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderDetailAdicionalFieldsUIModelArrColorUtilsCompanion;
        }

        private static StockTradingOrderDetailAdicionalFieldsUIModel[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 11;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            int i5 = i3 % 2;
            StockTradingOrderDetailAdicionalFieldsUIModel[] stockTradingOrderDetailAdicionalFieldsUIModelArr = new StockTradingOrderDetailAdicionalFieldsUIModel[i];
            int i6 = i4 + 87;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                return stockTradingOrderDetailAdicionalFieldsUIModelArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailAdicionalFieldsUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return FlutterError(parcel);
            }
            FlutterError(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockTradingOrderDetailAdicionalFieldsUIModel FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel = new StockTradingOrderDetailAdicionalFieldsUIModel(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessage + 99;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 96 / 0;
            }
            return stockTradingOrderDetailAdicionalFieldsUIModel;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.expireDate;
        int i4 = i3 + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.timeInForce;
        int i6 = i2 + 109;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.origClOrderId;
        int i5 = i3 + 19;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.orderId;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingOrderDetailAdicionalFieldsUIModel copy$default(StockTradingOrderDetailAdicionalFieldsUIModel stockTradingOrderDetailAdicionalFieldsUIModel, String str, String str2, int i, String str3, String str4, String str5, int i2, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 125;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        String str10 = (i2 & 1) != 0 ? stockTradingOrderDetailAdicionalFieldsUIModel.orderId : str;
        if ((i2 & 2) != 0) {
            int i7 = i5 + 9;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str11 = stockTradingOrderDetailAdicionalFieldsUIModel.origClOrderId;
                throw null;
            }
            str6 = stockTradingOrderDetailAdicionalFieldsUIModel.origClOrderId;
        } else {
            str6 = str2;
        }
        int i8 = (i2 & 4) != 0 ? stockTradingOrderDetailAdicionalFieldsUIModel.timeInForce : i;
        if ((i2 & 8) != 0) {
            int i9 = i5 + 103;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            str7 = stockTradingOrderDetailAdicionalFieldsUIModel.expireDate;
        } else {
            str7 = str3;
        }
        if ((i2 & 16) != 0) {
            int i11 = i5 + 99;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            str8 = stockTradingOrderDetailAdicionalFieldsUIModel.module;
        } else {
            str8 = str4;
        }
        if ((i2 & 32) != 0) {
            int i13 = i5 + 3;
            ColorUtilsCompanion = i13 % 128;
            int i14 = i13 % 2;
            str9 = stockTradingOrderDetailAdicionalFieldsUIModel.uniqueId;
        } else {
            str9 = str5;
        }
        return stockTradingOrderDetailAdicionalFieldsUIModel.copy(str10, str6, i8, str7, str8, str9);
    }

    static {
        int i = FlutterError + 3;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
