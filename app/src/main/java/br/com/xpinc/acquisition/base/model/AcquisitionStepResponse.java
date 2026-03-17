package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;", "", "", "count", "current", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "component1", "()Ljava/lang/Integer;", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lbr/com/xpinc/acquisition/base/model/AcquisitionStepResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/lang/Integer;", "getCount", "getCurrent"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionStepResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Integer count;
    private final Integer current;

    public AcquisitionStepResponse(Integer num, Integer num2) {
        this.count = num;
        this.current = num2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionStepResponse(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 13;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 0 / 0;
            }
            num = null;
        }
        if ((i & 2) != 0) {
            int i4 = FlutterError + 115;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num2 = null;
        }
        this(num, num2);
    }

    public final String toString() {
        int i = 2 % 2;
        Integer num = this.count;
        Integer num2 = this.current;
        StringBuilder sb = new StringBuilder("AcquisitionStepResponse(count=");
        sb.append(num);
        sb.append(", current=");
        sb.append(num2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.count;
        int iHashCode2 = 0;
        if (num == null) {
            int i5 = i3 + 63;
            FlutterError = i5 % 128;
            iHashCode = i5 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = num.hashCode();
        }
        Integer num2 = this.current;
        if (num2 != null) {
            int i6 = ColorUtilsCompanion + 35;
            FlutterError = i6 % 128;
            if (i6 % 2 != 0) {
                num2.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            iHashCode2 = num2.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final Integer getCurrent() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.current;
        int i5 = i3 + 7;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 80 / 0;
        }
        return num;
    }

    public final Integer getCount() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.count;
        int i4 = i3 + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionStepResponse)) {
            return false;
        }
        AcquisitionStepResponse acquisitionStepResponse = (AcquisitionStepResponse) other;
        if (Intrinsics.areEqual(this.count, acquisitionStepResponse.count)) {
            if (Intrinsics.areEqual(this.current, acquisitionStepResponse.current)) {
                return true;
            }
            int i2 = FlutterError + 107;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = FlutterError;
        int i5 = i4 + 19;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 17;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            int i8 = 35 / 0;
        }
        return false;
    }

    public final AcquisitionStepResponse copy(Integer count, Integer current) {
        int i = 2 % 2;
        AcquisitionStepResponse acquisitionStepResponse = new AcquisitionStepResponse(count, current);
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionStepResponse;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.current;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final Integer component1() {
        Integer num;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 79;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.count;
            int i4 = 86 / 0;
        } else {
            num = this.count;
        }
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public static /* synthetic */ AcquisitionStepResponse copy$default(AcquisitionStepResponse acquisitionStepResponse, Integer num, Integer num2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            num = acquisitionStepResponse.count;
            int i5 = i3 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 59;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            num2 = acquisitionStepResponse.current;
        }
        return acquisitionStepResponse.copy(num, num2);
    }

    public AcquisitionStepResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
