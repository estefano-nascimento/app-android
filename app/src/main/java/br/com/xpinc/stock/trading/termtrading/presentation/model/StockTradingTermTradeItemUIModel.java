package br.com.xpinc.stock.trading.termtrading.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b!\u0010\u001cJ\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011J\u001d\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001a¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u0011R\"\u0010\u0006\u001a\u00020\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010/R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b1\u0010\u0011R\u001a\u0010\t\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b2\u0010\u0011R\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u00103\u001a\u0004\b\u000b\u0010\u0017\"\u0004\b4\u00105"}, d2 = {"Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "Landroid/os/Parcelable;", "", "founderConditionId", "", "dueDate", FirebaseAnalytics.Param.PRICE, "volumeCurrency", FirebaseAnalytics.Param.TAX, "volume", "", "isSelected", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "()Z", "copy", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lbr/com/xpinc/stock/trading/termtrading/presentation/model/StockTradingTermTradeItemUIModel;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "J", "getFounderConditionId", "Ljava/lang/String;", "getDueDate", "getPrice", "setPrice", "(Ljava/lang/String;)V", "getVolumeCurrency", "getTax", "getVolume", "Z", "setSelected", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingTermTradeItemUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingTermTradeItemUIModel> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String dueDate;
    private final long founderConditionId;
    private boolean isSelected;
    private String price;
    private final String tax;
    private final String volume;
    private final String volumeCurrency;

    public StockTradingTermTradeItemUIModel(long j, String str, String str2, String str3, String str4, String str5, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.founderConditionId = j;
        this.dueDate = str;
        this.price = str2;
        this.volumeCurrency = str3;
        this.tax = str4;
        this.volume = str5;
        this.isSelected = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingTermTradeItemUIModel(long j, String str, String str2, String str3, String str4, String str5, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z2;
        if ((i & 64) != 0) {
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 95;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 83;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        this(j, str, str2, str3, str4, str5, z2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeLong(this.founderConditionId);
        dest.writeString(this.dueDate);
        dest.writeString(this.price);
        dest.writeString(this.volumeCurrency);
        dest.writeString(this.tax);
        dest.writeString(this.volume);
        dest.writeInt(this.isSelected ? 1 : 0);
        int i4 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String toString() {
        int i = 2 % 2;
        long j = this.founderConditionId;
        String str = this.dueDate;
        String str2 = this.price;
        String str3 = this.volumeCurrency;
        String str4 = this.tax;
        String str5 = this.volume;
        boolean z = this.isSelected;
        StringBuilder sb = new StringBuilder("StockTradingTermTradeItemUIModel(founderConditionId=");
        sb.append(j);
        sb.append(", dueDate=");
        sb.append(str);
        sb.append(", price=");
        sb.append(str2);
        sb.append(", volumeCurrency=");
        sb.append(str3);
        sb.append(", tax=");
        sb.append(str4);
        sb.append(", volume=");
        sb.append(str5);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelected(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.isSelected = z;
        int i5 = i2 + 65;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPrice(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.price = str;
        int i4 = IsEnabledMessageCompanion + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final boolean isSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isSelected;
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((((UByte$$ExternalSyntheticBackport0.m(this.founderConditionId) * 31) + this.dueDate.hashCode()) * 31) + this.price.hashCode()) * 31) + this.volumeCurrency.hashCode()) * 31) + this.tax.hashCode()) * 31) + this.volume.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isSelected);
        int i4 = IsEnabledMessageCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final String getVolumeCurrency() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.volumeCurrency;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getVolume() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.volume;
        int i5 = i3 + 71;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTax() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.tax;
        int i5 = i3 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPrice() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.price;
        int i5 = i2 + 11;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final long getFounderConditionId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        long j = this.founderConditionId;
        int i5 = i2 + 35;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 74 / 0;
        }
        return j;
    }

    public final String getDueDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.dueDate;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 93;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof StockTradingTermTradeItemUIModel)) {
            int i4 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = (StockTradingTermTradeItemUIModel) other;
        if (this.founderConditionId != stockTradingTermTradeItemUIModel.founderConditionId) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dueDate, stockTradingTermTradeItemUIModel.dueDate)) {
            int i6 = IsEnabledMessage + 103;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.price, stockTradingTermTradeItemUIModel.price)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.volumeCurrency, stockTradingTermTradeItemUIModel.volumeCurrency)) {
            int i8 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.tax, stockTradingTermTradeItemUIModel.tax)) {
            return Intrinsics.areEqual(this.volume, stockTradingTermTradeItemUIModel.volume) && this.isSelected == stockTradingTermTradeItemUIModel.isSelected;
        }
        int i10 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i10 % 128;
        return i10 % 2 != 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final StockTradingTermTradeItemUIModel copy(long founderConditionId, String dueDate, String price, String volumeCurrency, String tax, String volume, boolean isSelected) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dueDate, "");
        Intrinsics.checkNotNullParameter(price, "");
        Intrinsics.checkNotNullParameter(volumeCurrency, "");
        Intrinsics.checkNotNullParameter(tax, "");
        Intrinsics.checkNotNullParameter(volume, "");
        StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = new StockTradingTermTradeItemUIModel(founderConditionId, dueDate, price, volumeCurrency, tax, volume, isSelected);
        int i2 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return stockTradingTermTradeItemUIModel;
        }
        throw null;
    }

    public final boolean component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.isSelected;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.volume;
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.tax;
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingTermTradeItemUIModel> {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingTermTradeItemUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 69;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockTradingTermTradeItemUIModel[] stockTradingTermTradeItemUIModelArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtils + 81;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return stockTradingTermTradeItemUIModelArrColorUtilsCompanion;
        }

        private static StockTradingTermTradeItemUIModel[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 43;
            IsEnabledMessageCompanion = i3 % 128;
            StockTradingTermTradeItemUIModel[] stockTradingTermTradeItemUIModelArr = new StockTradingTermTradeItemUIModel[i];
            if (i3 % 2 == 0) {
                return stockTradingTermTradeItemUIModelArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingTermTradeItemUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModelColorUtilsCompanion = ColorUtilsCompanion(parcel);
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return stockTradingTermTradeItemUIModelColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static StockTradingTermTradeItemUIModel ColorUtilsCompanion(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            int i2 = ColorUtils + 81;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 != 0) {
                parcel.readLong();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                throw null;
            }
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i4 = IsEnabledMessageCompanion + 117;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                z = true;
            } else {
                z = false;
            }
            StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel = new StockTradingTermTradeItemUIModel(j, string, string2, string3, string4, string5, z);
            int i6 = ColorUtils + 71;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return stockTradingTermTradeItemUIModel;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.volumeCurrency;
        int i4 = i2 + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.price;
        int i5 = i2 + 101;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.dueDate;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return str;
    }

    public final long component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.founderConditionId;
        }
        throw null;
    }

    public static /* synthetic */ StockTradingTermTradeItemUIModel copy$default(StockTradingTermTradeItemUIModel stockTradingTermTradeItemUIModel, long j, String str, String str2, String str3, String str4, String str5, boolean z, int i, Object obj) {
        long j2;
        String str6;
        String str7;
        String str8;
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 103;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 == 0) {
                long j3 = stockTradingTermTradeItemUIModel.founderConditionId;
                obj2.hashCode();
                throw null;
            }
            j2 = stockTradingTermTradeItemUIModel.founderConditionId;
            int i5 = i4 + 73;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        } else {
            j2 = j;
        }
        String str9 = (i & 2) != 0 ? stockTradingTermTradeItemUIModel.dueDate : str;
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 17;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str6 = stockTradingTermTradeItemUIModel.price;
        } else {
            str6 = str2;
        }
        if ((i & 8) != 0) {
            int i9 = IsEnabledMessageCompanion + 123;
            int i10 = i9 % 128;
            IsEnabledMessage = i10;
            if (i9 % 2 != 0) {
                String str10 = stockTradingTermTradeItemUIModel.volumeCurrency;
                obj2.hashCode();
                throw null;
            }
            str7 = stockTradingTermTradeItemUIModel.volumeCurrency;
            int i11 = i10 + 107;
            IsEnabledMessageCompanion = i11 % 128;
            int i12 = i11 % 2;
        } else {
            str7 = str3;
        }
        String str11 = (i & 16) != 0 ? stockTradingTermTradeItemUIModel.tax : str4;
        if ((i & 32) != 0) {
            int i13 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            str8 = stockTradingTermTradeItemUIModel.volume;
        } else {
            str8 = str5;
        }
        return stockTradingTermTradeItemUIModel.copy(j2, str9, str6, str7, str11, str8, (i & 64) != 0 ? stockTradingTermTradeItemUIModel.isSelected : z);
    }

    static {
        int i = ColorUtils + 37;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 66 / 0;
        }
    }
}
