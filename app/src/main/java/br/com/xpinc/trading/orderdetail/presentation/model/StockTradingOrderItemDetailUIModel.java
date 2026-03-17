package br.com.xpinc.trading.orderdetail.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0014J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bJ\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b$\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b\u0007\u0010\r"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderItemDetailUIModel;", "Landroid/os/Parcelable;", "", Constants.KEY, "", "isKeyBold", "value", "isValueBold", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "component4", "copy", "(Ljava/lang/String;ZLjava/lang/String;Z)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderItemDetailUIModel;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKey", "Z", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingOrderItemDetailUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingOrderItemDetailUIModel> CREATOR = new Creator();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;
    private final boolean isKeyBold;
    private final boolean isValueBold;
    private final String key;
    private final String value;

    public StockTradingOrderItemDetailUIModel(String str, boolean z, String str2, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.key = str;
        this.isKeyBold = z;
        this.value = str2;
        this.isValueBold = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.key;
        if (i3 != 0) {
            dest.writeString(str);
            dest.writeInt(this.isKeyBold ? 1 : 0);
            dest.writeString(this.value);
            dest.writeInt(this.isValueBold ? 1 : 0);
            return;
        }
        dest.writeString(str);
        dest.writeInt(this.isKeyBold ? 1 : 0);
        dest.writeString(this.value);
        dest.writeInt(this.isValueBold ? 1 : 0);
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.key;
        boolean z = this.isKeyBold;
        String str2 = this.value;
        boolean z2 = this.isValueBold;
        StringBuilder sb = new StringBuilder("StockTradingOrderItemDetailUIModel(key=");
        sb.append(str);
        sb.append(", isKeyBold=");
        sb.append(z);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", isValueBold=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isValueBold() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.isValueBold;
        int i4 = i2 + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean isKeyBold() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        boolean z = this.isKeyBold;
        int i5 = i3 + 79;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.key.hashCode();
        return i3 == 0 ? (((((iHashCode >> 20) % UByte$$ExternalSyntheticBackport0.m(this.isKeyBold)) / 21) % this.value.hashCode()) << 35) - UByte$$ExternalSyntheticBackport0.m(this.isValueBold) : (((((iHashCode * 31) + UByte$$ExternalSyntheticBackport0.m(this.isKeyBold)) * 31) + this.value.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isValueBold);
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.value;
        int i5 = i2 + 107;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKey() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.key;
        int i4 = i2 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingOrderItemDetailUIModel)) {
            int i2 = FlutterError + 117;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = (StockTradingOrderItemDetailUIModel) other;
        if (!Intrinsics.areEqual(this.key, stockTradingOrderItemDetailUIModel.key)) {
            return false;
        }
        Object obj = null;
        if (this.isKeyBold == stockTradingOrderItemDetailUIModel.isKeyBold) {
            if (Intrinsics.areEqual(this.value, stockTradingOrderItemDetailUIModel.value)) {
                return this.isValueBold == stockTradingOrderItemDetailUIModel.isValueBold;
            }
            int i3 = IsEnabledMessageCompanion + 1;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }
        int i4 = FlutterError + 69;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 35;
        FlutterError = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return 0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderItemDetailUIModel copy(String key, boolean isKeyBold, String value, boolean isValueBold) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(key, "");
        Intrinsics.checkNotNullParameter(value, "");
        StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel = new StockTradingOrderItemDetailUIModel(key, isKeyBold, value, isValueBold);
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingOrderItemDetailUIModel;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingOrderItemDetailUIModel> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderItemDetailUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 121;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            StockTradingOrderItemDetailUIModel[] stockTradingOrderItemDetailUIModelArrFlutterError = FlutterError(i);
            int i5 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 / 0;
            }
            return stockTradingOrderItemDetailUIModelArrFlutterError;
        }

        private static StockTradingOrderItemDetailUIModel[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            StockTradingOrderItemDetailUIModel[] stockTradingOrderItemDetailUIModelArr = new StockTradingOrderItemDetailUIModel[i];
            int i6 = i3 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return stockTradingOrderItemDetailUIModelArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingOrderItemDetailUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModelIsEnabledMessageCompanion = IsEnabledMessageCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 47;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderItemDetailUIModelIsEnabledMessageCompanion;
        }

        private static StockTradingOrderItemDetailUIModel IsEnabledMessageCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 109;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i4 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            return new StockTradingOrderItemDetailUIModel(string, z, parcel.readString(), !(parcel.readInt() == 0));
        }
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isValueBold;
        int i5 = i2 + 49;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isKeyBold;
        int i5 = i2 + 95;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.key;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingOrderItemDetailUIModel copy$default(StockTradingOrderItemDetailUIModel stockTradingOrderItemDetailUIModel, String str, boolean z, String str2, boolean z2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = stockTradingOrderItemDetailUIModel.key;
        }
        if ((i & 2) != 0) {
            z = stockTradingOrderItemDetailUIModel.isKeyBold;
            int i3 = FlutterError + 101;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 3 / 2;
            }
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str2 = stockTradingOrderItemDetailUIModel.value;
        }
        if ((i & 8) != 0) {
            z2 = stockTradingOrderItemDetailUIModel.isValueBold;
            int i7 = IsEnabledMessageCompanion + 5;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        return stockTradingOrderItemDetailUIModel.copy(str, z, str2, z2);
    }

    static {
        int i = ColorUtilsCompanion + 89;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 35 / 0;
        }
    }
}
