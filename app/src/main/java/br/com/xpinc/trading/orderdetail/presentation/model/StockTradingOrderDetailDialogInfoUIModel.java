package br.com.xpinc.trading.orderdetail.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\rJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\r"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "Landroid/os/Parcelable;", "", "title", "description", "", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailDialogInfoUIModel;", "describeContents", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "I", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderDetailDialogInfoUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingOrderDetailDialogInfoUIModel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String title;
    private final int type;

    public StockTradingOrderDetailDialogInfoUIModel(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.description = str2;
        this.type = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeInt(this.type);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        dest.writeString(this.title);
        dest.writeString(this.description);
        dest.writeInt(this.type);
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        int i2 = this.type;
        StringBuilder sb = new StringBuilder("StockTradingOrderDetailDialogInfoUIModel(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", type=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 21;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (((this.title.hashCode() - 2) - this.description.hashCode()) % 69) + this.type;
        }
        return this.type + (((this.title.hashCode() * 31) + this.description.hashCode()) * 31);
    }

    public final int getType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.type;
        int i6 = i2 + 93;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 75;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockTradingOrderDetailDialogInfoUIModel)) {
            return false;
        }
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = (StockTradingOrderDetailDialogInfoUIModel) other;
        if (!Intrinsics.areEqual(this.title, stockTradingOrderDetailDialogInfoUIModel.title)) {
            int i7 = ColorUtils + 85;
            IsEnabledMessageCompanion = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.description, stockTradingOrderDetailDialogInfoUIModel.description)) {
            int i8 = IsEnabledMessageCompanion + 121;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.type == stockTradingOrderDetailDialogInfoUIModel.type) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 71;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return 0;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingOrderDetailDialogInfoUIModel> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailDialogInfoUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderDetailDialogInfoUIModel[] stockTradingOrderDetailDialogInfoUIModelArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = IsEnabledMessageCompanion + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return stockTradingOrderDetailDialogInfoUIModelArrIsEnabledMessageCompanion;
        }

        private static StockTradingOrderDetailDialogInfoUIModel[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            StockTradingOrderDetailDialogInfoUIModel[] stockTradingOrderDetailDialogInfoUIModelArr = new StockTradingOrderDetailDialogInfoUIModel[i];
            int i6 = i3 + 59;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingOrderDetailDialogInfoUIModelArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderDetailDialogInfoUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModelFlutterError = FlutterError(parcel);
            int i4 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 31 / 0;
            }
            return stockTradingOrderDetailDialogInfoUIModelFlutterError;
        }

        private static StockTradingOrderDetailDialogInfoUIModel FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = new StockTradingOrderDetailDialogInfoUIModel(parcel.readString(), parcel.readString(), parcel.readInt());
            int i2 = ColorUtilsCompanion + 95;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 / 0;
            }
            return stockTradingOrderDetailDialogInfoUIModel;
        }
    }

    public final StockTradingOrderDetailDialogInfoUIModel copy(String title, String description, int type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel = new StockTradingOrderDetailDialogInfoUIModel(title, description, type);
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return stockTradingOrderDetailDialogInfoUIModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.type;
        int i6 = i2 + 73;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 92 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingOrderDetailDialogInfoUIModel copy$default(StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModel, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            str = stockTradingOrderDetailDialogInfoUIModel.title;
            int i4 = ColorUtils + 83;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        if ((i2 & 2) != 0) {
            int i6 = IsEnabledMessageCompanion + 77;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = stockTradingOrderDetailDialogInfoUIModel.description;
        }
        if ((i2 & 4) != 0) {
            i = stockTradingOrderDetailDialogInfoUIModel.type;
        }
        StockTradingOrderDetailDialogInfoUIModel stockTradingOrderDetailDialogInfoUIModelCopy = stockTradingOrderDetailDialogInfoUIModel.copy(str, str2, i);
        int i8 = ColorUtils + 109;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return stockTradingOrderDetailDialogInfoUIModelCopy;
    }

    static {
        int i = ColorUtilsCompanion + 47;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
