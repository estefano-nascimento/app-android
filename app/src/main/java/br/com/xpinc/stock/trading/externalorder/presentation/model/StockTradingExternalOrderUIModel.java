package br.com.xpinc.stock.trading.externalorder.presentation.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "Landroid/os/Parcelable;", "", "id", "url", "javaScript", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "getUrl", "getJavaScript"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTradingExternalOrderUIModel implements Parcelable {
    public static final Parcelable.Creator<StockTradingExternalOrderUIModel> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String id;
    private final String javaScript;
    private final String url;

    public StockTradingExternalOrderUIModel(String str, String str2, String str3) {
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
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.id);
        dest.writeString(this.url);
        dest.writeString(this.javaScript);
        int i4 = ColorUtilsCompanion + 55;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.url;
        String str3 = this.javaScript;
        StringBuilder sb = new StringBuilder("StockTradingExternalOrderUIModel(id=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", javaScript=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.id.hashCode();
        if (i3 == 0) {
            iHashCode = ((iHashCode2 / 7) << this.url.hashCode()) / 0;
            str = this.javaScript;
        } else {
            iHashCode = ((iHashCode2 * 31) + this.url.hashCode()) * 31;
            str = this.javaScript;
        }
        return iHashCode + str.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public final String getJavaScript() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.javaScript;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 1;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            int i5 = i2 + 21;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof StockTradingExternalOrderUIModel)) {
            return false;
        }
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = (StockTradingExternalOrderUIModel) other;
        if (!Intrinsics.areEqual(this.id, stockTradingExternalOrderUIModel.id)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, stockTradingExternalOrderUIModel.url)) {
            return Intrinsics.areEqual(this.javaScript, stockTradingExternalOrderUIModel.javaScript);
        }
        int i7 = ColorUtils + 29;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 94 / 0;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return 0;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<StockTradingExternalOrderUIModel> {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingExternalOrderUIModel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 47;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            StockTradingExternalOrderUIModel[] stockTradingExternalOrderUIModelArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            if (i4 != 0) {
                int i5 = 24 / 0;
            }
            return stockTradingExternalOrderUIModelArrIsEnabledMessageCompanion;
        }

        private static StockTradingExternalOrderUIModel[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage;
            int i4 = i3 + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            StockTradingExternalOrderUIModel[] stockTradingExternalOrderUIModelArr = new StockTradingExternalOrderUIModel[i];
            int i6 = i3 + 75;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = 79 / 0;
            }
            return stockTradingExternalOrderUIModelArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StockTradingExternalOrderUIModel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelColorUtilsCompanion = ColorUtilsCompanion(parcel);
            if (i3 != 0) {
                int i4 = 59 / 0;
            }
            return stockTradingExternalOrderUIModelColorUtilsCompanion;
        }

        private static StockTradingExternalOrderUIModel ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = new StockTradingExternalOrderUIModel(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = FlutterError + 45;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return stockTradingExternalOrderUIModel;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final StockTradingExternalOrderUIModel copy(String id, String url, String javaScript) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(javaScript, "");
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = new StockTradingExternalOrderUIModel(id, url, javaScript);
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 38 / 0;
        }
        return stockTradingExternalOrderUIModel;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.javaScript;
        int i5 = i3 + 85;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.url;
        if (i3 != 0) {
            int i4 = 57 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 == 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public static /* synthetic */ StockTradingExternalOrderUIModel copy$default(StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = stockTradingExternalOrderUIModel.id;
            int i3 = ColorUtils + 7;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtilsCompanion + 7;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = stockTradingExternalOrderUIModel.url;
                throw null;
            }
            str2 = stockTradingExternalOrderUIModel.url;
        }
        if ((i & 4) != 0) {
            str3 = stockTradingExternalOrderUIModel.javaScript;
        }
        return stockTradingExternalOrderUIModel.copy(str, str2, str3);
    }

    static {
        int i = IsEnabledMessage + 121;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 19 / 0;
        }
    }
}
