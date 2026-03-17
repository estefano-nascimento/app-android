package br.com.xpinc.stock.analysis.watchlistdetail.data.model;

import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;", "", "", "stock", "startDate", "endDate", "", "interval", "periodicity", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "timeInterval", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;II)Lbr/com/xpinc/stock/analysis/watchlistdetail/data/model/CandleHistoryRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getStock", "getStartDate", "getEndDate", "I", "getInterval", "getPeriodicity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CandleHistoryRequest {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String endDate;
    private final int interval;
    private final int periodicity;
    private final String startDate;
    private final String stock;

    public CandleHistoryRequest(String str, String str2, String str3, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.stock = str;
        this.startDate = str2;
        this.endDate = str3;
        this.interval = i;
        this.periodicity = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CandleHistoryRequest(String str, String str2, String str3, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 8) != 0) {
            int i4 = FlutterError;
            int i5 = i4 + 31;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 53;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            i = 1;
        }
        this(str, str2, str3, i, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CandleHistoryRequest(String str, String str2, String str3) {
        this(str, CandleHistoryRequestKt.IsEnabledMessageCompanion(str3), KotlinExtensionsKt.ColorUtilsCompanion(new Date()), CandleHistoryRequestKt.ColorUtilsCompanion(str2), CandleHistoryRequestKt.FlutterError(str2));
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.stock;
        String str2 = this.startDate;
        String str3 = this.endDate;
        int i2 = this.interval;
        int i3 = this.periodicity;
        StringBuilder sb = new StringBuilder("CandleHistoryRequest(stock=");
        sb.append(str);
        sb.append(", startDate=");
        sb.append(str2);
        sb.append(", endDate=");
        sb.append(str3);
        sb.append(", interval=");
        sb.append(i2);
        sb.append(", periodicity=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 95;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.stock.hashCode();
        return i3 != 0 ? ((((((iHashCode + this.startDate.hashCode()) << 18) >> this.endDate.hashCode()) + 93) * this.interval) >>> 112) * this.periodicity : (((((((iHashCode * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode()) * 31) + this.interval) * 31) + this.periodicity;
    }

    public final String getStock() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 115;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStartDate() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.startDate;
            int i4 = 96 / 0;
        } else {
            str = this.startDate;
        }
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getPeriodicity() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.periodicity;
        int i6 = i2 + 107;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getInterval() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = this.interval;
        int i6 = i3 + 5;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getEndDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.endDate;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 19 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CandleHistoryRequest)) {
            return false;
        }
        CandleHistoryRequest candleHistoryRequest = (CandleHistoryRequest) other;
        if (!Intrinsics.areEqual(this.stock, candleHistoryRequest.stock)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.startDate, candleHistoryRequest.startDate)) {
            int i4 = FlutterError + 117;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.endDate, candleHistoryRequest.endDate)) {
            return false;
        }
        if (this.interval != candleHistoryRequest.interval) {
            int i6 = FlutterError + 125;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (this.periodicity == candleHistoryRequest.periodicity) {
            return true;
        }
        int i7 = FlutterError;
        int i8 = i7 + 93;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 3;
        IsEnabledMessage = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final CandleHistoryRequest copy(String stock, String startDate, String endDate, int interval, int periodicity) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stock, "");
        Intrinsics.checkNotNullParameter(startDate, "");
        Intrinsics.checkNotNullParameter(endDate, "");
        CandleHistoryRequest candleHistoryRequest = new CandleHistoryRequest(stock, startDate, endDate, interval, periodicity);
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return candleHistoryRequest;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.periodicity;
        int i6 = i2 + 79;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.interval;
        int i6 = i2 + 79;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.endDate;
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.startDate;
        int i4 = i2 + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.stock;
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ CandleHistoryRequest copy$default(CandleHistoryRequest candleHistoryRequest, String str, String str2, String str3, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage;
        int i6 = i5 + 123;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        if ((i3 & 1) != 0) {
            int i8 = i5 + 29;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            str = candleHistoryRequest.stock;
            int i10 = i5 + 61;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 / 3;
            }
        }
        String str4 = str;
        if ((i3 & 2) != 0) {
            int i12 = i5 + 7;
            FlutterError = i12 % 128;
            int i13 = i12 % 2;
            str2 = candleHistoryRequest.startDate;
            int i14 = i5 + 115;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
        }
        String str5 = str2;
        if ((i3 & 4) != 0) {
            str3 = candleHistoryRequest.endDate;
        }
        String str6 = str3;
        if ((i3 & 8) != 0) {
            i = candleHistoryRequest.interval;
        }
        int i16 = i;
        if ((i3 & 16) != 0) {
            int i17 = i5 + 107;
            FlutterError = i17 % 128;
            int i18 = i17 % 2;
            i2 = candleHistoryRequest.periodicity;
        }
        return candleHistoryRequest.copy(str4, str5, str6, i16, i2);
    }
}
