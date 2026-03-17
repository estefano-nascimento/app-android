package br.com.xpinc.stock.exchange.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u001d\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u001bR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b(\u0010\r\"\u0004\b)\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u001c\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/exchange/domain/QuoteOrderAnalytics;", "Landroid/os/Parcelable;", "", "name", FirebaseAnalytics.Param.QUANTITY, "priceBuyOrSell", "netChange", "lastPrice", "time", "symbolName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "describeContents", "()I", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "Landroid/os/Parcel;", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "getQuantity", "setQuantity", "getPriceBuyOrSell", "setPriceBuyOrSell", "getNetChange", "setNetChange", "getLastPrice", "setLastPrice", "getTime", "setTime", "getSymbolName", "setSymbolName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuoteOrderAnalytics implements Parcelable {
    public static final Parcelable.Creator<QuoteOrderAnalytics> CREATOR = new Creator();
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private String lastPrice;
    private String name;
    private String netChange;
    private String priceBuyOrSell;
    private String quantity;
    private String symbolName;
    private String time;

    public QuoteOrderAnalytics(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.name = str;
        this.quantity = str2;
        this.priceBuyOrSell = str3;
        this.netChange = str4;
        this.lastPrice = str5;
        this.time = str6;
        this.symbolName = str7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ QuoteOrderAnalytics(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str8;
        String str9;
        String str10;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 17;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            str = "";
        }
        String str11 = (i & 2) != 0 ? "" : str2;
        String str12 = (i & 4) != 0 ? "" : str3;
        if ((i & 8) != 0) {
            int i3 = FlutterError + 113;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            str8 = "";
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i5 = IsEnabledMessageCompanion + 119;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str9 = "";
        } else {
            str9 = str5;
        }
        if ((i & 32) != 0) {
            int i7 = FlutterError + 53;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            str10 = "";
        } else {
            str10 = str6;
        }
        this(str, str11, str12, str8, str9, str10, (i & 64) == 0 ? str7 : "");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.quantity;
        String str3 = this.priceBuyOrSell;
        String str4 = this.netChange;
        String str5 = "";
        if (str4 == null) {
            int i2 = FlutterError + 3;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 55 / 0;
            }
            str4 = "";
        }
        String str6 = this.lastPrice;
        String str7 = this.time;
        if (str7 != null) {
            int i4 = FlutterError + 115;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 74 / 0;
            }
            str5 = str7;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/Vol:");
        sb.append(str2);
        sb.append("/Pr:");
        sb.append(str3);
        sb.append("/Var:");
        sb.append(str4);
        sb.append("/Ult:");
        sb.append(str6);
        sb.append("/Hora:");
        sb.append(str5);
        return StringsKt.trim((CharSequence) sb.toString()).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel p0, int p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        p0.writeString(this.name);
        p0.writeString(this.quantity);
        p0.writeString(this.priceBuyOrSell);
        p0.writeString(this.netChange);
        p0.writeString(this.lastPrice);
        p0.writeString(this.time);
        p0.writeString(this.symbolName);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setTime(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.time = str;
        if (i4 == 0) {
            int i5 = 83 / 0;
        }
        int i6 = i2 + 21;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setSymbolName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.symbolName = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setQuantity(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.quantity = str;
        int i5 = i3 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setPriceBuyOrSell(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.priceBuyOrSell = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setNetChange(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.netChange = str;
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setName(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.name = str;
        if (i4 != 0) {
            int i5 = 61 / 0;
        }
        int i6 = i2 + 111;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setLastPrice(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        this.lastPrice = str;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.name;
        int iHashCode4 = 0;
        int iHashCode5 = str == null ? 0 : str.hashCode();
        String str2 = this.quantity;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.priceBuyOrSell;
        if (str3 == null) {
            int i2 = FlutterError + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        String str4 = this.netChange;
        if (str4 == null) {
            int i4 = FlutterError + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str4.hashCode();
        }
        String str5 = this.lastPrice;
        int iHashCode7 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.time;
        if (str6 == null) {
            int i6 = IsEnabledMessageCompanion + 41;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str6.hashCode();
        }
        String str7 = this.symbolName;
        if (str7 != null) {
            int i8 = FlutterError + 95;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            iHashCode4 = str7.hashCode();
        }
        return (((((((((((iHashCode5 * 31) + iHashCode6) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode7) * 31) + iHashCode3) * 31) + iHashCode4;
    }

    public final String getTime() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.time;
        int i5 = i3 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSymbolName() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.symbolName;
        int i5 = i2 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return str;
    }

    public final String getQuantity() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.quantity;
            int i4 = 26 / 0;
        } else {
            str = this.quantity;
        }
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPriceBuyOrSell() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.priceBuyOrSell;
            int i4 = 37 / 0;
        } else {
            str = this.priceBuyOrSell;
        }
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getNetChange() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.netChange;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<QuoteOrderAnalytics> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QuoteOrderAnalytics[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 11;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            QuoteOrderAnalytics[] quoteOrderAnalyticsArrIsEnabledMessage = IsEnabledMessage(i);
            if (i4 != 0) {
                int i5 = 95 / 0;
            }
            int i6 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return quoteOrderAnalyticsArrIsEnabledMessage;
        }

        private static QuoteOrderAnalytics[] IsEnabledMessage(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 21;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            QuoteOrderAnalytics[] quoteOrderAnalyticsArr = new QuoteOrderAnalytics[i];
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i4 + 15;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return quoteOrderAnalyticsArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ QuoteOrderAnalytics createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            QuoteOrderAnalytics quoteOrderAnalyticsFlutterError = FlutterError(parcel);
            int i4 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return quoteOrderAnalyticsFlutterError;
        }

        private static QuoteOrderAnalytics FlutterError(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            QuoteOrderAnalytics quoteOrderAnalytics = new QuoteOrderAnalytics(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return quoteOrderAnalytics;
        }
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public final String getLastPrice() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.lastPrice;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof QuoteOrderAnalytics)) {
            int i2 = IsEnabledMessageCompanion + 95;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        QuoteOrderAnalytics quoteOrderAnalytics = (QuoteOrderAnalytics) p0;
        if (!Intrinsics.areEqual(this.name, quoteOrderAnalytics.name) || !Intrinsics.areEqual(this.quantity, quoteOrderAnalytics.quantity)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.priceBuyOrSell, quoteOrderAnalytics.priceBuyOrSell)) {
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.netChange, quoteOrderAnalytics.netChange)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.lastPrice, quoteOrderAnalytics.lastPrice)) {
            int i6 = IsEnabledMessageCompanion + 69;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.time, quoteOrderAnalytics.time)) {
            int i8 = IsEnabledMessageCompanion + 55;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.symbolName, quoteOrderAnalytics.symbolName)) {
            return true;
        }
        int i10 = IsEnabledMessageCompanion + 73;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 75;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public QuoteOrderAnalytics() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    static {
        int i = ColorUtils + 61;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
