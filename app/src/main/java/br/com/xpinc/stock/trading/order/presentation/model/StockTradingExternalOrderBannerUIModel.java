package br.com.xpinc.stock.trading.order.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "Landroid/os/Parcelable;", "", "id", "url", "javaScript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingExternalOrderBannerUIModel;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "getUrl", "getJavaScript"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingExternalOrderBannerUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingExternalOrderBannerUIModel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessage;
    private final String id;
    private final String javaScript;
    private final String url;

    public StockTradingExternalOrderBannerUIModel(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.id = str;
        this.url = str2;
        this.javaScript = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        String str = this.id;
        if (i3 == 0) {
            dest.writeString(str);
            dest.writeString(this.url);
            dest.writeString(this.javaScript);
        } else {
            dest.writeString(str);
            dest.writeString(this.url);
            dest.writeString(this.javaScript);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.url;
        String str3 = this.javaScript;
        StringBuilder sb = new StringBuilder("StockTradingExternalOrderBannerUIModel(id=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", javaScript=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.id.hashCode() + 81) >> this.url.hashCode()) % 102) << this.javaScript.hashCode() : (((this.id.hashCode() * 31) + this.url.hashCode()) * 31) + this.javaScript.hashCode();
        int i3 = ColorUtils + 93;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 69 / 0;
        }
        return iHashCode;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.url;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getJavaScript() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.javaScript;
            int i4 = 67 / 0;
        } else {
            str = this.javaScript;
        }
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof StockTradingExternalOrderBannerUIModel)) {
            int i2 = ColorUtils + 41;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel = (StockTradingExternalOrderBannerUIModel) other;
        if (!Intrinsics.areEqual(this.id, stockTradingExternalOrderBannerUIModel.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.url, stockTradingExternalOrderBannerUIModel.url)) {
            int i4 = ColorUtils + 31;
            FlutterError = i4 % 128;
            return i4 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.javaScript, stockTradingExternalOrderBannerUIModel.javaScript)) {
            return true;
        }
        int i5 = ColorUtils + 39;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingExternalOrderBannerUIModel> {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingExternalOrderBannerUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            StockTradingExternalOrderBannerUIModel[] stockTradingExternalOrderBannerUIModelArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 9 / 0;
            }
            return stockTradingExternalOrderBannerUIModelArrIsEnabledMessage;
        }

        private static StockTradingExternalOrderBannerUIModel[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 43;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i3 % 2;
            StockTradingExternalOrderBannerUIModel[] stockTradingExternalOrderBannerUIModelArr = new StockTradingExternalOrderBannerUIModel[i];
            int i6 = i4 + 1;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                return stockTradingExternalOrderBannerUIModelArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingExternalOrderBannerUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModelColorUtils = ColorUtils(parcel);
            if (i3 == 0) {
                int i4 = 43 / 0;
            }
            return stockTradingExternalOrderBannerUIModelColorUtils;
        }

        private static StockTradingExternalOrderBannerUIModel ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel = new StockTradingExternalOrderBannerUIModel(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtils + 107;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingExternalOrderBannerUIModel;
        }
    }

    public final StockTradingExternalOrderBannerUIModel copy(String id, String url, String javaScript) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(javaScript, "");
        StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel = new StockTradingExternalOrderBannerUIModel(id, url, javaScript);
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return stockTradingExternalOrderBannerUIModel;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.javaScript;
        int i4 = i3 + 17;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.url;
        int i4 = i3 + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.id;
        int i4 = i2 + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ StockTradingExternalOrderBannerUIModel copy$default(StockTradingExternalOrderBannerUIModel stockTradingExternalOrderBannerUIModel, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 9;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = stockTradingExternalOrderBannerUIModel.id;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 43;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str2 = stockTradingExternalOrderBannerUIModel.url;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingExternalOrderBannerUIModel.javaScript;
        }
        return stockTradingExternalOrderBannerUIModel.copy(str, str2, str3);
    }

    static {
        int i = ColorUtilsCompanion + 39;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
