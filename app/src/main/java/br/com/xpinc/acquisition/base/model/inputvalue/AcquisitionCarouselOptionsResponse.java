package br.com.xpinc.acquisition.base.model.inputvalue;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "", "", "first", "second", "third", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionCarouselOptionsResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getFirst", "getSecond", "getThird"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionCarouselOptionsResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final String first;
    private final String second;
    private final String third;

    public AcquisitionCarouselOptionsResponse(String str, String str2, String str3) {
        this.first = str;
        this.second = str2;
        this.third = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionCarouselOptionsResponse(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError + 121;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 17 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessage + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i7 = IsEnabledMessage + 61;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i8 = 2 % 2;
            str3 = null;
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.first;
        String str2 = this.second;
        String str3 = this.third;
        StringBuilder sb = new StringBuilder("AcquisitionCarouselOptionsResponse(first=");
        sb.append(str);
        sb.append(", second=");
        sb.append(str2);
        sb.append(", third=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 47;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.first;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.second;
        if (str2 == null) {
            int i4 = IsEnabledMessage + 27;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
            int i6 = IsEnabledMessage + 1;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        }
        String str3 = this.third;
        if (str3 != null) {
            int i8 = IsEnabledMessage + 89;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                str3.hashCode();
                throw null;
            }
            iHashCode2 = str3.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getThird() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.third;
        int i5 = i3 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSecond() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.second;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getFirst() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.first;
            int i4 = 86 / 0;
        } else {
            str = this.first;
        }
        int i5 = i3 + 81;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 25;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AcquisitionCarouselOptionsResponse)) {
            int i3 = FlutterError + 111;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = (AcquisitionCarouselOptionsResponse) other;
        if (!Intrinsics.areEqual(this.first, acquisitionCarouselOptionsResponse.first)) {
            return false;
        }
        if (Intrinsics.areEqual(this.second, acquisitionCarouselOptionsResponse.second)) {
            return Intrinsics.areEqual(this.third, acquisitionCarouselOptionsResponse.third);
        }
        int i4 = IsEnabledMessage + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 73 / 0;
        }
        return false;
    }

    public final AcquisitionCarouselOptionsResponse copy(String first, String second, String third) {
        int i = 2 % 2;
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse = new AcquisitionCarouselOptionsResponse(first, second, third);
        int i2 = IsEnabledMessage + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionCarouselOptionsResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.third;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.second;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 103;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.first;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionCarouselOptionsResponse copy$default(AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponse, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionCarouselOptionsResponse.first;
        }
        if ((i & 2) != 0) {
            int i3 = FlutterError + 99;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            str2 = acquisitionCarouselOptionsResponse.second;
        }
        if ((i & 4) != 0) {
            int i5 = FlutterError + 7;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                String str4 = acquisitionCarouselOptionsResponse.third;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = acquisitionCarouselOptionsResponse.third;
        }
        AcquisitionCarouselOptionsResponse acquisitionCarouselOptionsResponseCopy = acquisitionCarouselOptionsResponse.copy(str, str2, str3);
        int i6 = FlutterError + 1;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 38 / 0;
        }
        return acquisitionCarouselOptionsResponseCopy;
    }

    public AcquisitionCarouselOptionsResponse() {
        this(null, null, null, 7, null);
    }
}
