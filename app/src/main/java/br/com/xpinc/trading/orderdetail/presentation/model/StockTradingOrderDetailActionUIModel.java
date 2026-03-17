package br.com.xpinc.trading.orderdetail.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;", "Landroid/os/Parcelable;", "", "showCancel", "showResend", "showEdit", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailActionUIModel;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "I", "getShowCancel", "getShowResend", "getShowEdit"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailActionUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingOrderDetailActionUIModel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int showCancel;
    private final int showEdit;
    private final int showResend;

    public StockTradingOrderDetailActionUIModel(int i, int i2, int i3) {
        this.showCancel = i;
        this.showResend = i2;
        this.showEdit = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeInt(this.showCancel);
            dest.writeInt(this.showResend);
            dest.writeInt(this.showEdit);
            int i4 = 67 / 0;
        } else {
            dest.writeInt(this.showCancel);
            dest.writeInt(this.showResend);
            dest.writeInt(this.showEdit);
        }
        int i5 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.showCancel;
        int i3 = this.showResend;
        int i4 = this.showEdit;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailActionUIModel(showCancel=");
        sb.append(i2);
        sb.append(", showResend=");
        sb.append(i3);
        sb.append(", showEdit=");
        sb.append(i4);
        sb.append(")");
        String string = sb.toString();
        int i5 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        return i2 % 2 == 0 ? (((r0 >>> 85) << this.showResend) - 28) * this.showEdit : (((this.showCancel * 31) + this.showResend) * 31) + this.showEdit;
    }

    public final int getShowResend() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.showResend;
        int i6 = i3 + 47;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getShowEdit() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.showEdit;
        int i5 = i2 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getShowCancel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.showCancel;
        int i6 = i3 + 47;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 91;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailActionUIModel)) {
            return false;
        }
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = (StockTradingOrderDetailActionUIModel) other;
        if (this.showCancel != stockTradingOrderDetailActionUIModel.showCancel) {
            return false;
        }
        if (this.showResend != stockTradingOrderDetailActionUIModel.showResend) {
            int i7 = i4 + 45;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.showEdit == stockTradingOrderDetailActionUIModel.showEdit) {
            return true;
        }
        int i9 = i2 + 83;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 121;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingOrderDetailActionUIModel> {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailActionUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 99;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderDetailActionUIModel[] stockTradingOrderDetailActionUIModelArrColorUtils = ColorUtils(i);
            if (i4 == 0) {
                int i5 = 45 / 0;
            }
            int i6 = FlutterError + 69;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingOrderDetailActionUIModelArrColorUtils;
        }

        private static StockTradingOrderDetailActionUIModel[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 123;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            StockTradingOrderDetailActionUIModel[] stockTradingOrderDetailActionUIModelArr = new StockTradingOrderDetailActionUIModel[i];
            int i6 = i3 + 41;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingOrderDetailActionUIModelArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailActionUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModelColorUtils = ColorUtils(parcel);
            int i4 = ColorUtilsCompanion + 125;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderDetailActionUIModelColorUtils;
        }

        private static StockTradingOrderDetailActionUIModel ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = new StockTradingOrderDetailActionUIModel(parcel.readInt(), parcel.readInt(), parcel.readInt());
            int i2 = FlutterError + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingOrderDetailActionUIModel;
        }
    }

    public final StockTradingOrderDetailActionUIModel copy(int showCancel, int showResend, int showEdit) {
        int i = 2 % 2;
        StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel = new StockTradingOrderDetailActionUIModel(showCancel, showResend, showEdit);
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderDetailActionUIModel;
        }
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.showEdit;
        int i6 = i3 + 37;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component2() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            i = this.showResend;
            int i5 = 7 / 0;
        } else {
            i = this.showResend;
        }
        int i6 = i3 + 21;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 91 / 0;
        }
        return i;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showCancel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StockTradingOrderDetailActionUIModel copy$default(StockTradingOrderDetailActionUIModel stockTradingOrderDetailActionUIModel, int i, int i2, int i3, int i4, Object obj) {
        int i5 = 2 % 2;
        int i6 = IsEnabledMessageCompanion + 31;
        int i7 = i6 % 128;
        ColorUtilsCompanion = i7;
        int i8 = i6 % 2;
        if ((i4 & 1) != 0) {
            int i9 = i7 + 23;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            i = stockTradingOrderDetailActionUIModel.showCancel;
        }
        if ((i4 & 2) != 0) {
            int i11 = i7 + 67;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
            i2 = stockTradingOrderDetailActionUIModel.showResend;
        }
        if ((i4 & 4) != 0) {
            i3 = stockTradingOrderDetailActionUIModel.showEdit;
        }
        return stockTradingOrderDetailActionUIModel.copy(i, i2, i3);
    }

    static {
        int i = ColorUtils + 3;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
