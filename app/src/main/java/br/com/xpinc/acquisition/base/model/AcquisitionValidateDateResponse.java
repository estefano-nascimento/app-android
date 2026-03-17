package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "", "", "calendarDate", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionValidateDateResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCalendarDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionValidateDateResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String calendarDate;

    public AcquisitionValidateDateResponse(String str) {
        this.calendarDate = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionValidateDateResponse(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 63;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 119;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str = null;
        }
        this(str);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.calendarDate;
        StringBuilder sb = new StringBuilder("AcquisitionValidateDateResponse(calendarDate=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.calendarDate;
        if (str != null) {
            return str.hashCode();
        }
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return 0;
    }

    public final String getCalendarDate() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.calendarDate;
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (!(other instanceof AcquisitionValidateDateResponse) || !Intrinsics.areEqual(this.calendarDate, ((AcquisitionValidateDateResponse) other).calendarDate)) {
                return false;
            }
            int i2 = ColorUtils + 13;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = ColorUtils + 121;
        int i5 = i4 % 128;
        FlutterError = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 59;
        ColorUtils = i7 % 128;
        if (i7 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final AcquisitionValidateDateResponse copy(String calendarDate) {
        int i = 2 % 2;
        AcquisitionValidateDateResponse acquisitionValidateDateResponse = new AcquisitionValidateDateResponse(calendarDate);
        int i2 = ColorUtils + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionValidateDateResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.calendarDate;
            int i4 = 2 / 0;
        } else {
            str = this.calendarDate;
        }
        int i5 = i2 + 121;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionValidateDateResponse copy$default(AcquisitionValidateDateResponse acquisitionValidateDateResponse, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionValidateDateResponse.calendarDate;
            int i3 = FlutterError + 91;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        AcquisitionValidateDateResponse acquisitionValidateDateResponseCopy = acquisitionValidateDateResponse.copy(str);
        int i5 = ColorUtils + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionValidateDateResponseCopy;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public AcquisitionValidateDateResponse() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
