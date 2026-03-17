package br.com.xpinc.acquisition.base.model;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "", "", "type", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/AcquisitionValueResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionValueResponse {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String type;
    private final String value;

    public AcquisitionValueResponse(String str, String str2) {
        this.type = str;
        this.value = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionValueResponse(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtilsCompanion + 1;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.value;
        StringBuilder sb = new StringBuilder("AcquisitionValueResponse(type=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int iHashCode2 = 0;
        if (i3 % 2 != 0) {
            str = this.type;
            iHashCode = 1;
            if (str != null) {
                iHashCode2 = 1;
                iHashCode = iHashCode2;
                iHashCode2 = str.hashCode();
            }
            int i4 = i2 + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str = this.type;
            if (str == null) {
                iHashCode = 0;
                int i42 = i2 + 99;
                FlutterError = i42 % 128;
                int i52 = i42 % 2;
            }
            iHashCode = iHashCode2;
            iHashCode2 = str.hashCode();
        }
        String str2 = this.value;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        }
        return (iHashCode2 * 31) + iHashCode;
    }

    public final String getValue() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.value;
            int i4 = 58 / 0;
        } else {
            str = this.value;
        }
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 52 / 0;
        }
        return str;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionValueResponse)) {
            return false;
        }
        AcquisitionValueResponse acquisitionValueResponse = (AcquisitionValueResponse) other;
        if (!Intrinsics.areEqual(this.type, acquisitionValueResponse.type)) {
            int i4 = FlutterError + 47;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.value, acquisitionValueResponse.value)) {
            return true;
        }
        int i5 = FlutterError + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final AcquisitionValueResponse copy(String type, String value) {
        int i = 2 % 2;
        AcquisitionValueResponse acquisitionValueResponse = new AcquisitionValueResponse(type, value);
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionValueResponse;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 73;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionValueResponse copy$default(AcquisitionValueResponse acquisitionValueResponse, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = acquisitionValueResponse.type;
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = i3 + 41;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            str2 = acquisitionValueResponse.value;
        }
        return acquisitionValueResponse.copy(str, str2);
    }

    public AcquisitionValueResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
